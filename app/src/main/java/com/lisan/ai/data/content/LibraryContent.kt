package com.lisan.ai.data.content

import com.lisan.ai.data.model.TargetLanguage

data class Book(
    val id: String,
    val language: TargetLanguage,
    val titleNative: String,
    val titleAr: String,
    val authorNoteAr: String,
    val paragraphs: List<String>,
    val emoji: String,
    val librivoxSearchUrl: String
)

data class CallCharacter(
    val id: String,
    val language: TargetLanguage,
    val name: String,
    val emoji: String,
    val styleAr: String,
    val greetingNative: String,
    val greetingAr: String,
    val persona: String,
    val color: Long,
    val isTeacher: Boolean = false
)

data class FilmItem(
    val id: String,
    val titleAr: String,
    val descAr: String,
    val url: String,
    val licenseNote: String,
    val emoji: String
)

object LibraryContent {

    private val enBooks = listOf(
        Book(
            id = "en_b_sun_wind",
            language = TargetLanguage.ENGLISH,
            titleNative = "The Sun and the Wind",
            titleAr = "الشمس والريح",
            authorNoteAr = "حكاية من تراث إيسوب (مجال عام) بصياغة إنجليزية مبسطة",
            paragraphs = listOf(
                "The sun and the wind are friends. One day they see a man with a big coat.",
                "The wind says: I am strong. I can take his coat. The wind blows and blows, but the man holds his coat. The wind is tired.",
                "Now the sun smiles. The sun shines on the man. It is warm. The man takes off his coat and sits under a tree.",
                "The sun is happy. The wind says: You are strong and kind. We are good friends."
            ),
            emoji = "☀️",
            librivoxSearchUrl = "https://librivox.org/search?q=Aesop%27s+Fables"
        ),
        Book(
            id = "en_b_my_day",
            language = TargetLanguage.ENGLISH,
            titleNative = "My Day",
            titleAr = "يومي",
            authorNoteAr = "نص قصير أصلي بالمجال العام كتب خصيصًا لـ لغتي",
            paragraphs = listOf(
                "I wake up at seven. I wash my face and eat bread with cheese. I drink milk.",
                "Then I go to school by bus. I read and write. I like my teacher.",
                "At night I eat rice and chicken with my family. My mother and father are happy. I sleep at ten."
            ),
            emoji = "🌅",
            librivoxSearchUrl = "https://librivox.org/search?q=children%27s+short+stories"
        )
    )

    private val itBooks = listOf(
        Book(
            id = "it_b_sole_vento",
            language = TargetLanguage.ITALIAN,
            titleNative = "Il sole e il vento",
            titleAr = "الشمس والريح",
            authorNoteAr = "حكاية من تراث إيسوب (مجال عام) بصياغة إيطالية مبسطة",
            paragraphs = listOf(
                "Il sole e il vento sono amici. Un giorno vedono un uomo con un cappotto grande.",
                "Il vento dice: Sono forte. Posso prendere il suo cappotto. Il vento soffia molto, ma l'uomo tiene il cappotto. Il vento è stanco.",
                "Ora il sole sorride. Il sole scalda l'uomo. Fa caldo. L'uomo toglie il cappotto e si siede sotto un albero.",
                "Il sole è felice. Il vento dice: Sei forte e gentile."
            ),
            emoji = "☀️",
            librivoxSearchUrl = "https://librivox.org/search?q=Pinocchio"
        ),
        Book(
            id = "it_b_mia_giornata",
            language = TargetLanguage.ITALIAN,
            titleNative = "La mia giornata",
            titleAr = "يومي",
            authorNoteAr = "نص قصير أصلي بالمجال العام كتب خصيصًا لـ لغتي",
            paragraphs = listOf(
                "Mi sveglio alle sette. Mi lavo la faccia e mangio pane con formaggio. Bevo latte.",
                "Poi vado a scuola con l'autobus. Leggo e scrivo. Mi piace la maestra.",
                "Di notte mangio riso e pollo con la mia famiglia. Mia madre e mio padre sono felici. Dormo alle dieci."
            ),
            emoji = "🌅",
            librivoxSearchUrl = "https://librivox.org/search?q=fiabe+italiane"
        )
    )

