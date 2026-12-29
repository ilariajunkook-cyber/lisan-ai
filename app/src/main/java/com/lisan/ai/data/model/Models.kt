package com.lisan.ai.data.model

enum class TargetLanguage(
    val code: String,
    val arabicName: String,
    val nativeName: String,
    val localeTag: String,
    val flag: String
) {
    ENGLISH("en", "الإنجليزية", "English", "en-US", "🇺🇸"),
    ITALIAN("it", "الإيطالية", "Italiano", "it-IT", "🇮🇹"),
    GERMAN("de", "الألمانية", "Deutsch", "de-DE", "🇩🇪"),
    SPANISH("es", "الإسبانية", "Español", "es-ES", "🇪🇸");

    companion object {
        fun fromCode(code: String?): TargetLanguage = entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}

enum class ItemType { LETTER, WORD, SENTENCE }

enum class LessonKind { LETTERS, SOUNDS, WORDS }

data class LessonItem(
    val id: String,
    val type: ItemType,
    val text: String,
    val phonetic: String,
    val meaning: String,
    val hint: String? = null,
    val example: String? = null,
    val exampleAr: String? = null,
    val emoji: String? = null
)

data class Lesson(
    val id: String,
    val titleAr: String,
    val titleEn: String,
    val kind: LessonKind,
    val items: List<LessonItem>
)

data class CourseUnit(
    val id: String,
    val titleAr: String,
    val titleEn: String,
    val emoji: String,
    val lessons: List<Lesson>
)

data class Course(
    val language: TargetLanguage,
    val units: List<CourseUnit>
)
