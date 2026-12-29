package com.lisan.ai.data.content

import kotlin.random.Random

object Phrases {
    private val correctList = listOf(
        "برافو عليك! 🌟",
        "إجابة صح! 👏",
        "أنت رهيب! 💪",
        "كمل كده! 🔥",
        "جامد جدًا! ✨",
        "ممتاز! 🎯",
        "عاش! 👌",
        "صح صح! 🎉",
        "يا نجم! ⭐",
        "عبقري! 🧠",
        "كده تمام! ✅",
        "حلو أوي! 😄"
    )
    private val wrongList = listOf(
        "قربت جدًا! حاول تاني 💡",
        "معلش، اسمع تاني وجرّب 🌱",
        "ولا يهمك، المحاولة التانية أحلى ✨",
        "لسه فاضل شوية! جرّب تاني 💪",
        "غلطة صغيرة، عادي! كمّل 🌟",
        "ركز في الصوت وجرّب تاني 👂",
        "مش مشكلة، الأخطاء بتعلّم! حاول تاني 😊"
    )
    private val doneList = listOf(
        "خلصت الدرس! أنت رهيب 🎉",
        "برافو! درس كامل خلص 💪",
        "كمل كده يا بطل! 🌟",
        "تقدم حلو! فخور بيك 🏆",
        "خطوة جديدة خلصت! 🚀",
        "عاش! استمر كده 🔥"
    )
    private val reminderList = listOf(
        "وقت درسك اليومي! 🌟 درس واحد بس النهارده يخلّيك مستمر — افتح «لغتي» وابدأ 💪",
        "فاكر درسك؟ ✨ دقيقة واحدة بس وهتلاقي نفسك بتتقدم — تعالّ 👋",
        "يومك أحلى بدرس صغير 📚 افتح «لغتي» وتعلّم كلمة جديدة!",
        "كمل سلسلتك! 🔥 درس سريع النهارده وربحت يوم كمان — يلا!",
        "جاهز لخطوة جديدة؟ 🚀 «لغتي» مستنياك بدرس قصير وممتع!",
        "متسيبهاش! ⭐ درس بسيط النهارده يفرق كتير — ابدأ دلوقتي 😊"
    )
    private val greetingList = listOf(
        "جاهز تتعلم حاجة جديدة؟ 🚀",
        "يلا بينا! أنا معاك 💪",
        "تعلّم حاجة حلوة النهارده! ✨",
        "خطوة خطوة وهتبقي محترف! 🌟",
        "أنا مستنيك، يلا نبدأ! 👋"
    )

    fun correct(): String = correctList[Random.nextInt(correctList.size)]
    fun wrong(): String = wrongList[Random.nextInt(wrongList.size)]
    fun done(): String = doneList[Random.nextInt(doneList.size)]
    fun reminder(): String = reminderList[Random.nextInt(reminderList.size)]
    fun greeting(): String = greetingList[Random.nextInt(greetingList.size)]
}