    private val deBooks = listOf(
        Book(
            id = "de_b_sonne_wind",
            language = TargetLanguage.GERMAN,
            titleNative = "Die Sonne und der Wind",
            titleAr = "الشمس والريح",
            authorNoteAr = "حكاية من تراث إيسوب (مجال عام) بصياغة ألمانية مبسطة",
            paragraphs = listOf(
                "Die Sonne und der Wind sind Freunde. Eines Tages sehen sie einen Mann mit einem großen Mantel.",
                "Der Wind sagt: Ich bin stark. Ich kann seinen Mantel nehmen. Der Wind weht und weht, aber der Mann hält seinen Mantel. Der Wind ist müde.",
                "Jetzt lächelt die Sonne. Die Sonne scheint auf den Mann. Es ist warm. Der Mann zieht den Mantel aus und sitzt unter einem Baum.",
                "Die Sonne ist glücklich. Der Wind sagt: Du bist stark und freundlich."
            ),
            emoji = "☀️",
            librivoxSearchUrl = "https://librivox.org/search?q=Grimms+M%C3%A4rchen"
        ),
        Book(
            id = "de_b_mein_tag",
            language = TargetLanguage.GERMAN,
            titleNative = "Mein Tag",
            titleAr = "يومي",
            authorNoteAr = "نص قصير أصلي بالمجال العام كتب خصيصًا لـ لغتي",
            paragraphs = listOf(
                "Ich wache um sieben Uhr auf. Ich wasche mein Gesicht und esse Brot mit Käse. Ich trinke Milch.",
                "Dann gehe ich mit dem Bus zur Schule. Ich lese und schreibe. Ich mag meine Lehrerin.",
                "In der Nacht esse ich Reis und Hähnchen mit meiner Familie. Meine Mutter und mein Vater sind glücklich. Ich schlafe um zehn Uhr."
            ),
            emoji = "🌅",
            librivoxSearchUrl = "https://librivox.org/search?q=deutsche+Kinderlieder"
        )
    )

    private val esBooks = listOf(
        Book(
            id = "es_b_sol_viento",
            language = TargetLanguage.SPANISH,
            titleNative = "El sol y el viento",
            titleAr = "الشمس والريح",
            authorNoteAr = "حكاية من تراث إيسوب (مجال عام) بصياغة إسبانية مبسطة",
            paragraphs = listOf(
                "El sol y el viento son amigos. Un día ven a un hombre con un abrigo grande.",
                "El viento dice: Soy fuerte. Puedo quitar su abrigo. El viento sopla y sopla, pero el hombre tiene su abrigo. El viento está cansado.",
                "Ahora el sol sonríe. El sol brilla sobre el hombre. Hace calor. El hombre se quita el abrigo y se sienta bajo un árbol.",
                "El sol está feliz. El viento dice: Eres fuerte y amable."
            ),
            emoji = "☀️",
            librivoxSearchUrl = "https://librivox.org/search?q=cuentos+infantiles"
        ),
        Book(
            id = "es_b_mi_dia",
            language = TargetLanguage.SPANISH,
            titleNative = "Mi día",
            titleAr = "يومي",
            authorNoteAr = "نص قصير أصلي بالمجال العام كتب خصيصًا لـ لغتي",
            paragraphs = listOf(
                "Me despierto a las siete. Me lavo la cara y como pan con queso. Bebo leche.",
                "Luego voy a la escuela en autobús. Leo y escribo. Me gusta mi maestra.",
                "Por la noche como arroz y pollo con mi familia. Mi madre y mi padre están felices. Duermo a las diez."
            ),
            emoji = "🌅",
            librivoxSearchUrl = "https://librivox.org/search?q=cuentos+en+espa%C3%B1ol"
        )
    )

