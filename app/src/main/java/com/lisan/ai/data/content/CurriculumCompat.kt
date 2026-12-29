package com.lisan.ai.data.content

import com.lisan.ai.data.model.Course
import com.lisan.ai.data.model.Lesson
import com.lisan.ai.data.model.TargetLanguage

object Curriculum {
    fun course(lang: TargetLanguage): Course = com.lisan.ai.data.curriculum.Curriculum.course(lang)
    fun findLesson(lang: TargetLanguage, lessonId: String): Lesson? =
        com.lisan.ai.data.curriculum.Curriculum.findLesson(lang, lessonId)
    fun totalLessons(lang: TargetLanguage): Int = com.lisan.ai.data.curriculum.Curriculum.totalLessons(lang)
    fun allLessons(lang: TargetLanguage): List<Lesson> = com.lisan.ai.data.curriculum.Curriculum.allLessons(lang)
}
