package com.example

import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.KnowledgeRepository
import com.example.data.ThemePrefs
import com.example.data.local.ChatMessageEntity
import com.example.data.local.GChatDatabase
import com.example.engine.OfflineAiEngine
import com.example.ui.GChatApp
import com.example.ui.state.GChatViewModel
import java.util.Locale

class MainActivity : ComponentActivity(), TextToSpeech.OnInitListener {
    private lateinit var viewModel: GChatViewModel
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var speechRecognizer: SpeechRecognizer? = null
    private var lastUtteranceId: String? = null
    private var pendingAutoSpeak: ChatMessageEntity? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = GChatDatabase.getInstance(applicationContext)
        val themePrefs = ThemePrefs(applicationContext)
        val knowledgeRepo = KnowledgeRepository(applicationContext, db.knowledgeDao(), themePrefs)
        val aiEngine = OfflineAiEngine(knowledgeRepo)

        viewModel = ViewModelProvider(
            this,
            GChatViewModel.Factory(knowledgeRepo, db.chatDao(), aiEngine, themePrefs),
        )[GChatViewModel::class.java]

        tts = TextToSpeech(this, this)

        setContent {
            GChatApp(
                viewModel = viewModel,
                onToggleSpeak = ::handleSpeakToggle,
                onAutoSpeak = { msg -> speakMessage(msg) },
                onStartVoice = ::startVoiceInput,
                onStopVoice = ::stopVoiceInput,
            )
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts?.language = Locale.US
            tts?.setOnUtteranceProgressListener(
                object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) = Unit
                    override fun onDone(utteranceId: String?) {
                        if (utteranceId == lastUtteranceId || lastUtteranceId == null) {
                            runOnUiThread {
                                lastUtteranceId = null
                                viewModel.setSpeakingMessage(null)
                            }
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        runOnUiThread {
                            lastUtteranceId = null
                            viewModel.setSpeakingMessage(null)
                        }
                    }
                },
            )
            ttsReady = true
            pendingAutoSpeak?.let { msg ->
                pendingAutoSpeak = null
                speakMessage(msg)
            }
        }
    }

    private fun handleSpeakToggle(msg: ChatMessageEntity) {
        val engine = tts ?: return
        if (viewModel.uiState.value.speakingMessageId == msg.id) {
            engine.stop()
            lastUtteranceId = null
            viewModel.setSpeakingMessage(null)
            return
        }
        speakMessage(msg)
    }

    private fun speakMessage(msg: ChatMessageEntity) {
        val engine = tts ?: return
        if (!ttsReady) {
            pendingAutoSpeak = msg
            return
        }
        // Stop listening before speaking so the mic does not capture TTS output
        stopVoiceInput(clearState = true)
        engine.stop()

        val rawSpoken = buildString {
            if (msg.title.isNotBlank()) append(msg.title).append(". ")
            append(msg.body)
        }
        val cleanSpoken = rawSpoken
            .replace("•", ". ")
            .replace("→", " to ")
            .replace(Regex("""\s+"""), " ")
            .trim()

        if (cleanSpoken.isEmpty()) return

        // Avoid queueing a 40k-word essay monologue over TTS; read the opening section smoothly
        val speechText = if (cleanSpoken.length > 10_000) {
            cleanSpoken.take(3_500).substringBeforeLast(' ') +
                ". Tap Read Full Text to view the rest of this long article."
        } else {
            cleanSpoken
        }

        val maxChunk = (TextToSpeech.getMaxSpeechInputLength() - 400).coerceIn(1_200, 3_400)
        val chunks = chunkForTts(speechText, maxChunk)
        if (chunks.isEmpty()) return

        val finalId = "msg_${msg.id}_end"
        lastUtteranceId = finalId
        viewModel.setSpeakingMessage(msg.id)

        chunks.forEachIndexed { index, chunk ->
            val queueMode = if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
            val utteranceId = if (index == chunks.lastIndex) finalId else "msg_${msg.id}_$index"
            engine.speak(chunk, queueMode, null, utteranceId)
        }
    }

    private fun chunkForTts(text: String, maxLen: Int): List<String> {
        if (text.length <= maxLen) return listOf(text)
        val chunks = mutableListOf<String>()
        var remaining = text
        while (remaining.length > maxLen) {
            val window = remaining.substring(0, maxLen)
            val splitAt = maxOf(
                window.lastIndexOf(". "),
                window.lastIndexOf("? "),
                window.lastIndexOf("! "),
                window.lastIndexOf("; "),
            ).let { idx ->
                if (idx > maxLen / 3) idx + 1
                else window.lastIndexOf(' ').takeIf { it > 0 } ?: maxLen
            }
            chunks += remaining.substring(0, splitAt).trim()
            remaining = remaining.substring(splitAt).trim()
        }
        if (remaining.isNotEmpty()) chunks += remaining
        return chunks
    }

    private fun startVoiceInput() {
        if (!SpeechRecognizer.isRecognitionAvailable(this)) {
            viewModel.showNotice(getString(R.string.voice_unavailable))
            return
        }

        // Stop any active TTS reply before opening the microphone
        tts?.stop()
        lastUtteranceId = null
        viewModel.setSpeakingMessage(null)

        val recognizer = speechRecognizer ?: SpeechRecognizer.createSpeechRecognizer(this).also { sr ->
            sr.setRecognitionListener(
                object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {
                        runOnUiThread {
                            viewModel.setListening(true, getString(R.string.voice_listening_status))
                        }
                    }

                    override fun onBeginningOfSpeech() = Unit
                    override fun onRmsChanged(rmsdB: Float) = Unit
                    override fun onBufferReceived(buffer: ByteArray?) = Unit

                    override fun onEndOfSpeech() {
                        runOnUiThread {
                            viewModel.setListening(true, "Processing…")
                        }
                    }

                    override fun onError(error: Int) {
                        runOnUiThread {
                            viewModel.setListening(false)
                            val notice = when (error) {
                                SpeechRecognizer.ERROR_NO_MATCH,
                                SpeechRecognizer.ERROR_SPEECH_TIMEOUT,
                                -> "Didn't catch that — tap mic and try again."
                                SpeechRecognizer.ERROR_AUDIO -> "Microphone audio error. Please try again."
                                SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ->
                                    getString(R.string.voice_permission_denied)
                                SpeechRecognizer.ERROR_RECOGNIZER_BUSY ->
                                    "Voice engine is busy. Try again in a moment."
                                SpeechRecognizer.ERROR_NETWORK,
                                SpeechRecognizer.ERROR_NETWORK_TIMEOUT,
                                -> getString(R.string.voice_unavailable)
                                else -> "Voice input stopped. Please try again."
                            }
                            viewModel.showNotice(notice)
                        }
                    }

                    override fun onResults(results: Bundle?) {
                        val spoken = results
                            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            ?.firstOrNull()
                            ?.trim()
                        runOnUiThread {
                            viewModel.setListening(false)
                            if (!spoken.isNullOrEmpty()) {
                                viewModel.sendMessage(spoken, fromVoice = true)
                            }
                        }
                    }

                    override fun onPartialResults(partialResults: Bundle?) {
                        val partial = partialResults
                            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            ?.firstOrNull()
                            ?.trim()
                        if (!partial.isNullOrEmpty()) {
                            runOnUiThread {
                                viewModel.setListening(true, partial)
                            }
                        }
                    }

                    override fun onEvent(eventType: Int, params: Bundle?) = Unit
                },
            )
            speechRecognizer = sr
        }

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault().toLanguageTag())
            putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
        }

        try {
            viewModel.setListening(true, getString(R.string.voice_listening_status))
            recognizer.startListening(intent)
        } catch (_: Exception) {
            viewModel.setListening(false)
            viewModel.showNotice(getString(R.string.voice_unavailable))
        }
    }

    private fun stopVoiceInput(clearState: Boolean = true) {
        try {
            speechRecognizer?.stopListening()
        } catch (_: Exception) {
            // Ignore when recognizer isn't active
        }
        if (clearState) {
            viewModel.setListening(false)
        }
    }

    override fun onDestroy() {
        speechRecognizer?.destroy()
        speechRecognizer = null
        tts?.stop()
        tts?.shutdown()
        tts = null
        super.onDestroy()
    }
}