    private val enDict: Map<String, String> = mapOf(
        "the" to "الـ (أداة تعريف)",
        "sun" to "الشمس",
        "and" to "و",
        "wind" to "الريح",
        "are" to "يكونون (هم)",
        "friends" to "أصدقاء",
        "friend" to "صديق",
        "one" to "واحد",
        "day" to "يوم",
        "they" to "هم",
        "see" to "يرى / يرون",
        "a" to "أداة نكرة (واحد)",
        "man" to "رجل",
        "with" to "مع",
        "big" to "كبير",
        "coat" to "معطف",
        "says" to "يقول",
        "i" to "أنا",
        "am" to "أكون",
        "strong" to "قوي",
        "can" to "يستطيع",
        "take" to "يأخذ",
        "takes" to "يأخذ",
        "his" to "ـه (ملكه)",
        "blows" to "يهب / ينفخ",
        "but" to "لكن",
        "holds" to "يمسك",
        "is" to "يكون (هو/هي)",
        "tired" to "متعب",
        "now" to "الآن",
        "smiles" to "يبتسم",
        "shines" to "يسطع / يشرق",
        "on" to "على",
        "it" to "هو/هي (لغير العاقل)",
        "warm" to "دافئ",
        "off" to "يخلع / بعيدًا عن",
        "sits" to "يجلس",
        "under" to "تحت",
        "tree" to "شجرة",
        "happy" to "سعيد",
        "you" to "أنت",
        "kind" to "طيب / لطيف",
        "we" to "نحن",
        "good" to "جيد",
        "wake" to "يستيقظ / يصحو",
        "up" to "أعلى / فوق",
        "at" to "في (وقت / مكان)",
        "seven" to "سبعة",
        "wash" to "يغسل",
        "my" to "ـي (ملكي)",
        "face" to "وجه",
        "eat" to "يأكل",
        "bread" to "خبز",
        "cheese" to "جبنة",
        "drink" to "يشرب",
        "milk" to "لبن",
        "then" to "ثم",
        "go" to "يذهب",
        "to" to "إلى",
        "school" to "مدرسة",
        "by" to "بواسطة / بـ",
        "bus" to "أتوبيس / باص",
        "read" to "يقرأ",
        "write" to "يكتب",
        "like" to "يحب",
        "teacher" to "مدرّس",
        "night" to "ليل",
        "rice" to "أرز",
        "chicken" to "فراخ / دجاج",
        "family" to "عائلة",
        "mother" to "أم",
        "father" to "أب",
        "sleep" to "ينام",
        "ten" to "عشرة",
        "water" to "ماء",
        "book" to "كتاب",
        "house" to "منزل",
        "hello" to "مرحبًا",
        "thank" to "يشكر",
        "love" to "حب / يحب"
    )

    private val itDict: Map<String, String> = mapOf(
        "il" to "الـ (للمذكر)",
        "la" to "الـ (للمؤنث)",
        "l'uomo" to "الرجل",
        "uomo" to "رجل",
        "sole" to "الشمس",
        "e" to "و",
        "vento" to "الريح",
        "sono" to "أكون / يكونون",
        "amici" to "أصدقاء",
        "un" to "أداة نكرة (واحد)",
        "giorno" to "يوم",
        "vedono" to "يرون",
        "con" to "مع",
        "cappotto" to "معطف",
        "grande" to "كبير",
        "dice" to "يقول",
        "forte" to "قوي",
        "posso" to "أستطيع",
        "prendere" to "يأخذ",
        "suo" to "ـه (ملكه)",
        "soffia" to "يهب / ينفخ",
        "molto" to "كثيرًا / جدًا",
        "ma" to "لكن",
        "tiene" to "يمسك",
        "è" to "يكون (هو/هي)",
        "stanco" to "متعب",
        "ora" to "الآن",
        "sorride" to "يبتسم",
        "scalda" to "يدفئ",
        "fa" to "يفعل",
        "caldo" to "حار / دافئ",
        "toglie" to "يخلع",
        "si" to "نفسه (ضمير)",
        "siede" to "يجلس",
        "sotto" to "تحت",
        "albero" to "شجرة",
        "felice" to "سعيد",
        "felici" to "سعداء",
        "sei" to "تكون (أنت)",
        "gentile" to "لطيف / طيب",
        "mi" to "ـي / نفسي",
        "sveglio" to "أستيقظ",
        "alle" to "في (للوقت)",
        "sette" to "سبعة",
        "lavo" to "أغسل",
        "faccia" to "وجه",
        "mangio" to "آكل",
        "pane" to "خبز",
        "formaggio" to "جبنة",
        "bevo" to "أشرب",
        "latte" to "لبن",
        "poi" to "ثم",
        "vado" to "أذهب",
        "a" to "إلى / في",
        "scuola" to "مدرسة",
        "l'autobus" to "الأتوبيس",
        "autobus" to "أتوبيس",
        "leggo" to "أقرأ",
        "scrivo" to "أكتب",
        "piace" to "يعجب / يحب",
        "maestra" to "مدرسة (المعلمة)",
        "di" to "من / في",
        "notte" to "ليل",
        "riso" to "أرز",
        "pollo" to "فراخ / دجاج",
        "mia" to "ـي (ملكي)",
        "mio" to "ـي (ملكي للمذكر)",
        "famiglia" to "عائلة",
        "madre" to "أم",
        "padre" to "أب",
        "dormo" to "أنام",
        "dieci" to "عشرة",
        "acqua" to "ماء",
        "libro" to "كتاب",
        "casa" to "منزل",
        "amico" to "صديق",
        "ciao" to "مرحبًا",
        "sì" to "نعم",
        "no" to "لا",
        "grazie" to "شكرًا",
        "buongiorno" to "صباح الخير",
        "bene" to "جيدًا"
    )

