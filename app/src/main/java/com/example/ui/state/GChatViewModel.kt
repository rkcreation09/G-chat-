package com.example.ui.state

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.KnowledgeRepository
import com.example.data.ThemePrefs
import com.example.data.local.ChatDao
import com.example.data.local.ChatMessageEntity
import com.example.data.local.ChatSessionEntity
import com.example.data.local.KnowledgeEntity
import com.example.engine.OfflineAiEngine
import com.example.ui.theme.AppThemeMode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

@OptIn(ExperimentalCoroutinesApi::class)
class GChatViewModel(
    private val knowledgeRepo: KnowledgeRepository,
    private val chatDao: ChatDao,
    private val aiEngine: OfflineAiEngine,
    private val themePrefs: ThemePrefs,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        GChatUiState(
            themeMode = themePrefs.loadThemeMode(),
            greeting = OfflineAiEngine.welcomeGreetings[Random.nextInt(OfflineAiEngine.welcomeGreetings.size)],
            autoVoiceReply = themePrefs.loadAutoVoiceReply(),
        ),
    )
    val uiState: StateFlow<GChatUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val events: SharedFlow<String> = _events.asSharedFlow()

    private val _autoSpeakEvent = MutableSharedFlow<ChatMessageEntity>(extraBufferCapacity = 4)
    val autoSpeakEvent: SharedFlow<ChatMessageEntity> = _autoSpeakEvent.asSharedFlow()

    private val activeSessionId = MutableStateFlow(0L)
    private val vaultQuery = MutableStateFlow("")
    private val vaultCategory = MutableStateFlow("All")

    init {
        viewModelScope.launch {
            knowledgeRepo.ensureSeeded()
            refreshDbSize()
            val existing = chatDao.getLatestSession()
            val sessionId = existing?.id ?: chatDao.insertSession(
                ChatSessionEntity(title = "New Chat"),
            )
            activeSessionId.value = sessionId
            _uiState.update { it.copy(currentSessionId = sessionId) }
        }

        viewModelScope.launch {
            activeSessionId
                .flatMapLatest { id ->
                    if (id > 0L) chatDao.observeMessages(id) else flowOf(emptyList())
                }
                .collect { msgs ->
                    _uiState.update { it.copy(messages = msgs) }
                }
        }

        viewModelScope.launch {
            chatDao.observeSessions().collect { sessions ->
                _uiState.update { it.copy(sessions = sessions) }
            }
        }

        viewModelScope.launch {
            combine(
                knowledgeRepo.totalCount,
                knowledgeRepo.userCount,
                knowledgeRepo.categories,
            ) { total, user, cats ->
                Triple(total, user, cats)
            }.collect { (total, user, cats) ->
                _uiState.update {
                    it.copy(
                        totalFacts = total,
                        userFacts = user,
                        categories = cats,
                    )
                }
                refreshDbSize()
            }
        }

        viewModelScope.launch {
            combine(vaultQuery, vaultCategory) { q, c -> q to c }
                .flatMapLatest { (q, c) -> knowledgeRepo.observeEntries(q, c) }
                .collect { list ->
                    _uiState.update { it.copy(vaultEntries = list) }
                }
        }
    }

    fun dismissSplash() {
        _uiState.update { it.copy(showSplash = false) }
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab) }
        if (tab == AppTab.TOOLS || tab == AppTab.VAULT) {
            refreshDbSize()
        }
    }

    fun setThemeMode(mode: AppThemeMode) {
        themePrefs.saveThemeMode(mode)
        _uiState.update { it.copy(themeMode = mode) }
    }

    fun sendMessage(rawText: String, fromVoice: Boolean = false) {
        val text = rawText.trim()
        if (text.isEmpty() || _uiState.value.isResponding) return

        viewModelScope.launch {
            _uiState.update { it.copy(currentTab = AppTab.CHAT, isResponding = true) }

            var sessionId = activeSessionId.value
            if (sessionId <= 0L) {
                sessionId = chatDao.insertSession(ChatSessionEntity(title = makeTitle(text)))
                activeSessionId.value = sessionId
                _uiState.update { it.copy(currentSessionId = sessionId) }
            }

            val isFirstMessage = _uiState.value.messages.isEmpty()
            val now = System.currentTimeMillis()
            chatDao.insertMessage(
                ChatMessageEntity(
                    sessionId = sessionId,
                    isUser = true,
                    body = text,
                    createdAt = now,
                ),
            )
            if (isFirstMessage) {
                chatDao.updateSessionMeta(sessionId, makeTitle(text), now)
            } else {
                chatDao.touchSession(sessionId, now)
            }

            val reply = runCatching {
                withContext(Dispatchers.Default) { aiEngine.respond(text) }
            }.getOrElse {
                com.example.engine.BotReply(
                    title = "Couldn't evaluate that",
                    body = "Please rephrase or try a simpler expression.",
                    badge = "Notice",
                )
            }

            // Short crisp pacing so response feels natural yet instant
            delay(140)
            val botMsg = ChatMessageEntity(
                sessionId = sessionId,
                isUser = false,
                title = reply.title,
                body = reply.body,
                detailBox = reply.detailBox,
                badge = reply.badge,
                unmatchedQuery = reply.unmatchedQuery,
                createdAt = System.currentTimeMillis(),
            )
            val insertedId = chatDao.insertMessage(botMsg)
            chatDao.touchSession(sessionId, System.currentTimeMillis())
            _uiState.update { it.copy(isResponding = false) }
            if (fromVoice || _uiState.value.autoVoiceReply) {
                _autoSpeakEvent.tryEmit(botMsg.copy(id = insertedId))
            }
        }
    }

    fun startNewChat() {
        viewModelScope.launch {
            val newId = chatDao.insertSession(ChatSessionEntity(title = "New Chat"))
            activeSessionId.value = newId
            val greeting = OfflineAiEngine.welcomeGreetings[Random.nextInt(OfflineAiEngine.welcomeGreetings.size)]
            _uiState.update {
                it.copy(
                    currentSessionId = newId,
                    currentTab = AppTab.CHAT,
                    showHistorySheet = false,
                    greeting = greeting,
                )
            }
            _events.tryEmit("New offline chat started")
        }
    }

    fun openSession(sessionId: Long) {
        activeSessionId.value = sessionId
        _uiState.update {
            it.copy(
                currentSessionId = sessionId,
                currentTab = AppTab.CHAT,
                showHistorySheet = false,
            )
        }
    }

    fun deleteSession(sessionId: Long) {
        viewModelScope.launch {
            chatDao.deleteSession(sessionId)
            if (activeSessionId.value == sessionId) {
                val next = chatDao.getLatestSession()
                val nextId = next?.id ?: chatDao.insertSession(ChatSessionEntity(title = "New Chat"))
                activeSessionId.value = nextId
                _uiState.update { it.copy(currentSessionId = nextId) }
            }
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch {
            chatDao.deleteAllSessions()
            val fresh = chatDao.insertSession(ChatSessionEntity(title = "New Chat"))
            activeSessionId.value = fresh
            _uiState.update { it.copy(currentSessionId = fresh, showHistorySheet = false) }
            _events.tryEmit("Chat history cleared")
        }
    }

    fun setHistorySheetVisible(visible: Boolean) {
        _uiState.update { it.copy(showHistorySheet = visible) }
    }

    fun updateVaultSearch(query: String) {
        vaultQuery.value = query
        _uiState.update { it.copy(vaultSearch = query) }
    }

    fun updateVaultCategory(category: String) {
        vaultCategory.value = category
        _uiState.update { it.copy(vaultCategory = category) }
    }

    fun openTeachDialog(prefillQuestion: String = "") {
        _uiState.update {
            it.copy(
                teachDialog = TeachDialogState(
                    editingId = 0,
                    question = prefillQuestion,
                    category = "Learned",
                ),
            )
        }
    }

    fun openEditDialog(entry: KnowledgeEntity) {
        _uiState.update {
            it.copy(
                teachDialog = TeachDialogState(
                    editingId = entry.id,
                    question = entry.question,
                    answer = entry.answer,
                    category = entry.category,
                    keywords = entry.keywords,
                ),
            )
        }
    }

    fun dismissTeachDialog() {
        _uiState.update { it.copy(teachDialog = null) }
    }

    fun saveKnowledge(
        id: Long,
        question: String,
        answer: String,
        category: String,
        keywords: String,
    ) {
        if (question.isBlank() || answer.isBlank()) return
        viewModelScope.launch {
            knowledgeRepo.upsertKnowledge(
                id = id,
                question = question,
                answer = answer,
                category = category,
                keywords = keywords,
                isUserAdded = true,
            )
            _uiState.update { it.copy(teachDialog = null) }
            refreshDbSize()
            _events.tryEmit("Saved to offline vault!")
        }
    }

    fun deleteKnowledge(id: Long) {
        viewModelScope.launch {
            knowledgeRepo.deleteKnowledge(id)
            refreshDbSize()
            _events.tryEmit("Entry removed from vault")
        }
    }

    fun importPack(uri: Uri) {
        viewModelScope.launch {
            _uiState.update { it.copy(isBusyIo = true) }
            runCatching { knowledgeRepo.importFromUri(uri) }
                .onSuccess { report ->
                    refreshDbSize()
                    _events.tryEmit("Imported ${report.imported} entries (${report.skipped} skipped)")
                }
                .onFailure {
                    _events.tryEmit("Import failed. Use valid .json, .csv, or .txt (Q|A) file.")
                }
            _uiState.update { it.copy(isBusyIo = false) }
        }
    }

    fun exportPack(uri: Uri) {
        viewModelScope.launch {
            _uiState.update { it.copy(isBusyIo = true) }
            runCatching { knowledgeRepo.exportToUri(uri) }
                .onSuccess { count ->
                    _events.tryEmit("Exported $count entries")
                }
                .onFailure {
                    _events.tryEmit("Could not export backup file.")
                }
            _uiState.update { it.copy(isBusyIo = false) }
        }
    }

    fun exportSamplePack(uri: Uri) {
        viewModelScope.launch {
            _uiState.update { it.copy(isBusyIo = true) }
            runCatching { knowledgeRepo.exportSamplePackToUri(uri) }
                .onSuccess { count ->
                    _events.tryEmit("Sample pack saved ($count entries)")
                }
                .onFailure {
                    _events.tryEmit("Could not write sample pack.")
                }
            _uiState.update { it.copy(isBusyIo = false) }
        }
    }

    fun askFromVaultOrTools(query: String) {
        sendMessage(query)
    }

    fun setSpeakingMessage(id: Long?) {
        _uiState.update { it.copy(speakingMessageId = id) }
    }

    fun toggleAutoVoiceReply() {
        val next = !_uiState.value.autoVoiceReply
        themePrefs.saveAutoVoiceReply(next)
        _uiState.update { it.copy(autoVoiceReply = next) }
        _events.tryEmit(if (next) "Auto voice reply ON" else "Auto voice reply OFF")
    }

    fun setListening(active: Boolean, hint: String = "") {
        _uiState.update { it.copy(isListening = active, listeningHint = hint) }
    }

    fun showNotice(message: String) {
        _events.tryEmit(message)
    }

    private fun refreshDbSize() {
        viewModelScope.launch {
            val bytes = knowledgeRepo.getDatabaseSizeBytes()
            _uiState.update { it.copy(dbSizeBytes = bytes) }
        }
    }

    private fun makeTitle(firstMessage: String): String {
        val clean = firstMessage.replace("\n", " ").trim()
        return if (clean.length <= 28) clean else clean.take(28).trimEnd() + "…"
    }

    class Factory(
        private val knowledgeRepo: KnowledgeRepository,
        private val chatDao: ChatDao,
        private val aiEngine: OfflineAiEngine,
        private val themePrefs: ThemePrefs,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return GChatViewModel(knowledgeRepo, chatDao, aiEngine, themePrefs) as T
        }
    }
}
