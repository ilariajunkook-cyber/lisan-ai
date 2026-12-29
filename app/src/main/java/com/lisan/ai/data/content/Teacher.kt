package com.lisan.ai.data.content

import com.lisan.ai.data.model.Lesson
import com.lisan.ai.data.model.LessonKind
import com.lisan.ai.data.model.TargetLanguage

object Teacher {
    const val NAME_AR = "مستر آدم"
    const val NAME_EN = "Mr. Adam"
    const val EMOJI = "👨‍🏫"
    const val COLOR = 0xFF80DEEAL

    fun name(uiLang: String): String = if (uiLang == "en") NAME_EN else NAME_AR

    fun tag(uiLang: String): String = if (uiLang == "en") "Your teacher" else "معلّمك"

    fun talkLabel(uiLang: String): String = if (uiLang == "en") "Talk to the teacher" else "اتكلم مع المعلّم"

    fun homeGreeting(lang: TargetLanguage, uiLang: String): String =
        if (uiLang == "en") "Hi! I'm Mr. Adam. Let's learn ${lang.nativeName} together — one small step every day!"
        else "أهلًا يا بطل! أنا مستر آدم. هنعلم ${lang.arabicName} خطوة خطوة. ${Phrases.greeting()}"

    fun lessonIntro(lesson: Lesson, lang: TargetLanguage, uiLang: String): String =
        if (uiLang == "en") when (lesson.kind) {
            LessonKind.LETTERS -> "Let's learn the letters of ${lang.nativeName}. Tap each card to hear it, then try the quiz. No pressure!"
            LessonKind.SOUNDS -> "We'll practice ${lang.nativeName} sounds. Listen carefully and repeat after the voice, then try the quiz."
            LessonKind.WORDS -> "In \"${lesson.titleEn}\" we'll learn ${lesson.items.size} words. Look, listen, and try the quiz."
        } else when (lesson.kind) {
            LessonKind.LETTERS -> "يلا نتعلم حروف ${lang.arabicName} واحد واحد. اضغط على البطاقة تسمع النطق، وبعدين نلعب اختبار بسيط. متقلقش، معاك!"
            LessonKind.SOUNDS -> "في الدرس ده هنسمع أصوات ${lang.arabicName} ونتدرب عليها. اسمع بهدوء وكرّر مع الصوت، وبعدين نختبر نفسنا."
            LessonKind.WORDS -> "في درس «${lesson.titleAr}» هنشوف ${lesson.items.size} كلمة جديدة. بص على الصورة واسمع الكلمة، وبعدين اختبر نفسك."
        }

    fun encourage(correct: Boolean, uiLang: String, variant: Int): String {
        return if (uiLang == "en") {
            if (correct) listOf("Great job! 🌟", "Awesome! 👏", "Correct! Keep going 💪")[variant % 3]
            else listOf("No worries, listen again and retry 💡", "Almost! Try once more 🌱", "That's okay — give it another go ✨")[variant % 3]
        } else {
            if (correct) Phrases.correct() else Phrases.wrong()
        }
    }

    fun doneMessage(uiLang: String): String =
        if (uiLang == "en") "Well done! Lesson complete — I'm proud of you 🎉" else Phrases.done()

    fun character(lang: TargetLanguage): CallCharacter = CallCharacter(
        id = "teacher_${lang.code}",
        language = lang,
        name = NAME_AR,
        emoji = EMOJI,
        styleAr = "المعلّم — يشرح بالعربي ويصحح نطقك",
        greetingNative = "أهلًا يا بطل! أنا مستر آدم. ${Phrases.greeting()} قولّي كلمة أو جملة بالـ${lang.arabicName} وهساعدك في النطق.",
        greetingAr = "أهلًا يا بطل! أنا مستر آدم.",
        persona = "a warm Egyptian teacher who explains in easy Egyptian Arabic and helps with ${lang.nativeName} words and pronunciation",
        color = COLOR,
        isTeacher = true
    )
}
