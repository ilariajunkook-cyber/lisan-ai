package com.lisan.ai.data.curriculum

import com.lisan.ai.data.model.Course
import com.lisan.ai.data.model.ItemType
import com.lisan.ai.data.model.Lesson
import com.lisan.ai.data.model.LessonItem
import com.lisan.ai.data.model.TargetLanguage

fun lItem(
    id: String,
    text: String,
    nameAr: String,
    hintAr: String,
    example: String,
    exampleAr: String,
    emoji: String
): LessonItem = LessonItem(
    id = id,
    type = ItemType.LETTER,
    text = text,
    phonetic = nameAr,
    meaning = nameAr,
    hint = hintAr,
    example = example,
    exampleAr = exampleAr,
    emoji = emoji
)

fun wItem(
    id: String,
    word: String,
    phoneticAr: String,
    meaningAr: String,
    example: String,
    exampleAr: String,
    emoji: String,
    hintAr: String? = null
): LessonItem = LessonItem(
    id = id,
    type = ItemType.WORD,
    text = word,
    phonetic = phoneticAr,
    meaning = meaningAr,
    hint = hintAr,
    example = example,
    exampleAr = exampleAr,
    emoji = emoji
)

fun sItem(
    id: String,
    pattern: String,
    phoneticAr: String,
    meaningAr: String,
    hintAr: String,
    example: String,
    exampleAr: String,
    emoji: String
): LessonItem = wItem(id, pattern, phoneticAr, meaningAr, example, exampleAr, emoji, hintAr)

object Curriculum {
    private val courses: Map<TargetLanguage, Course> by lazy {
        mapOf(
            TargetLanguage.ENGLISH to englishCourse(),
            TargetLanguage.ITALIAN to italianCourse(),
            TargetLanguage.GERMAN to germanCourse(),
            TargetLanguage.SPANISH to spanishCourse()
        )
    }

    fun course(lang: TargetLanguage): Course = courses[lang] ?: englishCourse()

    fun findLesson(lang: TargetLanguage, lessonId: String): Lesson? =
        course(lang).units.flatMap { it.lessons }.firstOrNull { it.id == lessonId }

    fun totalLessons(lang: TargetLanguage): Int = course(lang).units.sumOf { it.lessons.size }

    fun allLessons(lang: TargetLanguage): List<Lesson> = course(lang).units.flatMap { it.lessons }
}
