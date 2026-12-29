package com.lisan.ai.data.content

import com.lisan.ai.data.model.TargetLanguage

data class Scenario(
    val id: String,
    val emoji: String,
    val titleAr: String,
    val level: String,
    val goalAr: String,
    val npcName: String,
    val npcEmoji: String,
    val npcPersona: String,
    val npcColor: Long,
    val openingEn: String,
    val openingIt: String,
    val openingDe: String,
    val openingEs: String
) {
    fun opening(lang: TargetLanguage): String = when (lang) {
        TargetLanguage.ENGLISH -> openingEn
        TargetLanguage.ITALIAN -> openingIt
        TargetLanguage.GERMAN -> openingDe
        TargetLanguage.SPANISH -> openingEs
    }
}

object ScenarioContent {
    val scenarios: List<Scenario> = listOf(
        Scenario(
            id = "cafe", emoji = "☕", titleAr = "في الكافيه", level = "A1",
            goalAr = "اطلب مشروب وحاجة تاكلها، واسأل عن السعر",
            npcName = "Sam", npcEmoji = "🧑‍🍳", npcColor = 0xFFFFCC80L,
            npcPersona = "a friendly barista in a café. Take the customer's order, ask about size and milk, mention the price, and be warm and patient.",
            openingEn = "Hi! Welcome to our café. What can I get you today?",
            openingIt = "Ciao! Benvenuto nel nostro caffè. Cosa ti porto oggi?",
            openingDe = "Hallo! Willkommen in unserem Café. Was darf ich Ihnen bringen?",
            openingEs = "¡Hola! Bienvenido a nuestra cafetería. ¿Qué te pongo hoy?"
        ),
        Scenario(
            id = "restaurant", emoji = "🍽️", titleAr = "في المطعم", level = "A1",
            goalAr = "اطلب وجبة كاملة واسأل عن الحساب",
            npcName = "Marco", npcEmoji = "👨‍🍳", npcColor = 0xFFFFAB91L,
            npcPersona = "a polite waiter in a restaurant. Welcome the guest, offer the menu, take the order for food and drink, and bring the bill when asked.",
            openingEn = "Good evening! Welcome. Do you have a reservation?",
            openingIt = "Buonasera! Benvenuto. Ha una prenotazione?",
            openingDe = "Guten Abend! Willkommen. Haben Sie reserviert?",
            openingEs = "¡Buenas noches! Bienvenido. ¿Tiene reserva?"
        ),
        Scenario(
            id = "airport", emoji = "✈️", titleAr = "في المطار", level = "A2",
            goalAr = "اعمل تشيك إن واسأل عن رقم البوابة ووقت الطيارة",
            npcName = "Emma", npcEmoji = "👩‍✈️", npcColor = 0xFF90CAF9L,
            npcPersona = "a friendly airport check-in agent. Ask for the passport and ticket, help with the bag, give the gate number and boarding time.",
            openingEn = "Hello! May I see your passport and ticket, please?",
            openingIt = "Buongiorno! Posso vedere il passaporto e il biglietto, per favore?",
            openingDe = "Guten Tag! Darf ich bitte Ihren Reisepass und das Ticket sehen?",
            openingEs = "¡Hola! ¿Me enseña su pasaporte y billete, por favor?"
        ),
        Scenario(
            id = "doctor", emoji = "🩺", titleAr = "عند الدكتور", level = "A2",
            goalAr = "اشرح الأعراض بتاعتك واسمع نصيحة الدكتور",
            npcName = "Dr. Green", npcEmoji = "👩‍⚕️", npcColor = 0xFFA5D6A7L,
            npcPersona = "a kind doctor at a clinic. Ask about the symptoms, how long they have lasted, give simple advice, and be reassuring.",
            openingEn = "Hello, I'm Dr. Green. What brings you in today?",
            openingIt = "Buongiorno, sono la dottoressa Green. Cosa la porta qui oggi?",
            openingDe = "Guten Tag, ich bin Dr. Green. Was führt Sie heute zu mir?",
            openingEs = "Hola, soy la doctora Green. ¿Qué le trae hoy por aquí?"
        ),
        Scenario(
            id = "hotel", emoji = "🏨", titleAr = "في الفندق", level = "A2",
            goalAr = "اعمل تشيك إن واسأل عن الفطار والواي فاي",
            npcName = "Daniel", npcEmoji = "🛎️", npcColor = 0xFFB0BEC5L,
            npcPersona = "a helpful hotel receptionist. Check the guest in, ask for the name and passport, explain breakfast time and wifi politely.",
            openingEn = "Welcome to our hotel! Do you have a reservation?",
            openingIt = "Benvenuto nel nostro hotel! Ha una prenotazione?",
            openingDe = "Willkommen in unserem Hotel! Haben Sie reserviert?",
            openingEs = "¡Bienvenido a nuestro hotel! ¿Tiene reserva?"
        ),
        Scenario(
            id = "market", emoji = "🛍️", titleAr = "في السوق", level = "A1",
            goalAr = "اسأل عن سعر حاجة وفاصل شوية واشتريها",
            npcName = "Rosa", npcEmoji = "👩‍🌾", npcColor = 0xFFCE93D8L,
            npcPersona = "a friendly market seller. Offer your fresh products, answer questions about price, and accept a polite negotiation.",
            openingEn = "Good morning! Fresh fruit today. What are you looking for?",
            openingIt = "Buongiorno! Frutta fresca oggi. Cosa cerca?",
            openingDe = "Guten Morgen! Frisches Obst heute. Wonach suchen Sie?",
            openingEs = "¡Buenos días! Fruta fresca hoy. ¿Qué busca?"
        ),
        Scenario(
            id = "interview", emoji = "💼", titleAr = "مقابلة عمل", level = "B1",
            goalAr = "عرّف بنفسك عن شغلك وقوتك واسأل عن الشغل",
            npcName = "Ms. Taylor", npcEmoji = "👩‍💼", npcColor = 0xFF80CBC4L,
            npcPersona = "a polite hiring manager in a job interview. Ask simple interview questions about experience, strengths and why the learner wants the job, and answer their questions about the role.",
            openingEn = "Good morning, thank you for coming. Tell me a little about yourself.",
            openingIt = "Buongiorno, grazie per essere venuto. Mi parli un po' di lei.",
            openingDe = "Guten Morgen, danke, dass Sie gekommen sind. Erzählen Sie mir ein wenig über sich.",
            openingEs = "Buenos días, gracias por venir. Cuénteme un poco sobre usted."
        ),
        Scenario(
            id = "park", emoji = "🌳", titleAr = "تعارف في الحديقة", level = "A1",
            goalAr = "اتعرف على شخص جديد واسأله عن اسمه وهواياته",
            npcName = "Jamie", npcEmoji = "🧑", npcColor = 0xFFFFF59DL,
            npcPersona = "a friendly person meeting a new neighbor in the park. Make small talk about the weather, hobbies and where the learner lives.",
            openingEn = "Hi there! Nice day, isn't it? I'm Jamie.",
            openingIt = "Ciao! Bella giornata, vero? Io sono Jamie.",
            openingDe = "Hallo! Schöner Tag, oder? Ich bin Jamie.",
            openingEs = "¡Hola! Bonito día, ¿verdad? Soy Jamie."
        )
    )

    fun byId(id: String): Scenario? = scenarios.firstOrNull { it.id == id }

    fun npcCharacter(scenario: Scenario, lang: TargetLanguage): CallCharacter = CallCharacter(
        id = "scenario_${scenario.id}_${lang.code}",
        language = lang,
        name = scenario.npcName,
        emoji = scenario.npcEmoji,
        styleAr = scenario.titleAr,
        greetingNative = scenario.opening(lang),
        greetingAr = scenario.goalAr,
        persona = scenario.npcPersona,
        color = scenario.npcColor,
        isTeacher = false
    )
}