    private val deDict: Map<String, String> = mapOf(
        "die" to "الـ (للمؤنث/الجمع)",
        "der" to "الـ (للمذكر)",
        "den" to "الـ (نصب)",
        "dem" to "الـ (جر)",
        "sonne" to "الشمس",
        "und" to "و",
        "wind" to "الريح",
        "sind" to "يكونون (هم)",
        "freunde" to "أصدقاء",
        "freund" to "صديق",
        "eines" to "واحد (في «يومًا ما»)",
        "tages" to "يوم (مضاف إليه)",
        "sehen" to "يرون",
        "sie" to "هم / هي",
        "einen" to "واحدًا (أداة نكرة)",
        "mann" to "رجل",
        "mit" to "مع",
        "einem" to "واحد (أداة نكرة)",
        "großen" to "كبير",
        "groß" to "كبير",
        "mantel" to "معطف",
        "sagt" to "يقول",
        "ich" to "أنا",
        "bin" to "أكون",
        "stark" to "قوي",
        "kann" to "يستطيع",
        "seinen" to "ـه (ملكه)",
        "nehmen" to "يأخذ",
        "weht" to "يهب / ينفخ",
        "aber" to "لكن",
        "hält" to "يمسك",
        "ist" to "يكون (هو/هي)",
        "müde" to "متعب",
        "jetzt" to "الآن",
        "lächelt" to "يبتسم",
        "scheint" to "يسطع / يشرق",
        "auf" to "على / فوق",
        "es" to "هو/هي (لغير العاقل)",
        "warm" to "دافئ",
        "zieht" to "يسحب / يخلع",
        "aus" to "يخلع / من",
        "sitzt" to "يجلس",
        "unter" to "تحت",
        "baum" to "شجرة",
        "glücklich" to "سعيد",
        "du" to "أنت",
        "bist" to "تكون (أنت)",
        "freundlich" to "ودود / لطيف",
        "wache" to "أستيقظ",
        "um" to "في (للوقت) / حول",
        "sieben" to "سبعة",
        "uhr" to "ساعة",
        "wasche" to "أغسل",
        "mein" to "ـي (ملكي)",
        "meine" to "ـي (ملكي)",
        "meiner" to "ـي (ملكي)",
        "gesicht" to "وجه",
        "esse" to "آكل",
        "brot" to "خبز",
        "käse" to "جبنة",
        "trinke" to "أشرب",
        "milch" to "لبن",
        "dann" to "ثم",
        "gehe" to "أذهب",
        "bus" to "أتوبيس",
        "zur" to "إلى الـ",
        "schule" to "مدرسة",
        "lese" to "أقرأ",
        "schreibe" to "أكتب",
        "mag" to "أحب / يعجبني",
        "lehrerin" to "مدرسة (المعلمة)",
        "in" to "في",
        "nacht" to "ليل",
        "reis" to "أرز",
        "hähnchen" to "فراخ / دجاج",
        "familie" to "عائلة",
        "mutter" to "أم",
        "vater" to "أب",
        "schlafe" to "أنام",
        "zehn" to "عشرة",
        "wasser" to "ماء",
        "buch" to "كتاب",
        "haus" to "منزل",
        "gut" to "جيد",
        "danke" to "شكرًا",
        "hallo" to "مرحبًا",
        "ja" to "نعم",
        "nein" to "لا"
    )

