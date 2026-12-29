package com.lisan.ai.data.content

import com.lisan.ai.data.curriculum.Curriculum
import com.lisan.ai.data.model.Lesson
import com.lisan.ai.data.model.LessonKind
import com.lisan.ai.data.model.TargetLanguage

data class LessonGuideInfo(
    val level: String,
    val explanationAr: String,
    val grammarRuleAr: String
)

object LessonGuide {
    fun levelOf(lang: TargetLanguage, lessonId: String): String {
        val course = Curriculum.course(lang)
        val unitIndex = course.units.indexOfFirst { u -> u.lessons.any { it.id == lessonId } }
        return if (unitIndex in 6..7) "A2" else "A1"
    }

    fun previousLesson(lang: TargetLanguage, lessonId: String): Lesson? {
        val all = Curriculum.allLessons(lang)
        val idx = all.indexOfFirst { it.id == lessonId }
        return if (idx > 0) all[idx - 1] else null
    }

    fun guide(lang: TargetLanguage, lesson: Lesson): LessonGuideInfo {
        val level = levelOf(lang, lesson.id)
        val explanation = when (lesson.kind) {
            LessonKind.LETTERS -> "في الدرس ده هنتعلم حروف ${lang.arabicName} كلها من الأول. كل حرف هنسمع اسمه ونطقه ونشوف كلمة مشهورة بتبدأ بيه عشان يثبت في دماغك. خد وقتك واضغط على كل حرف تسمعه."
            LessonKind.SOUNDS -> "الدرس ده عن أصوات مهمة في ${lang.arabicName} بتفرق في النطق. هنسمع كل صوت مع كلمة مثال، وبعدين نتدرب عليه في الاختبار. كرر الصوت بصوت عالي مع كل بطاقة."
            LessonKind.WORDS -> "الدرس ده فيه ${lesson.items.size} كلمة أساسية في موضوع «${lesson.titleAr}». كل كلمة معاها معناها بالعربي ومعنى وجملة كاملة تستخدمها في الكلام. اقرأ الجملة بصوت عالي عشان تحفظ الكلمة في سياقها."
        }
        return LessonGuideInfo(level, explanation, ruleFor(lang, lesson))
    }

