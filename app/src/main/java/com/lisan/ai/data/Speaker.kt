package com.lisan.ai.data

import android.content.Context
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.lisan.ai.data.model.TargetLanguage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.security.MessageDigest
import java.util.Locale

class Speaker(context: Context) {
    private val appContext = context.applicationContext
    private val client = AiClient()
    private val mainHandler = Handler(Looper.getMainLooper())
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var player: MediaPlayer? = null
    private var pendingDeviceText: Triple<String, String, Float>? = null
    private var pendingDone: (() -> Unit)? = null
    private val cacheDir: File = File(appContext.cacheDir, "tts").apply { mkdirs() }

    init {
        try {
            tts = TextToSpeech(appContext) { status ->
                ttsReady = status == TextToSpeech.SUCCESS
                if (ttsReady) {
                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {}
                        override fun onDone(utteranceId: String?) {
                            if (utteranceId == UTTERANCE_ID) {
                                val cb = pendingDone
                                pendingDone = null
                                if (cb != null) mainHandler.post { cb() }
                            }
                        }
                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            if (utteranceId == UTTERANCE_ID) pendingDone = null
                        }
                    })
                    val pending = pendingDeviceText
                    pendingDeviceText = null
                    if (pending != null) speakDeviceNow(pending.first, pending.second, pending.third)
                }
            }
        } catch (e: Exception) {
            tts = null
        }
    }

    suspend fun speak(
        text: String,
        lang: TargetLanguage,
        settings: AppSettings,
        onLoading: (Boolean) -> Unit = {},
        onSource: (String) -> Unit = {},
        onDone: (() -> Unit)? = null,
        speed: Float = 1f
    ) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) {
            onDone?.invoke()
            return
        }
        stopPlayer()
        pendingDone = null
        val canTryAi = settings.ttsProvider != "none" &&
            settings.ttsBaseUrl.isNotBlank() &&
            (settings.ttsApiKey.isNotBlank() || settings.ttsProvider == "pollinations" || settings.ttsProvider == "custom")

        if (canTryAi) {
            onLoading(true)
            val format = settings.ttsFormat.ifBlank { "mp3" }
            val cacheKey = md5(settings.ttsBaseUrl + "|" + settings.ttsModel + "|" + settings.ttsVoice + "|" + speed + "|" + lang.code + "|" + trimmed) + "." + format
            val file = File(cacheDir, cacheKey)
            var bytes: ByteArray? = null
            if (file.exists() && file.length() > 0) {
                bytes = withContext(Dispatchers.IO) { runCatching { file.readBytes() }.getOrNull() }
            }
            if (bytes == null) {
                val result = client.synthesizeSpeech(
                    settings.ttsBaseUrl, settings.ttsApiKey, settings.ttsModel, settings.ttsVoice, format, trimmed, speed
                )
                bytes = result.getOrNull()
                if (bytes != null) {
                    withContext(Dispatchers.IO) { runCatching { file.writeBytes(bytes) } }
                }
            }
            onLoading(false)
            if (bytes != null && bytes.isNotEmpty()) {
                if (playFile(file, onDone)) {
                    onSource("ai")
                    return
                }
            }
        }
        onSource("device")
        speakDevice(trimmed, lang, onDone, speed)
    }

    private fun playFile(file: File, onDone: (() -> Unit)?): Boolean {
        return try {
            stopPlayer()
            val mp = MediaPlayer()
            mp.setDataSource(file.absolutePath)
            mp.setOnCompletionListener { finished ->
                if (player === finished) player = null
                finished.release()
                mainHandler.post { onDone?.invoke() }
            }
            mp.setOnErrorListener { failed, _, _ ->
                if (player === failed) player = null
                failed.release()
                true
            }
            mp.prepare()
            mp.start()
            player = mp
            true
        } catch (e: Exception) {
            false
        }
    }

    private fun speakDevice(text: String, lang: TargetLanguage, onDone: (() -> Unit)?, speed: Float) {
        val localeTag = if (containsArabic(text)) "ar-EG" else lang.localeTag
        pendingDone = onDone
        if (!ttsReady) {
            pendingDeviceText = Triple(text, localeTag, speed)
            return
        }
        speakDeviceNow(text, localeTag, speed)
    }

    private fun speakDeviceNow(text: String, localeTag: String, speed: Float) {
        val engine = tts ?: return
        try {
            val locale = Locale.forLanguageTag(localeTag)
            val res = engine.setLanguage(locale)
            if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                pendingDone = null
                return
            }
            engine.setSpeechRate(speed.coerceIn(0.5f, 2f))
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, UTTERANCE_ID)
        } catch (e: Exception) {
            pendingDone = null
        }
    }

    private fun containsArabic(text: String): Boolean = text.any { it.code in 0x0600..0x06FF }

    private fun stopPlayer() {
        try {
            player?.stop()
        } catch (_: Exception) {
        }
        try {
            player?.release()
        } catch (_: Exception) {
        }
        player = null
    }

    fun stopAll() {
        pendingDone = null
        pendingDeviceText = null
        stopPlayer()
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
    }

    fun release() {
        stopAll()
        try {
            tts?.shutdown()
        } catch (_: Exception) {
        }
        tts = null
    }

    private fun md5(input: String): String {
        val digest = MessageDigest.getInstance("MD5").digest(input.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { "%02x".format(it) }
    }

    companion object {
        private const val UTTERANCE_ID = "loghati_utterance"
    }
}