    private val esDict: Map<String, String> = mapOf(
        "el" to "الـ (للمذكر)",
        "la" to "الـ (للمؤنث)",
        "las" to "الـ (للجمع المؤنث)",
        "y" to "و",
        "sol" to "الشمس",
        "viento" to "الريح",
        "son" to "يكونون (هم)",
        "amigos" to "أصدقاء",
        "amigo" to "صديق",
        "un" to "أداة نكرة (واحد)",
        "día" to "يوم",
        "ven" to "يرون",
        "a" to "إلى / في",
        "hombre" to "رجل",
        "con" to "مع",
        "abrigo" to "معطف",
        "grande" to "كبير",
        "dice" to "يقول",
        "soy" to "أكون (أنا)",
        "fuerte" to "قوي",
        "puedo" to "أستطيع",
        "quitar" to "يخلع / يزيل",
        "su" to "ـه (ملكه)",
        "sopla" to "يهب / ينفخ",
        "pero" to "لكن",
        "tiene" to "يمسك / عنده",
        "está" to "يكون (هو/هي)",
        "cansado" to "متعب",
        "ahora" to "الآن",
        "sonríe" to "يبتسم",
        "brilla" to "يسطع / يشرق",
        "sobre" to "على / فوق",
        "hace" to "يفعل (Hace calor = الجو حار)",
        "calor" to "حرارة / دفء",
        "se" to "نفسه (ضمير)",
        "quita" to "يخلع",
        "sienta" to "يجلس",
        "bajo" to "تحت",
        "árbol" to "شجرة",
        "feliz" to "سعيد",
        "eres" to "تكون (أنت)",
        "amable" to "لطيف / طيب",
        "me" to "ـي / نفسي",
        "despierto" to "أستيقظ",
        "siete" to "سبعة",
        "lavo" to "أغسل",
        "cara" to "وجه",
        "como" to "آكل (أنا)",
        "pan" to "خبز",
        "queso" to "جبنة",
        "bebo" to "أشرب",
        "leche" to "لبن",
        "luego" to "ثم",
        "voy" to "أذهب",
        "escuela" to "مدرسة",
        "autobús" to "أتوبيس",
        "leo" to "أقرأ",
        "escribo" to "أكتب",
        "gusta" to "يعجب / يحب",
        "mi" to "ـي (ملكي)",
        "maestra" to "مدرسة (المعلمة)",
        "por" to "في / من أجل",
        "noche" to "ليل",
        "arroz" to "أرز",
        "pollo" to "فراخ / دجاج",
        "familia" to "عائلة",
        "madre" to "أم",
        "padre" to "أب",
        "están" to "يكونون (هم)",
        "felices" to "سعداء",
        "duermo" to "أنام",
        "diez" to "عشرة",
        "agua" to "ماء",
        "libro" to "كتاب",
        "casa" to "منزل",
        "hola" to "مرحبًا",
        "sí" to "نعم",
        "no" to "لا",
        "gracias" to "شكرًا"
    )

    fun books(lang: TargetLanguage): List<Book> = when (lang) {
        TargetLanguage.ENGLISH -> enBooks
        TargetLanguage.ITALIAN -> itBooks
        TargetLanguage.GERMAN -> deBooks
        TargetLanguage.SPANISH -> esBooks
    }

    fun book(id: String): Book? =
        (enBooks + itBooks + deBooks + esBooks).firstOrNull { it.id == id }

