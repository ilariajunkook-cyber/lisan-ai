package com.lisan.ai.data.content

data class BadgeDef(
    val key: String,
    val emoji: String,
    val titleAr: String,
    val titleEn: String,
    val descAr: String,
    val descEn: String
) {
    fun title(lang: String): String = if (lang == "en") titleEn else titleAr
    fun desc(lang: String): String = if (lang == "en") descEn else descAr
}

object Badges {
    val all: List<BadgeDef> = listOf(
        BadgeDef("first_lesson", "🎓", "أول درس", "First lesson", "خلّص أول درس ليك", "Complete your first lesson"),
        BadgeDef("streak_3", "🔥", "3 أيام متصلة", "3-day streak", "ذاكر 3 أيام ورا بعض", "Study 3 days in a row"),
        BadgeDef("streak_7", "🏆", "7 أيام متصلة", "7-day streak", "ذاكر 7 أيام ورا بعض", "Study 7 days in a row"),
        BadgeDef("words_10", "⭐", "10 كلمات محفوظة", "10 saved words", "احفظ 10 كلمات في كلماتي", "Save 10 words in My Words"),
        BadgeDef("words_100", "📚", "100 كلمة محفوظة", "100 saved words", "احفظ 100 كلمة في كلماتي", "Save 100 words in My Words"),
        BadgeDef("unit_complete", "🧩", "إكمال وحدة كاملة", "Unit complete", "خلّص كل دروس وحدة واحدة", "Finish all lessons of one unit"),
        BadgeDef("first_tutor", "🧑‍🏫", "أول محادثة مع المدرّس", "First tutor chat", "ابعث رسالة للمدرّس الذكي", "Send a message to the AI tutor"),
        BadgeDef("first_call", "📞", "أول مكالمة مع شخصية", "First character call", "اتكلم مع شخصية كرتونية", "Talk with a cartoon character")
    )
}

object Xp {
    const val PER_LEVEL = 100

    fun levelOf(xp: Int): Int = xp / PER_LEVEL + 1
    fun xpIntoLevel(xp: Int): Int = xp % PER_LEVEL
    fun progress(xp: Int): Float = (xp % PER_LEVEL) / PER_LEVEL.toFloat()
}
