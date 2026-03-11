package com.smartfix.auto.guide.voice

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.Locale
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

@Singleton
class VoiceFeedbackSpeaker @Inject constructor(
    @ApplicationContext private val context: Context
) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isInitialized = false

    var isSpeaking: Boolean = false
        private set

    private var pendingCompletionCallbacks = mutableMapOf<String, () -> Unit>()

    init {
        tts = TextToSpeech(context, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts?.let { engine ->
                val result = engine.setLanguage(Locale.JAPAN)
                isInitialized = result != TextToSpeech.LANG_MISSING_DATA
                        && result != TextToSpeech.LANG_NOT_SUPPORTED

                if (isInitialized) {
                    engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            isSpeaking = true
                        }

                        override fun onDone(utteranceId: String?) {
                            isSpeaking = false
                            utteranceId?.let { id ->
                                pendingCompletionCallbacks.remove(id)?.invoke()
                            }
                        }

                        @Deprecated("Deprecated in API")
                        override fun onError(utteranceId: String?) {
                            isSpeaking = false
                            utteranceId?.let { id ->
                                pendingCompletionCallbacks.remove(id)?.invoke()
                            }
                        }

                        override fun onError(utteranceId: String?, errorCode: Int) {
                            isSpeaking = false
                            utteranceId?.let { id ->
                                pendingCompletionCallbacks.remove(id)?.invoke()
                            }
                        }
                    })
                }
            }
        }
    }

    fun speak(text: String) {
        if (!isInitialized) return
        val utteranceId = UUID.randomUUID().toString()
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    suspend fun speakAndWait(text: String) {
        if (!isInitialized) return

        suspendCancellableCoroutine { continuation ->
            val utteranceId = UUID.randomUUID().toString()

            pendingCompletionCallbacks[utteranceId] = {
                if (continuation.isActive) {
                    continuation.resume(Unit)
                }
            }

            continuation.invokeOnCancellation {
                pendingCompletionCallbacks.remove(utteranceId)
                tts?.stop()
            }

            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        }
    }

    fun stop() {
        tts?.stop()
        isSpeaking = false
        pendingCompletionCallbacks.clear()
    }

    fun shutdown() {
        stop()
        tts?.shutdown()
        tts = null
        isInitialized = false
    }
}
