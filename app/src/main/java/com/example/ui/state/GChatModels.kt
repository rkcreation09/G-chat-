package com.example.ui.state

import com.example.data.local.ChatMessageEntity
import com.example.data.local.ChatSessionEntity
import com.example.data.local.KnowledgeEntity
import com.example.ui.theme.AppThemeMode

enum class AppTab(val label: String) {
    CHAT("Chat"),
    VAULT("Vault"),
    TOOLS("Tools"),
}

data class TeachDialogState(
    val editingId: Long = 0,
    val question: String = "",
    val answer: String = "",
    val category: String = "Learned",
    val keywords: String = "",
)

data class GChatUiState(
    val currentTab: AppTab = AppTab.CHAT,
    val themeMode: AppThemeMode = AppThemeMode.DARK,
    val showSplash: Boolean = true,
    val greeting: String = "G-Chat Offline",
    val isResponding: Boolean = false,
    val currentSessionId: Long = 0,
    val sessions: List<ChatSessionEntity> = emptyList(),
    val messages: List<ChatMessageEntity> = emptyList(),
    val vaultSearch: String = "",
    val vaultCategory: String = "All",
    val vaultEntries: List<KnowledgeEntity> = emptyList(),
    val categories: List<String> = emptyList(),
    val totalFacts: Int = 0,
    val userFacts: Int = 0,
    val dbSizeBytes: Long = 0L,
    val isBusyIo: Boolean = false,
    val teachDialog: TeachDialogState? = null,
    val showHistorySheet: Boolean = false,
    val speakingMessageId: Long? = null,
    val autoVoiceReply: Boolean = true,
    val isListening: Boolean = false,
    val listeningHint: String = "",
)