    private fun ruleFor(lang: TargetLanguage, lesson: Lesson): String {
        val id = lesson.id
        return when {
            lesson.kind == LessonKind.LETTERS -> when (lang) {
                TargetLanguage.ENGLISH -> "قاعدة سريعة: الإنجليزية 26 حرف، وبعض الحروف ليها أكتر من صوت (زي C و G). الحروف المتحركة a e i o u هي اللي بتحدد نطق الكلمة."
                TargetLanguage.ITALIAN -> "قاعدة سريعة: الإيطالية 21 حرف + حروف مشددة. معظم الكلمات بتتنطق زي ما هي مكتوبة، و C و G بيغيروا صوتهم قبل e و i."
                TargetLanguage.GERMAN -> "قاعدة سريعة: الألمانية 26 حرف + ä ö ü ß. كل الأسماء بتتكتب بحرف كبير، و W تُنطق «ڤ» و V تُنطق «ف» غالبًا."
                TargetLanguage.SPANISH -> "قاعدة سريعة: الإسبانية 27 حرف مع Ñ. الحروف المتحركة a e i o u قصيرة وواضحة، و H صامتة دائمًا."
            }
            lesson.kind == LessonKind.SOUNDS -> when (lang) {
                TargetLanguage.ENGLISH -> "قاعدة سريعة: لما حرفين ييجوا مع بعض ممكن يطلعوا صوت واحد مختلف عن كل حرف لوحده، زي sh = «ش» و ch = «تش»."
                TargetLanguage.ITALIAN -> "قاعدة سريعة: C و G صوتهم بيتغير حسب الحرف اللي بعدهم، وحرف h بيخلّيهم يرجعوا صوتهم القوي."
                TargetLanguage.GERMAN -> "قاعدة سريعة: الأوملاوت ä ö ü و ch و sch أصوات أساسية لازم تتعود عليها من الأول."
                TargetLanguage.SPANISH -> "قاعدة سريعة: Ñ صوت مستقل، و RR مرتجّة، و J و G قبل e,i صوتهم «خ»."
            }
            id.endsWith("greetings") -> when (lang) {
                TargetLanguage.ENGLISH -> "قاعدة سريعة: استخدم good morning قبل الضهر، good evening بعد الضهر، و good night قبل النوم."
                TargetLanguage.ITALIAN -> "قاعدة سريعة: buongiorno للصباح، buonasera للمساء، و ciao للترحيب أو الوداع في الكلام العادي."
                TargetLanguage.GERMAN -> "قاعدة سريعة: guten Morgen للصباح، guten Abend للمساء، و tschüss للوداع. الأسماء في الألماني بحرف كبير."
                TargetLanguage.SPANISH -> "قاعدة سريعة: buenos días للصباح، buenas noches للمساء، وللتعريف بالأسماء استخدم un / una."
            }
            id.endsWith("numbers") -> "قاعدة سريعة: الأرقام ثابتة مالهاش تصريف، اتعلمها بالترتيب من واحد لعشرة وهتستخدمها في الوقت والفلوس دايمًا."
            id.endsWith("family") -> when (lang) {
                TargetLanguage.ENGLISH -> "قاعدة سريعة: my تعني «ـي» (ملكي)، و his تعني «ـه»، زي my mother / his son."
                TargetLanguage.ITALIAN -> "قاعدة سريعة: mio / mia بمعنى «ـي»: mio padre (أبي) و mia madre (أمي)."
                TargetLanguage.GERMAN -> "قاعدة سريعة: mein للمذكر و meine للمؤنث والجمع، زي mein Vater / meine Mutter."
                TargetLanguage.SPANISH -> "قاعدة سريعة: mi = «ـي» مع المذكر والمؤنث، زي mi padre / mi madre."
            }
            id.endsWith("food") -> when (lang) {
                TargetLanguage.ENGLISH -> "قاعدة سريعة: لما تطلب حاجة استخدم please، ولما تشكر قل thank you أو thanks."
                TargetLanguage.ITALIAN -> "قاعدة سريعة: الطلب المهذب بيستخدم per favore، والـ (il / la) بتيجي قبل أسماء الأكل."
                TargetLanguage.GERMAN -> "قاعدة سريعة: عند الطلب استخدم bitte، وللشكر danke. الأسماء (الماء، الخبز...) بحرف كبير."
                TargetLanguage.SPANISH -> "قاعدة سريعة: عند الطلب استخدم por favor، وللشكر gracias. الأسماء بتاخد el / la (المعرّف) أو un / una."
            }
            id.endsWith("colors") -> when (lang) {
                TargetLanguage.ENGLISH -> "قاعدة سريعة: اللون بتيجي قبل الاسم: a red apple = تفاحة حمراء."
                TargetLanguage.ITALIAN -> "قاعدة سريعة: اللون في الإيطالي بتيجي بعد الاسم وبتطابق الموصوف: una mela rossa = تفاحة حمراء."
                TargetLanguage.GERMAN -> "قاعدة سريعة: الصفة بين الـ (الـ) والاسم وبتاخد نهاية حسب الجنس، زي der rote Apfel."
                TargetLanguage.SPANISH -> "قاعدة سريعة: اللون في الإسباني بتيجي بعد الاسم وبتطابق: una manzana roja = تفاحة حمراء."
            }
            else -> when (lang) {
                TargetLanguage.ENGLISH -> "قاعدة سريعة: الفعل في الحاضر بيتغير حسب الفاعل، زي I eat / she eats. استخدم I / you / we / they مع الفعل زي ما هو."
                TargetLanguage.ITALIAN -> "قاعدة سريعة: الفعل في الإيطالي بيتصرف حسب الفاعل: io mangio، tu mangi، lui/lei mangia، noi mangiamo."
                TargetLanguage.GERMAN -> "قاعدة سريعة: الفعل في الألماني بيتصرف حسب الفاعل وبيكون في المكان التاني في الجملة: Ich esse، du isst، wir essen."
                TargetLanguage.SPANISH -> "قاعدة سريعة: الفعل في الإسباني بيتصرف حسب الفاعل: yo como، tú comes، él/ella come، nosotros comemos."
            }
        }
    }
}