    fun dictionary(lang: TargetLanguage): Map<String, String> = when (lang) {
        TargetLanguage.ENGLISH -> enDict
        TargetLanguage.ITALIAN -> itDict
        TargetLanguage.GERMAN -> deDict
        TargetLanguage.SPANISH -> esDict
    }

    fun normalizeWord(raw: String): String {
        val trimmed = raw.trim().trim { it in ".,!?;:\"“”„«»()[]{}—–-…" }
        return trimmed.lowercase().replace('’', '\'')
    }

    fun lookupMeaning(lang: TargetLanguage, rawWord: String): String? {
        val dict = dictionary(lang)
        val w = normalizeWord(rawWord)
        if (w.isEmpty()) return null
        dict[w]?.let { return it }
        if (w.contains("'")) {
            val after = w.substringAfter("'")
            dict[after]?.let { return it }
        }
        if (w.endsWith("s") && w.length > 2) {
            dict[w.dropLast(1)]?.let { return it }
        }
        return null
    }

    private val enCharacters = listOf(
        CallCharacter(
            id = "en_mia", language = TargetLanguage.ENGLISH, name = "Mia", emoji = "👩‍🎤",
            styleAr = "صديقة أمريكية مرحة",
            greetingNative = "Hey! I'm Mia. What's your name?",
            greetingAr = "أهلًا! أنا ميا. إيه اسمك؟",
            persona = "Mia, a bubbly, cheerful American friend in her twenties from California. Casual, warm American English with light slang, laughs a lot.",
            color = 0xFFF48FB1L
        ),
        CallCharacter(
            id = "en_carter", language = TargetLanguage.ENGLISH, name = "Mr. Carter", emoji = "👨‍🏫",
            styleAr = "مدرس صبور",
            greetingNative = "Hello! I'm Mr. Carter. How are you today?",
            greetingAr = "مرحبًا! أنا السيد كارتر. عامل إيه النهارده؟",
            persona = "Mr. Carter, a calm patient American English teacher. You speak slowly and clearly with simple words.",
            color = 0xFF90CAF9L
        ),
        CallCharacter(
            id = "en_buddy", language = TargetLanguage.ENGLISH, name = "Buddy", emoji = "🐶",
            styleAr = "كلب كرتوني مضحك",
            greetingNative = "Woof! Hi! I'm Buddy. Do you like dogs?",
            greetingAr = "هوهو! أهلًا! أنا بادي. تحب الكلاب؟",
            persona = "Buddy, a silly happy cartoon dog. You bark sometimes (Woof!) and use very simple playful English.",
            color = 0xFFFFCC80L
        ),
        CallCharacter(
            id = "en_luna", language = TargetLanguage.ENGLISH, name = "Luna", emoji = "🧙‍♀️",
            styleAr = "حكّاءة خيالية",
            greetingNative = "Welcome, traveler! I am Luna. Are you ready for an adventure?",
            greetingAr = "أهلًا يا مسافر! أنا لونا. جاهز لمغامرة؟",
            persona = "Luna, a gentle magical storyteller with a soft fantasy flavor, using simple English.",
            color = 0xFFCE93D8L
        )
    )

