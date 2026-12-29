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
import com.lisan.ai.data.content.Badges
import com.lisan.ai.data.content.CallCharacter
import com.lisan.ai.data.content.Curriculum
import com.lisan.ai.data.content.LibraryContent
import com.lisan.ai.data.content.Scenario
import com.lisan.ai.data.db.AchievementEntity
import com.lisan.ai.data.db.ActivityDayEntity
import com.lisan.ai.data.db.AppDatabase
import com.lisan.ai.data.db.ChatMessageEntity
import com.lisan.ai.data.db.LessonProgressEntity
import com.lisan.ai.data.db.ProfileEntity
import com.lisan.ai.data.db.SavedWordEntity
import com.lisan.ai.data.model.TargetLanguage
import com.lisan.ai.reminder.ReminderScheduler
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.File
import java.time.LocalDate

class LisanViewModel(app: Application) : AndroidViewModel(app) {
    private val db = AppDatabase.get(app)
    private val store = SettingsStore(app)
    private val ai = AiClient()
    val speaker = Speaker(app)

    val speechSpeed = MutableStateFlow(1.0f)

    val settings: StateFlow<AppSettings?> = store.settings.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    val profiles: StateFlow<List<ProfileEntity>> =
        db.profileDao().observeAll().stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val activeProfile: StateFlow<ProfileEntity?> = combine(profiles, settings) { list, s ->
        val id = s?.activeProfileId ?: 0L
        list.firstOrNull { it.id == id } ?: list.firstOrNull()
    }.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    val progress: StateFlow<List<LessonProgressEntity>> = activeProfile.flatMapLatest { p ->
        if (p == null) flowOf(emptyList()) else db.progressDao().observeAll(p.id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activityDays: StateFlow<List<ActivityDayEntity>> = activeProfile.flatMapLatest { p ->
        if (p == null) flowOf(emptyList()) else db.activityDao().observeAll(p.id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedWords: StateFlow<List<SavedWordEntity>> = activeProfile.flatMapLatest { p ->
        if (p == null) flowOf(emptyList()) else db.savedWordDao().observeAll(p.id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val achievements: StateFlow<List<AchievementEntity>> = activeProfile.flatMapLatest { p ->
        if (p == null) flowOf(emptyList()) else db.achievementDao().observeAll(p.id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val userLinks: StateFlow<List<String>> =
        store.userLinks.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            val s = store.current()
            val existing = db.profileDao().getAll()
            if (existing.isEmpty()) {
                val id = db.profileDao().insert(
                    ProfileEntity(name = "أنا", emoji = "😀", xp = 0, createdAt = System.currentTimeMillis())
                )
                store.setActiveProfileId(id)
            } else if (s.activeProfileId <= 0L || existing.none { it.id == s.activeProfileId }) {
                store.setActiveProfileId(existing.first().id)
            }
            if (s.reminderEnabled) ReminderScheduler.schedule(getApplication(), s.reminderHour, s.reminderMinute)
        }
    }

    private fun currentSettings(): AppSettings = settings.value ?: AppSettings()

    private fun launchStore(block: suspend () -> Unit) {
        viewModelScope.launch { block() }
    }

    fun setSpeechSpeed(speed: Float) {
        speechSpeed.value = speed
    }

    fun setLearnLang(code: String) = launchStore { store.setLearnLang(code) }
    fun setUiLang(lang: String) = launchStore { store.setUiLang(lang) }
    fun setTheme(theme: String) = launchStore { store.setTheme(theme) }

    fun setPlacement(code: String, unitIndex: Int, score: Int, total: Int) =
        launchStore { store.setPlacement(code, "$unitIndex|$score|$total") }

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
            speaker.speak(
                text, lang, currentSettings(),
                onLoading = onLoading, onSource = onSource, onDone = onDone, speed = speechSpeed.value
            )
        }
    }

    fun stopSpeaking() {
        speaker.stopAll()
    }

    // ---- Profiles ----

    fun addProfile(name: String, emoji: String) {
        viewModelScope.launch {
            val cleanName = name.trim().ifEmpty { "أنا" }
            val cleanEmoji = emoji.trim().ifEmpty { "😀" }
            val id = db.profileDao().insert(
                ProfileEntity(name = cleanName, emoji = cleanEmoji, xp = 0, createdAt = System.currentTimeMillis())
            )
            store.setActiveProfileId(id)
        }
    }

    fun switchProfile(id: Long) {
        viewModelScope.launch { store.setActiveProfileId(id) }
    }

    fun deleteProfile(id: Long) {
        viewModelScope.launch {
            if (db.profileDao().count() <= 1) return@launch
            db.profileDao().purgeProgress(id)
            db.profileDao().purgeChat(id)
            db.profileDao().purgeDays(id)
            db.profileDao().purgeWords(id)
            db.profileDao().purgeAchievements(id)
            db.profileDao().deleteById(id)
            val rest = db.profileDao().getAll()
            if (rest.isNotEmpty() && store.current().activeProfileId == id) {
                store.setActiveProfileId(rest.first().id)
            }
        }
    }

    // ---- Achievements & XP ----

    private suspend fun unlock(profileId: Long, key: String, now: Long = System.currentTimeMillis()) {
        db.achievementDao().unlock(AchievementEntity(profileId = profileId, key = key, unlockedAt = now))
    }

    private suspend fun evaluateAchievements(profileId: Long, lang: TargetLanguage) {
        val now = System.currentTimeMillis()
        if (db.progressDao().countCompleted(profileId) >= 1) unlock(profileId, "first_lesson", now)
        val doneIds = db.progressDao().getAll(profileId)
            .filter { it.completed && it.languageCode == lang.code }
            .map { it.lessonId }
            .toSet()
        val unitDone = Curriculum.course(lang).units.any { unit ->
            unit.lessons.isNotEmpty() && unit.lessons.all { it.id in doneIds }
        }
        if (unitDone) unlock(profileId, "unit_complete", now)
        val streak = computeStreak(db.activityDao().getDays(profileId))
        if (streak >= 3) unlock(profileId, "streak_3", now)
        if (streak >= 7) unlock(profileId, "streak_7", now)
    }

    private suspend fun evaluateWordAchievements(profileId: Long) {
        val count = db.savedWordDao().count(profileId)
        val now = System.currentTimeMillis()
        if (count >= 10) unlock(profileId, "words_10", now)
        if (count >= 100) unlock(profileId, "words_100", now)
    }

    private suspend fun saveWordInternal(profileId: Long, langCode: String, rawWord: String, meaning: String) {
        val normalized = LibraryContent.normalizeWord(rawWord)
        if (normalized.isEmpty()) return
        val rowId = db.savedWordDao().insert(
            SavedWordEntity(
                profileId = profileId,
                languageCode = langCode,
                word = normalized,
                meaning = meaning,
                createdAt = System.currentTimeMillis()
            )
        )
        if (rowId != -1L) {
            db.profileDao().addXp(profileId, 1)
            evaluateWordAchievements(profileId)
        }
    }

    // ---- Lessons (mastery-based: >= 60% counts as completed) ----

    fun completeLesson(lessonId: String, lang: TargetLanguage, score: Int, total: Int) {
        val pid = activeProfile.value?.id ?: return
        viewModelScope.launch {
            val prev = db.progressDao().get(pid, lessonId)
            val mastery = if (total > 0) (score * 100) / total else 100
            val mastered = mastery >= 60
            val completed = (prev?.completed == true) || mastered
            val best = maxOf(prev?.bestScore ?: 0, score)
            db.progressDao().upsert(
                LessonProgressEntity(
                    profileId = pid,
                    lessonId = lessonId,
                    languageCode = lang.code,
                    bestScore = best,
                    totalQuestions = total,
                    completed = completed,
                    updatedAt = System.currentTimeMillis()
                )
            )
            if (mastered) {
                db.activityDao().insert(ActivityDayEntity(profileId = pid, day = LocalDate.now().toString()))
            }
            db.profileDao().addXp(pid, 5 + score * 2)
            evaluateAchievements(pid, lang)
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

    // ---- Tutor chat ----

    fun chatMessages(langCode: String): Flow<List<ChatMessageEntity>> = activeProfile.flatMapLatest { p ->
        if (p == null) flowOf(emptyList()) else db.chatDao().observe(p.id, langCode)
    }

    fun sendTutorMessage(lang: TargetLanguage, text: String, onDone: () -> Unit) {
        val pid = activeProfile.value?.id ?: 0L
        viewModelScope.launch {
            val s = currentSettings()
            db.chatDao().insert(
                ChatMessageEntity(
                    profileId = pid,
                    languageCode = lang.code,
                    role = "user",
                    content = text,
                    createdAt = System.currentTimeMillis()
                )
            )
            db.profileDao().addXp(pid, 2)
            unlock(pid, "first_tutor")
            if (s.chatProvider == "none" || s.chatBaseUrl.isBlank() || s.chatModel.isBlank()) {
                db.chatDao().insert(
                    ChatMessageEntity(
                        profileId = pid,
                        languageCode = lang.code,
                        role = "assistant",
                        content = "⚠️ عشان أقدر أرد عليك لازم تضيف مزود ذكاء اصطناعي من الإعدادات (زي Gemini أو Groq المجانيين).",
                        createdAt = System.currentTimeMillis()
                    )
                )
                onDone()
                return@launch
            }
            val history = db.chatDao().getAll(pid, lang.code)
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
            db.chatDao().insert(
                ChatMessageEntity(
                    profileId = pid,
                    languageCode = lang.code,
                    role = "assistant",
                    content = reply,
                    createdAt = System.currentTimeMillis()
                )
            )
            onDone()
        }
    }

    fun clearChat(lang: TargetLanguage) {
        val pid = activeProfile.value?.id ?: return
        viewModelScope.launch { db.chatDao().clear(pid, lang.code) }
    }

    // ---- Character calls ----

    fun characterReply(
        character: CallCharacter,
        lang: TargetLanguage,
        history: List<Pair<String, String>>,
        onReply: (String) -> Unit
    ) {
        val pid = activeProfile.value?.id ?: 0L
        viewModelScope.launch {
            val s = currentSettings()
            if (s.chatProvider == "none" || s.chatBaseUrl.isBlank() || s.chatModel.isBlank()) {
                onReply("")
                return@launch
            }
            val system = if (character.isTeacher) {
                "You are Mr. Adam (مستر آدم), a warm Egyptian teacher of ${lang.nativeName} for Arabic-speaking learners. " +
                    "Answer in easy Egyptian Arabic mixed with short ${lang.nativeName} words and examples. " +
                    "Explain pronunciation simply, correct the learner's pronunciation gently by repeating the correct word, " +
                    "add one short encouraging Arabic phrase, and end with one simple question. " +
                    "Keep replies to 2-4 short sentences, plain text only, no markdown."
            } else {
                "You are ${character.name}: ${character.persona} " +
                    "You are on a voice call with an Arabic-speaking learner of ${lang.nativeName}. " +
                    "Always reply in ${lang.nativeName} with very short, simple, natural sentences (max 2 sentences, under 25 words). " +
                    "Never break character, never use emojis or markdown. Ask one simple question back. " +
                    "If the learner makes a mistake, gently repeat the correct phrase."
            }
            val messages = mutableListOf("system" to system)
            history.takeLast(10).forEach { (role, content) ->
                messages.add((if (role == "char") "assistant" else "user") to content)
            }
            val res = ai.chatCompletion(s.chatBaseUrl, s.chatApiKey, s.chatModel, messages)
            val reply = res.getOrNull().orEmpty()
            if (reply.isNotBlank()) {
                db.profileDao().addXp(pid, 2)
                unlock(pid, "first_call")
            }
            onReply(reply)
        }
    }

    // ---- Scenario conversations ----

    private fun parseScenarioOutput(raw: String, mainKey: String): Pair<String, List<String>> {
        var main = ""
        val sugg = mutableListOf<String>()
        raw.lines().forEach { line ->
            val t = line.trim()
            when {
                t.startsWith("$mainKey:", true) -> main = t.substringAfter(":").trim()
                t.startsWith("REPLY:", true) && main.isEmpty() -> main = t.substringAfter(":").trim()
                t.startsWith("LINE:", true) && main.isEmpty() -> main = t.substringAfter(":").trim()
                t.startsWith("S1:", true) || t.startsWith("S2:", true) || t.startsWith("S3:", true) -> {
                    val v = t.substringAfter(":").trim().trim('"')
                    if (v.isNotEmpty()) sugg.add(v)
                }
            }
        }
        if (main.isEmpty() && sugg.isEmpty()) main = raw.trim().take(200)
        return main to sugg
    }

    fun scenarioOpening(scenario: Scenario, npc: CallCharacter, lang: TargetLanguage, onResult: (String, List<String>) -> Unit) {
        viewModelScope.launch {
            val s = currentSettings()
            if (s.chatProvider == "none" || s.chatBaseUrl.isBlank() || s.chatModel.isBlank()) {
                onResult("", emptyList())
                return@launch
            }
            val system = "You are ${npc.name}, ${npc.persona} The scene is: ${scenario.titleAr}. " +
                "The learner is an Arabic speaker practicing ${lang.nativeName}; their goal: ${scenario.goalAr}. " +
                "Start the conversation in ${lang.nativeName} with ONE short natural opening line (max 15 words). " +
                "Then give 3 short suggested replies the learner could say next, in ${lang.nativeName}. " +
                "Reply with exactly these lines and nothing else:\nLINE: <opening>\nS1: <suggestion>\nS2: <suggestion>\nS3: <suggestion>"
            val res = ai.chatCompletion(s.chatBaseUrl, s.chatApiKey, s.chatModel, listOf("system" to system, "user" to "Start the scene."))
            val raw = res.getOrNull().orEmpty()
            val (line, sugg) = parseScenarioOutput(raw, "LINE")
            onResult(line, sugg)
        }
    }

    fun scenarioTurn(
        scenario: Scenario,
        npc: CallCharacter,
        lang: TargetLanguage,
        history: List<Pair<String, String>>,
        onResult: (String, List<String>) -> Unit
    ) {
        val pid = activeProfile.value?.id ?: 0L
        viewModelScope.launch {
            val s = currentSettings()
            if (s.chatProvider == "none" || s.chatBaseUrl.isBlank() || s.chatModel.isBlank()) {
                onResult("", emptyList())
                return@launch
            }
            val system = "You are ${npc.name}, ${npc.persona} The scene is: ${scenario.titleAr}. " +
                "The learner is an Arabic speaker practicing ${lang.nativeName}; their goal: ${scenario.goalAr}. " +
                "Reply in ${lang.nativeName} with 1-2 short simple sentences, stay in character, " +
                "gently repeat the correct form if the learner makes a mistake, and keep the scene moving. " +
                "Also give 3 short suggested replies the learner could say next, in ${lang.nativeName}. " +
                "Reply with exactly these lines and nothing else:\nREPLY: <your reply>\nS1: <suggestion>\nS2: <suggestion>\nS3: <suggestion>"
            val messages = mutableListOf("system" to system)
            history.takeLast(12).forEach { (role, content) ->
                messages.add((if (role == "npc") "assistant" else "user") to content)
            }
            val res = ai.chatCompletion(s.chatBaseUrl, s.chatApiKey, s.chatModel, messages)
            val raw = res.getOrNull().orEmpty()
            val (reply, sugg) = parseScenarioOutput(raw, "REPLY")
            if (reply.isNotBlank()) {
                db.profileDao().addXp(pid, 2)
                unlock(pid, "first_call")
            }
            onResult(reply, sugg)
        }
    }

    fun scenarioReport(scenario: Scenario, lang: TargetLanguage, transcript: String, onResult: (String) -> Unit) {
        viewModelScope.launch {
            val s = currentSettings()
            if (s.chatProvider == "none" || s.chatBaseUrl.isBlank() || s.chatModel.isBlank()) {
                onResult("محتاج مزود ذكاء اصطناعي عشان التقرير.")
                return@launch
            }
            val system = "You are a friendly ${lang.nativeName} speaking coach for Arabic speakers. Evaluate this role-play conversation. " +
                "Give estimated scores from 0 to 10 for speaking fluency and vocabulary used, " +
                "list up to 5 useful new ${lang.nativeName} words from the conversation with their Arabic meaning, " +
                "and 2-3 short improvement tips in Arabic. " +
                "Reply with exactly these lines and nothing else:\nFLUENCY: <number>\nVOCAB: <number>\nWORDS: word1 = معنى, word2 = معنى\nTIPS: tip1 | tip2 | tip3"
            val res = ai.chatCompletion(
                s.chatBaseUrl, s.chatApiKey, s.chatModel,
                listOf("system" to system, "user" to transcript.take(3000))
            )
            onResult(res.getOrElse { "معلش، ماقدرتش أعمل التقرير دلوقتي: ${it.message?.take(120) ?: ""}" })
        }
    }

    // ---- Words & translation ----

    fun addWord(langCode: String, word: String, meaning: String) {
        val pid = activeProfile.value?.id ?: return
        viewModelScope.launch { saveWordInternal(pid, langCode, word, meaning) }
    }

    fun deleteWord(id: Long) {
        viewModelScope.launch { db.savedWordDao().delete(id) }
    }

    fun translateWord(word: String, lang: TargetLanguage, onResult: (String?) -> Unit) {
        val pid = activeProfile.value?.id ?: 0L
        viewModelScope.launch {
            val local = LibraryContent.lookupMeaning(lang, word)
            if (local != null) {
                saveWordInternal(pid, lang.code, word, local)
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
                saveWordInternal(pid, lang.code, word, meaning)
            }
            onResult(meaning)
        }
    }

    // ---- Watch ----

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

    fun badgeDefs() = Badges.all

    override fun onCleared() {
        speaker.release()
        super.onCleared()
    }
}
