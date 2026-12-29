package com.lisan.ai.ui

import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.lisan.ai.data.AiClient
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.ChatPreset
import com.lisan.ai.data.SettingsStore
import com.lisan.ai.data.Speaker
import com.lisan.ai.data.TtsPreset
import com.lisan.ai.data.content.CallCharacter
import com.lisan.ai.data.content.LibraryContent
import com.lisan.ai.data.db.ActivityDayEntity
import com.lisan.ai.data.db.AppDatabase
import com.lisan.ai.data.db.ChatMessageEntity
import com.lisan.ai.data.db.LessonProgressEntity
import com.lisan.ai.data.db.SavedWordEntity
import com.lisan.ai.data.model.TargetLanguage
import com.lisan.ai.reminder.ReminderScheduler
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.File
import java.time.LocalDate

class LisanViewModel(app: Application) : AndroidViewModel(app) {
    private val db = AppDatabase.get(app)
    private val store = SettingsStore(app)
    private val ai = AiClient()
    val speaker = Speaker(app)

    val settings: StateFlow<AppSettings?> = store.settings.stateIn(viewModelScope, SharingStarted.Eagerly, null)
    val progress: StateFlow<List<LessonProgressEntity>> =
        db.progressDao().observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val activityDays: StateFlow<List<ActivityDayEntity>> =
        db.activityDao().observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val savedWords: StateFlow<List<SavedWordEntity>> =
        db.savedWordDao().observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val userLinks: StateFlow<List<String>> =
        store.userLinks.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            val s = store.current()
            if (s.reminderEnabled) ReminderScheduler.schedule(getApplication(), s.reminderHour, s.reminderMinute)
        }
    }

    private fun currentSettings(): AppSettings = settings.value ?: AppSettings()

    private fun launchStore(block: suspend () -> Unit) {
        viewModelScope.launch { block() }
    }

    fun setLearnLang(code: String) = launchStore { store.setLearnLang(code) }
    fun setUiLang(lang: String) = launchStore { store.setUiLang(lang) }
    fun setTheme(theme: String) = launchStore { store.setTheme(theme) }

    fun applyTtsPreset(preset: TtsPreset) = launchStore { store.applyTtsPreset(preset) }
    fun updateTtsConfig(baseUrl: String, apiKey: String, model: String, voice: String, format: String) =
        launchStore { store.updateTtsConfig(baseUrl, apiKey, model, voice, format) }

    fun applyChatPreset(preset: ChatPreset) = launchStore { store.applyChatPreset(preset) }
    fun updateChatConfig(baseUrl: String, apiKey: String, model: String) =
        launchStore { store.updateChatConfig(baseUrl, apiKey, model) }

    fun setReminder(enabled: Boolean, hour: Int, minute: Int) = launchStore {
        store.setReminderEnabled(enabled)
        store.setReminderTime(hour, minute)
        if (enabled) ReminderScheduler.schedule(getApplication(), hour, minute) else ReminderScheduler.cancel(getApplication())
    }

    fun speak(
        text: String,
        lang: TargetLanguage,
        onSource: (String) -> Unit = {},
        onLoading: (Boolean) -> Unit = {},
        onDone: (() -> Unit)? = null
    ) {
        viewModelScope.launch {
            speaker.speak(text, lang, currentSettings(), onLoading = onLoading, onSource = onSource, onDone = onDone)
        }
    }

    fun stopSpeaking() {
        speaker.stopAll()
    }

    fun completeLesson(lessonId: String, lang: TargetLanguage, score: Int, total: Int) {
        viewModelScope.launch {
            val prev = db.progressDao().get(lessonId)
            val best = maxOf(prev?.bestScore ?: 0, score)
            db.progressDao().upsert(
                LessonProgressEntity(
                    lessonId = lessonId,
                    languageCode = lang.code,
                    bestScore = best,
                    totalQuestions = total,
                    completed = true,
                    updatedAt = System.currentTimeMillis()
                )
            )
            db.activityDao().insert(ActivityDayEntity(LocalDate.now().toString()))
        }
    }

    fun computeStreak(days: List<String>): Int {
        if (days.isEmpty()) return 0
        val set = days.mapNotNull { runCatching { LocalDate.parse(it) }.getOrNull() }.toSet()
        if (set.isEmpty()) return 0
        var cursor = LocalDate.now()
        if (!set.contains(cursor)) cursor = cursor.minusDays(1)
        if (!set.contains(cursor)) return 0
        var count = 0
        while (set.contains(cursor)) {
            count++
            cursor = cursor.minusDays(1)
        }
        return count
    }

    fun chatMessages(langCode: String): Flow<List<ChatMessageEntity>> = db.chatDao().observe(langCode)

    fun sendTutorMessage(lang: TargetLanguage, text: String, onDone: () -> Unit) {
        viewModelScope.launch {
            val s = currentSettings()
            db.chatDao().insert(ChatMessageEntity(languageCode = lang.code, role = "user", content = text, createdAt = System.currentTimeMillis()))
            if (s.chatProvider == "none" || s.chatBaseUrl.isBlank() || s.chatModel.isBlank()) {
                db.chatDao().insert(
                    ChatMessageEntity(
                        languageCode = lang.code,
                        role = "assistant",
                        content = "⚠️ عشان أقدر أرد عليك لازم تضيف مزود ذكاء اصطناعي من الإعدادات (زي Gemini أو Groq المجانيين).",
                        createdAt = System.currentTimeMillis()
                    )
                )
                onDone()
                return@launch
            }
            val history = db.chatDao().getAll(lang.code)
            val system = "You are Loghati AI (لغتي), a warm friendly ${lang.nativeName} tutor for an Arabic-speaking learner. " +
                "Reply mainly in easy Egyptian-friendly Arabic, keep it short (2-4 sentences), " +
                "include ${lang.nativeName} examples with Arabic transliteration/meaning where helpful, " +
                "gently correct the learner's mistakes by showing the right form, and ask one simple follow-up question. " +
                "Use plain text only, no markdown, no tables."
            val messages = mutableListOf("system" to system)
            history.takeLast(16).forEach { m ->
                messages.add((if (m.role == "assistant") "assistant" else "user") to m.content)
            }
            val res = ai.chatCompletion(s.chatBaseUrl, s.chatApiKey, s.chatModel, messages)
            val reply = res.getOrElse {
                "معلش، ماقدرتش أوصل للمزود دلوقتي: ${it.message?.take(120) ?: "خطأ غير معروف"}"
            }
            db.chatDao().insert(ChatMessageEntity(languageCode = lang.code, role = "assistant", content = reply, createdAt = System.currentTimeMillis()))
            onDone()
        }
    }

    fun clearChat(lang: TargetLanguage) {
        viewModelScope.launch { db.chatDao().clear(lang.code) }
    }

    fun characterReply(
        character: CallCharacter,
        lang: TargetLanguage,
        history: List<Pair<String, String>>,
        onReply: (String) -> Unit
    ) {
        viewModelScope.launch {
            val s = currentSettings()
            if (s.chatProvider == "none" || s.chatBaseUrl.isBlank() || s.chatModel.isBlank()) {
                onReply("")
                return@launch
            }
            val system = "You are ${character.name}: ${character.persona} " +
                "You are on a voice call with an Arabic-speaking learner of ${lang.nativeName}. " +
                "Always reply in ${lang.nativeName} with very short, simple, natural sentences (max 2 sentences, under 25 words). " +
                "Never break character, never use emojis or markdown. Ask one simple question back. " +
                "If the learner makes a mistake, gently repeat the correct phrase."
            val messages = mutableListOf("system" to system)
            history.takeLast(10).forEach { (role, content) ->
                messages.add((if (role == "char") "assistant" else "user") to content)
            }
            val res = ai.chatCompletion(s.chatBaseUrl, s.chatApiKey, s.chatModel, messages)
            onReply(res.getOrElse { "" })
        }
    }

    fun addWord(langCode: String, word: String, meaning: String) {
        val w = word.trim()
        if (w.isEmpty()) return
        viewModelScope.launch {
            db.savedWordDao().insert(
                SavedWordEntity(languageCode = langCode, word = w, meaning = meaning, createdAt = System.currentTimeMillis())
            )
        }
    }

    fun deleteWord(id: Long) {
        viewModelScope.launch { db.savedWordDao().delete(id) }
    }

    fun translateWord(word: String, lang: TargetLanguage, onResult: (String?) -> Unit) {
        viewModelScope.launch {
            val normalized = LibraryContent.normalizeWord(word)
            val local = LibraryContent.lookupMeaning(lang, word)
            if (local != null) {
                db.savedWordDao().insert(
                    SavedWordEntity(languageCode = lang.code, word = normalized, meaning = local, createdAt = System.currentTimeMillis())
                )
                onResult(local)
                return@launch
            }
            val s = currentSettings()
            if (s.chatProvider == "none" || s.chatBaseUrl.isBlank() || s.chatModel.isBlank()) {
                onResult(null)
                return@launch
            }
            val res = ai.chatCompletion(
                s.chatBaseUrl, s.chatApiKey, s.chatModel,
                listOf(
                    "system" to "You are a translation dictionary. Translate the given ${lang.nativeName} word to Arabic. Reply with ONLY the Arabic meaning in 1-3 words, no explanation, no punctuation.",
                    "user" to word
                )
            )
            val meaning = res.getOrNull()?.trim()?.take(80)?.takeIf { it.isNotEmpty() }
            if (meaning != null) {
                db.savedWordDao().insert(
                    SavedWordEntity(languageCode = lang.code, word = normalized, meaning = meaning, createdAt = System.currentTimeMillis())
                )
            }
            onResult(meaning)
        }
    }

    fun addUserLink(url: String) {
        viewModelScope.launch { store.addUserLink(url) }
    }

    fun removeUserLink(url: String) {
        viewModelScope.launch { store.removeUserLink(url) }
    }

    fun importVideo(context: Context, uri: Uri, onDone: (String?) -> Unit) {
        viewModelScope.launch {
            val path = runCatching {
                val resolver = context.contentResolver
                val ext = resolver.getType(uri)?.substringAfter("/")?.takeIf { it.length in 1..5 } ?: "mp4"
                val dir = File(context.filesDir, "user_videos").apply { mkdirs() }
                val outFile = File(dir, "user_video.$ext")
                resolver.openInputStream(uri)?.use { input ->
                    outFile.outputStream().use { output -> input.copyTo(output) }
                } ?: error("cannot open video")
                outFile.absolutePath
            }.getOrNull()
            if (path != null) store.setUserVideoPath(path)
            onDone(path)
        }
    }

    fun importSrt(context: Context, uri: Uri, onDone: (Boolean) -> Unit) {
        viewModelScope.launch {
            val text = runCatching {
                context.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
            }.getOrNull()
            if (!text.isNullOrBlank()) {
                store.setUserSrt(text)
                onDone(true)
            } else {
                onDone(false)
            }
        }
    }

    override fun onCleared() {
        speaker.release()
        super.onCleared()
    }
}