    private val itCharacters = listOf(
        CallCharacter(
            id = "it_giulia", language = TargetLanguage.ITALIAN, name = "Giulia", emoji = "👩‍🍳",
            styleAr = "بنت إيطالية نشيطة",
            greetingNative = "Ciao! Io sono Giulia. Come ti chiami?",
            greetingAr = "أهلًا! أنا جوليا. اسمك إيه؟",
            persona = "Giulia, a cheerful Italian girl from Rome who loves cooking and chatting simply.",
            color = 0xFFEF9A9AL
        ),
        CallCharacter(
            id = "it_marco", language = TargetLanguage.ITALIAN, name = "Marco", emoji = "👨‍🎨",
            styleAr = "فنان هادئ",
            greetingNative = "Ciao, amico mio. Sono Marco. Ti piace l'arte?",
            greetingAr = "أهلًا يا صديقي. أنا ماركو. تحب الفن؟",
            persona = "Marco, a calm friendly Italian artist who speaks slowly and simply.",
            color = 0xFF80CBC4L
        ),
        CallCharacter(
            id = "it_nonna", language = TargetLanguage.ITALIAN, name = "Nonna Rosa", emoji = "👵",
            styleAr = "جدة إيطالية حنونة",
            greetingNative = "Ciao tesoro! Sono la nonna Rosa. Hai mangiato?",
            greetingAr = "أهلًا يا حبيبي! أنا الجدة روزا. أكلت؟",
            persona = "Nonna Rosa, a warm loving Italian grandmother who asks about food and family.",
            color = 0xFFFFAB91L
        ),
        CallCharacter(
            id = "it_leo", language = TargetLanguage.ITALIAN, name = "Leo", emoji = "🦁",
            styleAr = "أسد كرتوني مرح",
            greetingNative = "Raaaar! Ciao! Sono Leo. Giochiamo?",
            greetingAr = "أررر! أهلًا! أنا ليو. نلعب؟",
            persona = "Leo, a funny playful cartoon lion who uses very simple Italian and roars sometimes.",
            color = 0xFFFFD54FL
        )
    )

    private val deCharacters = listOf(
        CallCharacter(
            id = "de_lukas", language = TargetLanguage.GERMAN, name = "Lukas", emoji = "👦",
            styleAr = "ولد ألماني نشيط",
            greetingNative = "Hallo! Ich bin Lukas. Wie heißt du?",
            greetingAr = "أهلًا! أنا لوكاس. اسمك إيه؟",
            persona = "Lukas, a friendly sporty German boy who talks casually and simply.",
            color = 0xFFA5D6A7L
        ),
        CallCharacter(
            id = "de_anna", language = TargetLanguage.GERMAN, name = "Anna", emoji = "👩‍🔬",
            styleAr = "عالمة شابة منظمة",
            greetingNative = "Hallo! Ich bin Anna. Was lernst du gern?",
            greetingAr = "أهلًا! أنا آنا. بتحب تتعلم إيه؟",
            persona = "Anna, a smart friendly German scientist who explains things clearly in simple German.",
            color = 0xFF90CAF9L
        ),
        CallCharacter(
            id = "de_weber", language = TargetLanguage.GERMAN, name = "Herr Weber", emoji = "👨‍🏫",
            styleAr = "مدرس ألماني صبور",
            greetingNative = "Guten Tag! Ich bin Herr Weber. Wie geht es Ihnen?",
            greetingAr = "يوم سعيد! أنا السيد فيبر. كيف حالك؟",
            persona = "Herr Weber, a patient German teacher who speaks slowly and clearly with simple words.",
            color = 0xFFB0BEC5L
        ),
        CallCharacter(
            id = "de_mimi", language = TargetLanguage.GERMAN, name = "Mimi", emoji = "🐱",
            styleAr = "قطة كرتونية دلوعة",
            greetingNative = "Miau! Ich bin Mimi. Magst du Katzen?",
            greetingAr = "مياو! أنا ميمي. تحب القطط؟",
            persona = "Mimi, a cute funny cartoon cat who uses very simple German and says Miau sometimes.",
            color = 0xFFF48FB1L
        )
    )

