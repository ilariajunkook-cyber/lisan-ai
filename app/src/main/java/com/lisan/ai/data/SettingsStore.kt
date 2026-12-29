package com.lisan.ai.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "lisan_prefs")

data class AppSettings(
    val learnLang: String = "",
    val uiLang: String = "ar",
    val theme: String = "system",
    val ttsProvider: String = "none",
    val ttsBaseUrl: String = "",
    val ttsApiKey: String = "",
    val ttsModel: String = "",
    val ttsVoice: String = "",
    val ttsFormat: String = "mp3",
    val chatProvider: String = "none",
    val chatBaseUrl: String = "",
    val chatApiKey: String = "",
    val chatModel: String = "",
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 19,
    val reminderMinute: Int = 0,
    val userVideoPath: String = "",
    val userSrt: String = "",
    val activeProfileId: Long = 0L,
    val placements: Map<String, String> = emptyMap()
)

data class TtsPreset(
    val id: String,
    val label: String,
    val baseUrl: String,
    val model: String,
    val defaultVoice: String,
    val voices: List<String>,
    val format: String
)

data class ChatPreset(
    val id: String,
    val label: String,
    val baseUrl: String,
    val model: String
)

object Presets {
    val tts: List<TtsPreset> = listOf(
        TtsPreset("none", "بدون (صوت الجهاز)", "", "", "", emptyList(), "mp3"),
        TtsPreset(
            "openai", "OpenAI", "https://api.openai.com/v1", "gpt-4o-mini-tts", "alloy",
            listOf("alloy", "nova", "echo", "shimmer", "onyx"), "mp3"
        ),
        TtsPreset(
            "groq", "Groq (مجاني)", "https://api.groq.com/openai/v1", "canopylabs/orpheus-v1-english", "autumn",
            listOf("autumn", "diana", "hannah", "austin", "daniel", "troy"), "wav"
        ),
        TtsPreset(
            "pollinations", "Pollinations", "https://gen.pollinations.ai/v1", "openai/tts-1", "nova",
            listOf("nova", "alloy", "echo", "onyx", "shimmer", "fable"), "mp3"
        ),
        TtsPreset("custom", "مخصص", "", "", "", emptyList(), "mp3")
    )

    val chat: List<ChatPreset> = listOf(
        ChatPreset("none", "بدون", "", ""),
        ChatPreset("gemini", "Gemini (مجاني)", "https://generativelanguage.googleapis.com/v1beta/openai", "gemini-2.5-flash"),
        ChatPreset("groq", "Groq (مجاني)", "https://api.groq.com/openai/v1", "llama-3.3-70b-versatile"),
        ChatPreset("openrouter", "OpenRouter (مجاني)", "https://openrouter.ai/api/v1", "meta-llama/llama-3.2-3b-instruct:free"),
        ChatPreset("ollama", "Ollama (محلي)", "http://10.0.2.2:11434/v1", "llama3.2"),
        ChatPreset("custom", "مخصص", "", "")
    )

    fun ttsPreset(id: String): TtsPreset = tts.firstOrNull { it.id == id } ?: tts.first()
    fun chatPreset(id: String): ChatPreset = chat.firstOrNull { it.id == id } ?: chat.first()
}

class SettingsStore(private val context: Context) {
    private val ds = context.dataStore

    private val keyLearnLang = stringPreferencesKey("learn_lang")
    private val keyUiLang = stringPreferencesKey("ui_lang")
    private val keyTheme = stringPreferencesKey("theme")
    private val keyTtsProvider = stringPreferencesKey("tts_provider")
    private val keyTtsBaseUrl = stringPreferencesKey("tts_base_url")
    private val keyTtsApiKey = stringPreferencesKey("tts_api_key")
    private val keyTtsModel = stringPreferencesKey("tts_model")
    private val keyTtsVoice = stringPreferencesKey("tts_voice")
    private val keyTtsFormat = stringPreferencesKey("tts_format")
    private val keyChatProvider = stringPreferencesKey("chat_provider")
    private val keyChatBaseUrl = stringPreferencesKey("chat_base_url")
    private val keyChatApiKey = stringPreferencesKey("chat_api_key")
    private val keyChatModel = stringPreferencesKey("chat_model")
    private val keyReminderEnabled = booleanPreferencesKey("reminder_enabled")
    private val keyReminderHour = intPreferencesKey("reminder_hour")
    private val keyReminderMinute = intPreferencesKey("reminder_minute")
    private val keyUserLinks = stringPreferencesKey("user_video_links")
    private val keyUserVideoPath = stringPreferencesKey("user_video_path")
    private val keyUserSrt = stringPreferencesKey("user_srt")
    private val keyActiveProfile = longPreferencesKey("active_profile_id")
    private val keyPlacementEn = stringPreferencesKey("placement_en")
    private val keyPlacementIt = stringPreferencesKey("placement_it")
    private val keyPlacementDe = stringPreferencesKey("placement_de")
    private val keyPlacementEs = stringPreferencesKey("placement_es")

