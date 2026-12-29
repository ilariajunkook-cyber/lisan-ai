package com.lisan.ai.data.curriculum

import com.lisan.ai.data.model.Course
import com.lisan.ai.data.model.CourseUnit
import com.lisan.ai.data.model.Lesson
import com.lisan.ai.data.model.LessonKind
import com.lisan.ai.data.model.TargetLanguage

fun spanishCourse(): Course = Course(
    language = TargetLanguage.SPANISH,
    units = listOf(
        CourseUnit(
            id = "es_u_letters",
            titleAr = "الحروف والأبجدية",
            titleEn = "Alphabet",
            emoji = "🔤",
            lessons = listOf(
                Lesson(
                    id = "es_letters",
                    titleAr = "الحروف الإسبانية (27)",
                    titleEn = "The 27 Letters",
                    kind = LessonKind.LETTERS,
                    items = listOf(
                        lItem("es_l_01", "A", "آ", "فتحة مفتوحة زي «آ» في amigo", "Amigo", "صديق", "🧑‍🤝‍🧑"),
                        lItem("es_l_02", "B", "بيه", "باء عادية", "Bebé", "طفل", "👶"),
                        lItem("es_l_03", "C", "ثيه", "قبل a,o,u «ك»؛ قبل e,i «ث» في إسبانيا و«س» في أمريكا", "Casa", "منزل", "🏠"),
                        lItem("es_l_04", "D", "ديه", "دال عادية", "Dedo", "إصبع", "☝️"),
                        lItem("es_l_05", "E", "إيه", "إيه مفتوحة", "Elefante", "فيل", "🐘"),
                        lItem("es_l_06", "F", "إفيه", "فاء عادية", "Flor", "زهرة", "🌸"),
                        lItem("es_l_07", "G", "خيه", "قبل e,i «خ»؛ قبل a,o,u «غ» خفيفة", "Gato", "قطة", "🐱"),
                        lItem("es_l_08", "H", "أتشي", "حرف صامت لا يُنطق", "Hola", "مرحبًا", "👋"),
                        lItem("es_l_09", "I", "إي", "إي قصيرة", "Isla", "جزيرة", "🏝️"),
                        lItem("es_l_10", "J", "خوتا", "صوت «خ»", "Jugo", "عصير", "🧃"),
                        lItem("es_l_11", "K", "كا", "كاف", "Kiwi", "كيوي", "🥝"),
                        lItem("es_l_12", "L", "إليه", "لام عادية", "Luna", "قمر", "🌙"),
                        lItem("es_l_13", "M", "إميه", "ميم عادية", "Mesa", "طاولة", "🪑"),
                        lItem("es_l_14", "N", "إنيه", "نون عادية", "Nube", "سحابة", "☁️"),
                        lItem("es_l_15", "Ñ", "إنييه", "نون مع صوت «نْي»", "Niño", "طفل", "👦"),
                        lItem("es_l_16", "O", "أوه", "واو مفتوحة", "Ojo", "عين", "👁️"),
                        lItem("es_l_17", "P", "پيه", "باء مهموسة", "Pan", "خبز", "🍞"),
                        lItem("es_l_18", "Q", "كو", "دايمًا مع u وتتنطق «ك»", "Queso", "جبنة", "🧀"),
                        lItem("es_l_19", "R", "إرّيه", "راء خفيفة في أول الكلمة ومرتجّة في النص", "Rosa", "وردة", "🌹"),
                        lItem("es_l_20", "S", "إسيه", "سين مهموسة", "Sol", "شمس", "☀️"),
                        lItem("es_l_21", "T", "تيه", "تاء مهموسة", "Tren", "قطار", "🚆"),
                        lItem("es_l_22", "U", "أوو", "واو مضمومة", "Uva", "عنب", "🍇"),
                        lItem("es_l_23", "V", "أوبيه", "تُنطق قريبة من «ب»", "Vino", "نبيذ", "🍷"),
                        lItem("es_l_24", "W", "أوبيه دوبلي", "في كلمات أجنبية", "Wifi", "واي فاي", "📶"),
                        lItem("es_l_25", "X", "إكيس", "تُنطق «كس»", "Xilófono", "زيلوفون", "🎼"),
                        lItem("es_l_26", "Y", "إي جرييغا", "تُنطق «ي»", "Yo", "أنا", "🙋"),
                        lItem("es_l_27", "Z", "ثيتا", "«ث» في إسبانيا و«س» في أمريكا", "Zapato", "حذاء", "👟")
                    )
                )
            )
        ),
        CourseUnit(
            id = "es_u_sounds",
            titleAr = "الأصوات والنطق",
            titleEn = "Sounds",
            emoji = "🔊",
            lessons = listOf(
                Lesson(
                    id = "es_sounds_key",
                    titleAr = "أصوات مهمة في الإسبانية",
                    titleEn = "Key Spanish Sounds",
                    kind = LessonKind.SOUNDS,
                    items = listOf(
                        sItem("es_s1_1", "ñ", "نْي", "صوت «نْي»", "زي «ني» من الأنف", "niño", "طفل", "👦"),
                        sItem("es_s1_2", "ll / y", "ي", "صوت «ي»", "ll و y ليهم نفس الصوت تقريبًا", "llave", "مفتاح", "🔑"),
                        sItem("es_s1_3", "rr / r", "رّ", "الراء المشددة تُنطق مرتجّة", "rr في نص الكلمة", "perro", "كلب", "🐶"),
                        sItem("es_s1_4", "j / ge, gi", "خ", "صوت «خ»", "j و g قبل e,i", "jugo", "عصير", "🧃"),
                        sItem("es_s1_5", "h", "صامت", "حرف صامت لا يُنطق", "h في بداية الكلمة", "hola", "مرحبًا", "👋"),
                        sItem("es_s1_6", "c + e,i / z", "ث / س", "«ث» في إسبانيا و«س» في أمريكا اللاتينية", "c قبل e,i و z", "zapato", "حذاء", "👟"),
                        sItem("es_s1_7", "que / qui", "ك", "q مع u تتنطق «ك»", "u صامتة", "queso", "جبنة", "🧀"),
                        sItem("es_s1_8", "gue / gui", "غ / ج", "g مع u تتنطق «غ» خفيفة", "u صامتة", "guitarra", "جيتار", "🎸")
                    )
                ),
                Lesson(
                    id = "es_sounds_more",
                    titleAr = "أصوات وإيقاع",
                    titleEn = "More Sounds",
                    kind = LessonKind.SOUNDS,
                    items = listOf(
                        sItem("es_s2_1", "b / v", "ب", "b و v نفس الصوت تقريبًا", "بين الشفتين", "vino", "نبيذ", "🍷"),
                        sItem("es_s2_2", "d (نهاية الكلمة)", "ذ خفيفة", "تُنطق خفيفة بين الثاء والذال", "في آخر الكلمة", "ciudad", "مدينة", "🏙️"),
                        sItem("es_s2_3", "a e i o u", "آ إيه إي أو أو", "الحروف المتحركة قصيرة وواضحة", "نطقها ثابت", "casa", "منزل", "🏠"),
                        sItem("es_s2_4", "g + e, i", "خ", "g قبل e,i تُنطق «خ»", "زي j", "gente", "ناس", "🧑‍🤝‍🧑"),
                        sItem("es_s2_5", "hue / gui (u صامتة)", "و / غ", "u الصامتة قبل e,i", "مثال: huevo", "huevo", "بيضة", "🥚"),
                        sItem("es_s2_6", "ch", "تش", "صوت «تش»", "حرفين مع بعض", "chico", "ولد", "👦")
                    )
                )
            )
        ),
        CourseUnit(
            id = "es_u_greetings",
            titleAr = "التحيات والتعارف",
            titleEn = "Greetings",
            emoji = "👋",
            lessons = listOf(
                Lesson(
                    id = "es_greetings",
                    titleAr = "التحيات والتعارف",
                    titleEn = "Greetings",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("es_g_1", "hola", "أولا", "مرحبًا", "Hola, ¿cómo estás?", "أهلًا، كيف حالك؟", "👋"),
                        wItem("es_g_2", "buenos días", "بوينوس دياس", "صباح الخير", "Buenos días, amigo.", "صباح الخير يا صديقي.", "🌅"),
                        wItem("es_g_3", "buenas noches", "بويناس نوتشيس", "مساء الخير / تصبح على خير", "Buenas noches, mamá.", "مساء الخير يا ماما.", "🌆"),
                        wItem("es_g_4", "adiós", "أديوس", "وداعًا", "Adiós, hasta mañana.", "إلى اللقاء، أراك غدًا.", "👋"),
                        wItem("es_g_5", "por favor", "پور فابور", "من فضلك", "Un café, por favor.", "قهوة من فضلك.", "🙏"),
                        wItem("es_g_6", "gracias", "جراسياس", "شكرًا", "¡Muchas gracias!", "شكرًا جزيلًا!", "😊"),
                        wItem("es_g_7", "perdón", "پيردون", "عفوًا / آسف", "Perdón, no entiendo.", "عفوًا، لا أفهم.", "😔"),
                        wItem("es_g_8", "sí", "سي", "نعم", "Sí, gracias.", "نعم، شكرًا.", "✅"),
                        wItem("es_g_9", "no", "نو", "لا", "No, gracias.", "لا، شكرًا.", "❌"),
                        wItem("es_g_10", "bienvenido", "بيينفينيدو", "أهلًا وسهلًا", "¡Bienvenido a Madrid!", "أهلًا بك في مدريد!", "🎉")
                    )
                )
            )
        ),
        CourseUnit(
            id = "es_u_numbers",
            titleAr = "الأرقام",
            titleEn = "Numbers",
            emoji = "🔢",
            lessons = listOf(
                Lesson(
                    id = "es_numbers",
                    titleAr = "الأرقام من 1 إلى 10",
                    titleEn = "Numbers 1-10",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("es_n_1", "uno", "أونو", "واحد", "Uno, dos, tres.", "واحد، اثنان، ثلاثة.", "1️⃣"),
                        wItem("es_n_2", "dos", "دوس", "اثنان", "Tengo dos gatos.", "عندي قطتان.", "2️⃣"),
                        wItem("es_n_3", "tres", "تريس", "ثلاثة", "Como tres manzanas.", "آكل ثلاث تفاحات.", "3️⃣"),
                        wItem("es_n_4", "cuatro", "كواترو", "أربعة", "Hay cuatro sillas.", "هناك أربعة كراسي.", "4️⃣"),
                        wItem("es_n_5", "cinco", "ثينكو", "خمسة", "Me despierto a las cinco.", "أستيقظ في الخامسة.", "5️⃣"),
                        wItem("es_n_6", "seis", "سيس", "ستة", "Mi hijo tiene seis años.", "ابني عمره ست سنوات.", "6️⃣"),
                        wItem("es_n_7", "siete", "سييتيه", "سبعة", "La semana tiene siete días.", "الأسبوع فيه سبعة أيام.", "7️⃣"),
                        wItem("es_n_8", "ocho", "أوتشو", "ثمانية", "La tienda abre a las ocho.", "المحل يفتح في الثامنة.", "8️⃣"),
                        wItem("es_n_9", "nueve", "نويبه", "تسعة", "Hay nueve estudiantes.", "هناك تسعة طلاب.", "9️⃣"),
                        wItem("es_n_10", "diez", "دييث", "عشرة", "Tengo diez dedos.", "عندي عشرة أصابع.", "🔟")
                    )
                )
            )
        ),
        CourseUnit(
            id = "es_u_family",
            titleAr = "العائلة",
            titleEn = "Family",
            emoji = "👨‍👩‍👧‍👦",
            lessons = listOf(
                Lesson(
                    id = "es_family",
                    titleAr = "أفراد العائلة",
                    titleEn = "Family Members",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("es_f_1", "madre", "مادريه", "الأم", "Mi madre es amable.", "أمي طيبة.", "👩"),
                        wItem("es_f_2", "padre", "پادريه", "الأب", "Mi padre trabaja mucho.", "أبي يعمل كثيرًا.", "👨"),
                        wItem("es_f_3", "hermano", "إيرمانو", "الأخ", "Mi hermano es alto.", "أخي طويل.", "👦"),
                        wItem("es_f_4", "hermana", "إيرمانا", "الأخت", "Mi hermana ama leer.", "أختي تحب القراءة.", "👧"),
                        wItem("es_f_5", "hijo", "إيخو", "الابن", "Su hijo es inteligente.", "ابنهم ذكي.", "👶"),
                        wItem("es_f_6", "hija", "إيخا", "الابنة", "Mi hija ama la música.", "ابنتي تحب الموسيقى.", "👧"),
                        wItem("es_f_7", "abuela", "أبويلا", "الجدة", "Mi abuela cocina muy bien.", "جدتي تطبخ جيدًا.", "👵"),
                        wItem("es_f_8", "abuelo", "أبويلو", "الجد", "Mi abuelo cuenta historias.", "جدي يحكي قصصًا.", "👴"),
                        wItem("es_f_9", "familia", "فاميلية", "العائلة", "Amo a mi familia.", "أحب عائلتي.", "👨‍👩‍👧‍👦"),
                        wItem("es_f_10", "amigo", "أميجو", "الصديق", "Carlos es mi mejor amigo.", "كارلوس أفضل صديق لي.", "🧑‍🤝‍🧑")
                    )
                )
            )
        ),
        CourseUnit(
            id = "es_u_food",
            titleAr = "الطعام والشراب",
            titleEn = "Food & Drink",
            emoji = "🍽️",
            lessons = listOf(
                Lesson(
                    id = "es_food",
                    titleAr = "الطعام والشراب",
                    titleEn = "Food & Drink",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("es_fd_1", "agua", "أجوا", "الماء", "Bebo agua cada día.", "أشرب الماء كل يوم.", "💧"),
                        wItem("es_fd_2", "pan", "پان", "الخبز", "Comemos pan en el desayuno.", "نأكل الخبز في الفطار.", "🍞"),
                        wItem("es_fd_3", "leche", "ليتشيه", "اللبن / الحليب", "El niño bebe leche.", "الطفل يشرب الحليب.", "🥛"),
                        wItem("es_fd_4", "arroz", "أروث", "الأرز", "Me gusta el arroz con pollo.", "أحب الأرز بالفراخ.", "🍚"),
                        wItem("es_fd_5", "pollo", "پويو", "الفراخ / الدجاج", "Cocinamos pollo para la cena.", "طبخنا فراخ للعشاء.", "🍗"),
                        wItem("es_fd_6", "manzana", "مانثانا", "التفاحة", "Esta manzana es roja.", "هذه التفاحة حمراء.", "🍎"),
                        wItem("es_fd_7", "té", "تيه", "الشاي", "¿Quieres té?", "تحب شاي؟", "🍵"),
                        wItem("es_fd_8", "café", "كافيه", "القهوة", "Él bebe café por la mañana.", "هو يشرب القهوة في الصباح.", "☕"),
                        wItem("es_fd_9", "huevo", "أويبو", "البيضة", "Como un huevo en el desayuno.", "آكل بيضة في الفطار.", "🥚"),
                        wItem("es_fd_10", "queso", "كيسو", "الجبنة", "Este queso es delicioso.", "هذه الجبنة لذيذة.", "🧀")
                    )
                )
            )
        ),
        CourseUnit(
            id = "es_u_colors",
            titleAr = "الألوان",
            titleEn = "Colors",
            emoji = "🎨",
            lessons = listOf(
                Lesson(
                    id = "es_colors",
                    titleAr = "الألوان الأساسية",
                    titleEn = "Colors",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("es_c_1", "rojo", "روخو", "الأحمر", "La manzana es roja.", "التفاحة حمراء.", "🔴"),
                        wItem("es_c_2", "azul", "أثول", "الأزرق", "El cielo es azul.", "السماء زرقاء.", "🔵"),
                        wItem("es_c_3", "verde", "بيرديه", "الأخضر", "La hierba es verde.", "العشب أخضر.", "🟢"),
                        wItem("es_c_4", "amarillo", "أماريو", "الأصفر", "El sol es amarillo.", "الشمس صفراء.", "🟡"),
                        wItem("es_c_5", "negro", "نيجرو", "الأسود", "Mi gato es negro.", "قطتي سوداء.", "⚫"),
                        wItem("es_c_6", "blanco", "بلانكو", "الأبيض", "La nieve es blanca.", "الثلج أبيض.", "⚪"),
                        wItem("es_c_7", "naranja", "نارانخا", "البرتقالي", "Me gusta el color naranja.", "أحب اللون البرتقالي.", "🟠"),
                        wItem("es_c_8", "morado", "مورادو", "البنفسجي", "Ella lleva un vestido morado.", "لبست فستانًا بنفسجيًا.", "🟣"),
                        wItem("es_c_9", "marrón", "مارون", "البني", "El oso es marrón.", "الدب بني.", "🟤"),
                        wItem("es_c_10", "rosa", "روسا", "الوردي", "Su bolsa es rosa.", "شنطتها وردية.", "🌸")
                    )
                )
            )
        ),
        CourseUnit(
            id = "es_u_verbs",
            titleAr = "أفعال شائعة",
            titleEn = "Common Verbs",
            emoji = "🏃",
            lessons = listOf(
                Lesson(
                    id = "es_verbs",
                    titleAr = "أفعال شائعة",
                    titleEn = "Common Verbs",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("es_v_1", "comer", "كومير", "يأكل", "Comemos juntos.", "نأكل معًا.", "🍽️"),
                        wItem("es_v_2", "beber", "بيبير", "يشرب", "Bebo té cada noche.", "أشرب الشاي كل مساء.", "🥤"),
                        wItem("es_v_3", "ir", "إير", "يذهب", "Voy al trabajo en autobús.", "أذهب إلى العمل بالباص.", "🚶"),
                        wItem("es_v_4", "venir", "بينير", "يأتي", "Ven aquí, por favor.", "تعال هنا من فضلك.", "🔜"),
                        wItem("es_v_5", "ver", "بير", "يرى", "Veo un pájaro.", "أرى عصفورًا.", "👀"),
                        wItem("es_v_6", "oír", "أوإير", "يسمع", "¿Oyes la música?", "تسمع الموسيقى؟", "👂"),
                        wItem("es_v_7", "hablar", "أبلار", "يتحدث", "Ella habla inglés muy bien.", "هي تتحدث الإنجليزية جيدًا.", "🗣️"),
                        wItem("es_v_8", "escribir", "إسكريبير", "يكتب", "Escribo una carta.", "أكتب رسالة.", "✍️"),
                        wItem("es_v_9", "leer", "ليير", "يقرأ", "Él lee un libro cada noche.", "يقرأ كتابًا كل ليلة.", "📖"),
                        wItem("es_v_10", "dormir", "دورمير", "ينام", "El bebé duerme mucho.", "الطفل ينام كثيرًا.", "😴")
                    )
                )
            )
        )
    )
)