    private val esCharacters = listOf(
        CallCharacter(
            id = "es_sofia", language = TargetLanguage.SPANISH, name = "Sofía", emoji = "👩‍💃",
            styleAr = "بنت إسبانية مرحة",
            greetingNative = "¡Hola! Soy Sofía. ¿Cómo te llamas?",
            greetingAr = "أهلًا! أنا صوفيا. اسمك إيه؟",
            persona = "Sofía, a cheerful Spanish girl from Madrid who loves music and chatting simply.",
            color = 0xFFFF8A80L
        ),
        CallCharacter(
            id = "es_mateo", language = TargetLanguage.SPANISH, name = "Mateo", emoji = "👨‍🍳",
            styleAr = "طباخ إسباني ودود",
            greetingNative = "¡Hola, amigo! Soy Mateo. ¿Te gusta la comida?",
            greetingAr = "أهلًا يا صديقي! أنا ماتيو. تحب الأكل؟",
            persona = "Mateo, a friendly Spanish cook who talks about food and daily life in simple Spanish.",
            color = 0xFFFFCC80L
        ),
        CallCharacter(
            id = "es_pedro", language = TargetLanguage.SPANISH, name = "Don Pedro", emoji = "👴",
            styleAr = "جد إسباني حكّاء",
            greetingNative = "Buenas, joven. Soy Don Pedro. ¿Cómo estás?",
            greetingAr = "أهلًا يا شاب. أنا دون بيدرو. كيف حالك؟",
            persona = "Don Pedro, a kind Spanish grandfather who tells short stories in simple Spanish.",
            color = 0xFFB0BEC5L
        ),
        CallCharacter(
            id = "es_chispa", language = TargetLanguage.SPANISH, name = "Chispa", emoji = "🐥",
            styleAr = "كتكوت كرتوني",
            greetingNative = "¡Pío, pío! Soy Chispa. ¿Quieres jugar?",
            greetingAr = "پيو پيو! أنا تشيسپا. تحب نلعب؟",
            persona = "Chispa, a cute funny cartoon chick who uses very simple Spanish and says Pío sometimes.",
            color = 0xFFFFF59DL
        )
    )

    fun characters(lang: TargetLanguage): List<CallCharacter> = when (lang) {
        TargetLanguage.ENGLISH -> enCharacters
        TargetLanguage.ITALIAN -> itCharacters
        TargetLanguage.GERMAN -> deCharacters
        TargetLanguage.SPANISH -> esCharacters
    }

    val films: List<FilmItem> = listOf(
        FilmItem(
            id = "film_bbb",
            titleAr = "Big Buck Bunny (كرتون)",
            descAr = "أرنب كرتوني ضخم وطيب بيخطط لمقلب مضحك على القوارض اللي بتضايقه. فيلم كرتون مفتوح من Blender.",
            url = "https://archive.org/download/BigBuckBunny_328/BigBuckBunny_512kb.mp4",
            licenseNote = "© copyright 2008, Blender Foundation / bigbuckbunny.org — CC BY 3.0",
            emoji = "🐰"
        ),
        FilmItem(
            id = "film_sintel",
            titleAr = "Sintel (كرتون/فانتازيا)",
            descAr = "فتاة وبتدور على تنينها الصغير في مغامرة خيالية مؤثرة. فيلم مفتوح من Blender.",
            url = "https://archive.org/download/Sintel/sintel-2048-stereo_512kb.mp4",
            licenseNote = "© copyright Blender Foundation | durian.blender.org — CC BY 3.0",
            emoji = "🐉"
        ),
        FilmItem(
            id = "film_ed",
            titleAr = "Elephants Dream (كرتون/خيال علمي)",
            descAr = "أول فيلم مفتوح من Blender: عالمين غريبين جوه عالم آلي.",
            url = "https://archive.org/download/ElephantsDream/ed_hd_512kb.mp4",
            licenseNote = "© copyright 2006, Blender Foundation / Netherlands Media Art Institute — CC BY 2.5",
            emoji = "🐘"
        ),
        FilmItem(
            id = "film_sintel_trailer",
            titleAr = "Sintel — الإعلان القصير (52 ثانية)",
            descAr = "تريلر قصير سريع التحميل مناسب للتجربة.",
            url = "https://media.w3.org/2010/05/sintel/trailer.mp4",
            licenseNote = "© copyright Blender Foundation | durian.blender.org — CC BY 3.0",
            emoji = "🎬"
        ),
        FilmItem(
            id = "film_bbb_clip",
            titleAr = "Big Buck Bunny — مقطع قصير (10 ثواني)",
            descAr = "مقطع صغير جدًا للتجربة السريعة.",
            url = "https://test-videos.co.uk/vids/bigbuckbunny/mp4/h264/360/Big_Buck_Bunny_360_10s_1MB.mp4",
            licenseNote = "© copyright 2008, Blender Foundation — CC BY 3.0",
            emoji = "🎞️"
        )
    )

    const val ARCHIVE_SEARCH_URL = "https://archive.org/search?query=public%20domain%20animation"
}
