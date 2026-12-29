package com.lisan.ai.data.content

import com.lisan.ai.data.model.TargetLanguage

data class PlacementQuestion(
    val prompt: String,
    val options: List<String>,
    val correct: String
)

object Placement {
    fun questions(lang: TargetLanguage): List<PlacementQuestion> = when (lang) {
        TargetLanguage.ENGLISH -> listOf(
            PlacementQuestion("أي كلمة إنجليزية تعني «مرحبًا»؟", listOf("hello", "goodbye", "water", "red"), "hello"),
            PlacementQuestion("إيه معنى «dog»؟", listOf("كلب", "قطة", "شمس", "كتاب"), "كلب"),
            PlacementQuestion("اختر الحرف اللي صوته «ش» مع h:", listOf("sh", "ch", "th", "ph"), "sh"),
            PlacementQuestion("إيه معنى «thank you»؟", listOf("شكرًا", "من فضلك", "آسف", "مع السلامة"), "شكرًا"),
            PlacementQuestion("كم عدد «seven»؟", listOf("7", "6", "9", "5"), "7"),
            PlacementQuestion("إيه معنى «mother»؟", listOf("الأم", "الأب", "الأخت", "الجدة"), "الأم"),
            PlacementQuestion("إيه معنى «apple»؟", listOf("التفاحة", "الخبز", "الماء", "اللبن"), "التفاحة"),
            PlacementQuestion("إيه معنى «green»؟", listOf("الأخضر", "الأزرق", "الأحمر", "الأصفر"), "الأخضر"),
            PlacementQuestion("إيه معنى «cheese»؟", listOf("الجبنة", "الفراخ", "الأرز", "الشاي"), "الجبنة"),
            PlacementQuestion("اختر الكلمة اللي تعني «يذهب»:", listOf("go", "see", "eat", "drink"), "go"),
            PlacementQuestion("إيه معنى «I like my teacher»؟", listOf("بحب مدرّسي", "أنا جعان", "أنا في المدرسة", "المدرّس بيحبني"), "بحب مدرّسي"),
            PlacementQuestion("إيه معنى «grandfather»؟", listOf("الجد", "الجدة", "الأخ", "الابن"), "الجد")
        )
        TargetLanguage.ITALIAN -> listOf(
            PlacementQuestion("أي كلمة إيطالية تعني «مرحبًا»؟", listOf("ciao", "grazie", "acqua", "rosso"), "ciao"),
            PlacementQuestion("إيه معنى «gatto»؟", listOf("قطة", "كلب", "شمس", "بيت"), "قطة"),
            PlacementQuestion("إيه معنى «grazie»؟", listOf("شكرًا", "من فضلك", "آسف", "نعم"), "شكرًا"),
            PlacementQuestion("كم عدد «sette»؟", listOf("7", "6", "8", "5"), "7"),
            PlacementQuestion("إيه معنى «madre»؟", listOf("الأم", "الأب", "الأخت", "الابنة"), "الأم"),
            PlacementQuestion("إيه معنى «acqua»؟", listOf("الماء", "الخبز", "اللبن", "القهوة"), "الماء"),
            PlacementQuestion("اختر الكلمة اللي تعني «أحمر»:", listOf("rosso", "blu", "verde", "nero"), "rosso"),
            PlacementQuestion("إيه معنى «mangiare»؟", listOf("يأكل", "يشرب", "ينام", "يذهب"), "يأكل"),
            PlacementQuestion("إيه معنى «buongiorno»؟", listOf("صباح الخير", "مساء الخير", "إلى اللقاء", "شكرًا"), "صباح الخير"),
            PlacementQuestion("إيه معنى «formaggio»؟", listOf("الجبنة", "التفاحة", "الشاي", "البيضة"), "الجبنة"),
            PlacementQuestion("إيه معنى «Mia sorella ama leggere»؟", listOf("أختي تحب القراءة", "أمي تطبخ", "أخي طويل", "أختي بتنام"), "أختي تحب القراءة"),
            PlacementQuestion("اختر الكلمة اللي تعني «يتحدث»:", listOf("parlare", "dormire", "scrivere", "vedere"), "parlare")
        )
        TargetLanguage.GERMAN -> listOf(
            PlacementQuestion("أي كلمة ألمانية تعني «مرحبًا»؟", listOf("hallo", "danke", "wasser", "rot"), "hallo"),
            PlacementQuestion("إيه معنى «Katze»؟", listOf("قطة", "كلب", "شمس", "منزل"), "قطة"),
            PlacementQuestion("إيه معنى «danke»؟", listOf("شكرًا", "من فضلك", "آسف", "نعم"), "شكرًا"),
            PlacementQuestion("كم عدد «sieben»؟", listOf("7", "6", "8", "9"), "7"),
            PlacementQuestion("إيه معنى «Mutter»؟", listOf("الأم", "الأب", "الأخت", "الجدة"), "الأم"),
            PlacementQuestion("إيه معنى «Wasser»؟", listOf("الماء", "الخبز", "اللبن", "القهوة"), "الماء"),
            PlacementQuestion("اختر الكلمة اللي تعني «أحمر»:", listOf("rot", "blau", "grün", "schwarz"), "rot"),
            PlacementQuestion("إيه معنى «essen»؟", listOf("يأكل", "يشرب", "ينام", "يذهب"), "يأكل"),
            PlacementQuestion("إيه معنى «guten Morgen»؟", listOf("صباح الخير", "مساء الخير", "إلى اللقاء", "شكرًا"), "صباح الخير"),
            PlacementQuestion("إيه معنى «Käse»؟", listOf("الجبنة", "التفاحة", "الشاي", "البيضة"), "الجبنة"),
            PlacementQuestion("إيه معنى «Meine Schwester liest gern»؟", listOf("أختي تحب القراءة", "أمي تطبخ", "أخي طويل", "أختي بتنام"), "أختي تحب القراءة"),
            PlacementQuestion("اختر الكلمة اللي تعني «يتحدث»:", listOf("sprechen", "schlafen", "schreiben", "sehen"), "sprechen")
        )
        TargetLanguage.SPANISH -> listOf(
            PlacementQuestion("أي كلمة إسبانية تعني «مرحبًا»؟", listOf("hola", "gracias", "agua", "rojo"), "hola"),
            PlacementQuestion("إيه معنى «gato»؟", listOf("قطة", "كلب", "شمس", "بيت"), "قطة"),
            PlacementQuestion("إيه معنى «gracias»؟", listOf("شكرًا", "من فضلك", "آسف", "نعم"), "شكرًا"),
            PlacementQuestion("كم عدد «siete»؟", listOf("7", "6", "8", "5"), "7"),
            PlacementQuestion("إيه معنى «madre»؟", listOf("الأم", "الأب", "الأخت", "الابنة"), "الأم"),
            PlacementQuestion("إيه معنى «agua»؟", listOf("الماء", "الخبز", "اللبن", "القهوة"), "الماء"),
            PlacementQuestion("اختر الكلمة اللي تعني «أحمر»:", listOf("rojo", "azul", "verde", "negro"), "rojo"),
            PlacementQuestion("إيه معنى «comer»؟", listOf("يأكل", "يشرب", "ينام", "يذهب"), "يأكل"),
            PlacementQuestion("إيه معنى «buenos días»؟", listOf("صباح الخير", "مساء الخير", "إلى اللقاء", "شكرًا"), "صباح الخير"),
            PlacementQuestion("إيه معنى «queso»؟", listOf("الجبنة", "التفاحة", "الشاي", "البيضة"), "الجبنة"),
            PlacementQuestion("إيه معنى «Mia hermana ama leer»؟", listOf("أختي تحب القراءة", "أمي تطبخ", "أخي طويل", "أختي بتنام"), "أختي تحب القراءة"),
            PlacementQuestion("اختر الكلمة اللي تعني «يتحدث»:", listOf("hablar", "dormir", "escribir", "ver"), "hablar")
        )
    }

    fun recommendedUnit(score: Int): Int = when {
        score <= 3 -> 0
        score <= 6 -> 2
        score <= 9 -> 5
        else -> 7
    }
}