    val settings: Flow<AppSettings> = ds.data.map { p ->
        val placements = buildMap {
            p[keyPlacementEn]?.let { put("en", it) }
            p[keyPlacementIt]?.let { put("it", it) }
            p[keyPlacementDe]?.let { put("de", it) }
            p[keyPlacementEs]?.let { put("es", it) }
        }
        AppSettings(
            learnLang = p[keyLearnLang] ?: "",
            uiLang = p[keyUiLang] ?: "ar",
            theme = p[keyTheme] ?: "system",
            ttsProvider = p[keyTtsProvider] ?: "none",
            ttsBaseUrl = p[keyTtsBaseUrl] ?: "",
            ttsApiKey = SecretCrypto.decrypt(p[keyTtsApiKey] ?: ""),
            ttsModel = p[keyTtsModel] ?: "",
            ttsVoice = p[keyTtsVoice] ?: "",
            ttsFormat = p[keyTtsFormat] ?: "mp3",
            chatProvider = p[keyChatProvider] ?: "none",
            chatBaseUrl = p[keyChatBaseUrl] ?: "",
            chatApiKey = SecretCrypto.decrypt(p[keyChatApiKey] ?: ""),
            chatModel = p[keyChatModel] ?: "",
            reminderEnabled = p[keyReminderEnabled] ?: false,
            reminderHour = p[keyReminderHour] ?: 19,
            reminderMinute = p[keyReminderMinute] ?: 0,
            userVideoPath = p[keyUserVideoPath] ?: "",
            userSrt = p[keyUserSrt] ?: "",
            activeProfileId = p[keyActiveProfile] ?: 0L,
            placements = placements
        )
    }

    val userLinks: Flow<List<String>> = ds.data.map { p ->
        (p[keyUserLinks] ?: "").split("\n").map { it.trim() }.filter { it.isNotEmpty() }
    }

    suspend fun current(): AppSettings = settings.first()

    suspend fun setLearnLang(code: String) = ds.edit { it[keyLearnLang] = code }
    suspend fun setUiLang(lang: String) = ds.edit { it[keyUiLang] = lang }
    suspend fun setTheme(theme: String) = ds.edit { it[keyTheme] = theme }

    suspend fun applyTtsPreset(preset: TtsPreset) = ds.edit { prefs ->
        prefs[keyTtsProvider] = preset.id
        if (preset.id != "custom") {
            prefs[keyTtsBaseUrl] = preset.baseUrl
            prefs[keyTtsModel] = preset.model
            prefs[keyTtsVoice] = preset.defaultVoice
            prefs[keyTtsFormat] = preset.format
        }
    }

    suspend fun updateTtsConfig(baseUrl: String, apiKey: String, model: String, voice: String, format: String) {
        ds.edit { prefs ->
            prefs[keyTtsBaseUrl] = baseUrl.trim()
            prefs[keyTtsApiKey] = SecretCrypto.encrypt(apiKey.trim())
            prefs[keyTtsModel] = model.trim()
            prefs[keyTtsVoice] = voice.trim()
            prefs[keyTtsFormat] = format.trim().ifEmpty { "mp3" }
        }
    }

    suspend fun setTtsVoice(voice: String) = ds.edit { it[keyTtsVoice] = voice }

    suspend fun applyChatPreset(preset: ChatPreset) = ds.edit { prefs ->
        prefs[keyChatProvider] = preset.id
        if (preset.id != "custom") {
            prefs[keyChatBaseUrl] = preset.baseUrl
            prefs[keyChatModel] = preset.model
        }
    }

    suspend fun updateChatConfig(baseUrl: String, apiKey: String, model: String) {
        ds.edit { prefs ->
            prefs[keyChatBaseUrl] = baseUrl.trim()
            prefs[keyChatApiKey] = SecretCrypto.encrypt(apiKey.trim())
            prefs[keyChatModel] = model.trim()
        }
    }

    suspend fun setReminderEnabled(enabled: Boolean) = ds.edit { it[keyReminderEnabled] = enabled }

    suspend fun setReminderTime(hour: Int, minute: Int) = ds.edit {
        it[keyReminderHour] = hour.coerceIn(0, 23)
        it[keyReminderMinute] = minute.coerceIn(0, 59)
    }

    suspend fun addUserLink(url: String) {
        val clean = url.trim()
        if (clean.isEmpty()) return
        ds.edit { prefs ->
            val existing = (prefs[keyUserLinks] ?: "").split("\n").map { it.trim() }.filter { it.isNotEmpty() }.toMutableList()
            if (!existing.contains(clean)) existing.add(0, clean)
            prefs[keyUserLinks] = existing.joinToString("\n")
        }
    }

    suspend fun removeUserLink(url: String) {
        ds.edit { prefs ->
            val existing = (prefs[keyUserLinks] ?: "").split("\n").map { it.trim() }.filter { it.isNotEmpty() && it != url }
            prefs[keyUserLinks] = existing.joinToString("\n")
        }
    }

    suspend fun setUserVideoPath(path: String) = ds.edit { it[keyUserVideoPath] = path }
    suspend fun setUserSrt(text: String) = ds.edit { it[keyUserSrt] = text }
    suspend fun setActiveProfileId(id: Long) = ds.edit { it[keyActiveProfile] = id }

    suspend fun setPlacement(code: String, value: String) = ds.edit { prefs ->
        when (code) {
            "en" -> prefs[keyPlacementEn] = value
            "it" -> prefs[keyPlacementIt] = value
            "de" -> prefs[keyPlacementDe] = value
            "es" -> prefs[keyPlacementEs] = value
        }
    }
}
