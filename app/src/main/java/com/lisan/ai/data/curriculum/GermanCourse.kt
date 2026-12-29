package com.lisan.ai.data.curriculum

import com.lisan.ai.data.model.Course
import com.lisan.ai.data.model.CourseUnit
import com.lisan.ai.data.model.Lesson
import com.lisan.ai.data.model.LessonKind
import com.lisan.ai.data.model.TargetLanguage

fun germanCourse(): Course = Course(
    language = TargetLanguage.GERMAN,
    units = listOf(
        CourseUnit(
            id = "de_u_letters",
            titleAr = "الحروف والأبجدية",
            titleEn = "Alphabet",
            emoji = "🔤",
            lessons = listOf(
                Lesson(
                    id = "de_letters",
                    titleAr = "الحروف الألمانية (30)",
                    titleEn = "The 30 Letters",
                    kind = LessonKind.LETTERS,
                    items = listOf(
                        lItem("de_l_01", "A", "آ", "فتحة مفتوحة زي «آ»", "Apfel", "تفاحة", "🍎"),
                        lItem("de_l_02", "B", "بيه", "باء عادية", "Buch", "كتاب", "📖"),
                        lItem("de_l_03", "C", "تسيه", "تُنطق «تس» قبل e,i و«ك» في كلمات أجنبية", "Computer", "كمبيوتر", "💻"),
                        lItem("de_l_04", "D", "ديه", "دال عادية", "Danke", "شكرًا", "🙏"),
                        lItem("de_l_05", "E", "إيه", "إيه مفتوحة", "Elefant", "فيل", "🐘"),
                        lItem("de_l_06", "F", "إف", "فاء عادية", "Fisch", "سمكة", "🐟"),
                        lItem("de_l_07", "G", "غيه", "جي مصرية زي «ج» في جاردن", "Garten", "حديقة", "🌳"),
                        lItem("de_l_08", "H", "ها", "هاء مع نفس", "Haus", "منزل", "🏠"),
                        lItem("de_l_09", "I", "إي", "إي قصيرة", "Insel", "جزيرة", "🏝️"),
                        lItem("de_l_10", "J", "يوت", "تُنطق «ي»", "Junge", "ولد", "👦"),
                        lItem("de_l_11", "K", "كا", "كاف مهموسة", "Katze", "قطة", "🐱"),
                        lItem("de_l_12", "L", "إل", "لام عادية", "Lampe", "مصباح", "💡"),
                        lItem("de_l_13", "M", "إم", "ميم عادية", "Mond", "قمر", "🌙"),
                        lItem("de_l_14", "N", "إن", "نون عادية", "Nacht", "ليل", "🌃"),
                        lItem("de_l_15", "O", "أوه", "واو مفتوحة", "Obst", "فاكهة", "🍇"),
                        lItem("de_l_16", "P", "پيه", "باء مهموسة", "Pizza", "بيتزا", "🍕"),
                        lItem("de_l_17", "Q", "كو", "دايمًا مع u وتتنطق «كو»", "Quelle", "نبع / مصدر", "💧"),
                        lItem("de_l_18", "R", "إر", "راء من الحلق", "Regen", "مطر", "🌧️"),
                        lItem("de_l_19", "S", "إس", "سين، و«ش» في أول الكلمة قبل متحرك", "Sonne", "شمس", "☀️"),
                        lItem("de_l_20", "T", "تيه", "تاء مهموسة", "Tisch", "طاولة", "🪑"),
                        lItem("de_l_21", "U", "أُو", "واو مضمومة زي «أُو»", "Uhr", "ساعة", "⌚"),
                        lItem("de_l_22", "V", "فاو", "تُنطق «ف» غالبًا", "Vogel", "عصفور", "🐦"),
                        lItem("de_l_23", "W", "ڤيه", "تُنطق «ڤ»", "Wasser", "ماء", "💧"),
                        lItem("de_l_24", "X", "إكس", "صوت «كس»", "Xylophon", "زيلوفون", "🎼"),
                        lItem("de_l_25", "Y", "إبسيلون", "تُنطق «إي» غالبًا", "Yoga", "يوجا", "🧘"),
                        lItem("de_l_26", "Z", "تسيت", "تُنطق «تس»", "Zug", "قطار", "🚆"),
                        lItem("de_l_27", "Ä", "آ أوملاوت", "إيه مفتوحة نحو «آ»", "Äpfel", "تفاح", "🍎"),
                        lItem("de_l_28", "Ö", "أو أوملاوت", "أو مع تدوير الشفاه نحو «إي»", "Öl", "زيت", "🫒"),
                        lItem("de_l_29", "Ü", "أُو أوملاوت", "أو مضمومة بشفاه مدورة نحو «إي»", "Übung", "تمرين", "🏋️"),
                        lItem("de_l_30", "ß", "إس تسيت", "سين حادة «سس» زي «شتراسه»", "Straße", "شارع", "🛣️")
                    )
                )
            )
        ),
        CourseUnit(
            id = "de_u_sounds",
            titleAr = "الأصوات والنطق",
            titleEn = "Sounds",
            emoji = "🔊",
            lessons = listOf(
                Lesson(
                    id = "de_sounds_umlauts",
                    titleAr = "الأوملاوت والحروف الخاصة",
                    titleEn = "Umlauts & Special Sounds",
                    kind = LessonKind.SOUNDS,
                    items = listOf(
                        sItem("de_s1_1", "ä", "آ أوملاوت", "صوت الإيه المفتوحة نحو «آ»", "إيه مفتوحة مش ممدودة", "Bär", "دب", "🐻"),
                        sItem("de_s1_2", "ö", "أو أوملاوت", "صوت «أو» بشفاه مدورة للأمام", "زي «إيه» مع ضم الشفاه", "schön", "جميل", "🌸"),
                        sItem("de_s1_3", "ü", "أُو أوملاوت", "صوت «أو» مضمومة بشفاه مدورة", "زي «إي» مع ضم الشفاه", "über", "فوق / عن", "⬆️"),
                        sItem("de_s1_4", "ß", "إس تسيت", "صوت «س» قوية", "زي «سس» في «شتراسه»", "Straße", "شارع", "🛣️"),
                        sItem("de_s1_5", "ch (ich)", "ش / خ خفيفة", "صوت «ش» رقيقة", "بعد e و i", "ich", "أنا", "🙋"),
                        sItem("de_s1_6", "ch (ach)", "خ", "صوت «خ» من الحلق", "بعد a و o و u", "Bach", "جدول ماء", "🏞️"),
                        sItem("de_s1_7", "sch", "ش", "صوت «ش»", "ثلاث حروف ورا بعض", "Schule", "مدرسة", "🏫"),
                        sItem("de_s1_8", "ei", "آي", "صوت «آي»", "عكس ie", "Eis", "آيس كريم", "🍦")
                    )
                ),
                Lesson(
                    id = "de_sounds_diphthongs",
                    titleAr = "أصوات مزدوجة وحروف مهمة",
                    titleEn = "More Sounds",
                    kind = LessonKind.SOUNDS,
                    items = listOf(
                        sItem("de_s2_1", "ie", "إي ممدودة", "صوت «إي» ممدود", "زي «إي» طويلة", "Liebe", "حب", "❤️"),
                        sItem("de_s2_2", "eu / äu", "أوي", "صوت «أوي»", "زي «أُوي»", "Freund", "صديق", "🧑‍🤝‍🧑"),
                        sItem("de_s2_3", "sp", "شپ", "تُنطق «شپ» في أول الكلمة", "في بداية الكلمة بس", "Sport", "رياضة", "⚽"),
                        sItem("de_s2_4", "st", "شت", "تُنطق «شت» في أول الكلمة", "في بداية الكلمة بس", "Stern", "نجمة", "⭐"),
                        sItem("de_s2_5", "w", "ڤ", "صوت «ڤ»", "زي f بس مجهورة", "Wasser", "ماء", "💧"),
                        sItem("de_s2_6", "v", "ف", "صوت «ف»", "في أغلب الكلمات", "Vater", "أب", "👨"),
                        sItem("de_s2_7", "j", "ي", "صوت «ي»", "زي y في «يَس»", "Ja", "نعم", "✅"),
                        sItem("de_s2_8", "z", "تس", "صوت «تس»", "زي «تس» في «تسيت»", "Zeit", "وقت", "⏰")
                    )
                )
            )
        ),
        CourseUnit(
            id = "de_u_greetings",
            titleAr = "التحيات والتعارف",
            titleEn = "Greetings",
            emoji = "👋",
            lessons = listOf(
                Lesson(
                    id = "de_greetings",
                    titleAr = "التحيات والتعارف",
                    titleEn = "Greetings",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("de_g_1", "hallo", "هالو", "مرحبًا", "Hallo, wie geht es dir?", "مرحبًا، كيف حالك؟", "👋"),
                        wItem("de_g_2", "guten Morgen", "جوتن مورجن", "صباح الخير", "Guten Morgen, Mama!", "صباح الخير يا ماما!", "🌅"),
                        wItem("de_g_3", "guten Abend", "جوتن آبند", "مساء الخير", "Guten Abend, meine Damen und Herren.", "مساء الخير سيداتي وسادتي.", "🌆"),
                        wItem("de_g_4", "tschüss", "تشوس", "وداعًا", "Tschüss, bis morgen!", "إلى اللقاء غدًا!", "👋"),
                        wItem("de_g_5", "bitte", "بِتّه", "من فضلك", "Ein Wasser, bitte.", "ماء من فضلك.", "🙏"),
                        wItem("de_g_6", "danke", "دانكه", "شكرًا", "Vielen Dank!", "شكرًا جزيلًا!", "😊"),
                        wItem("de_g_7", "Entschuldigung", "إنتشولديجونج", "عفوًا / آسف", "Entschuldigung, wo ist der Bahnhof?", "عفوًا، أين محطة القطار؟", "😔"),
                        wItem("de_g_8", "ja", "يا", "نعم", "Ja, ich verstehe.", "نعم، أنا أفهم.", "✅"),
                        wItem("de_g_9", "nein", "ناين", "لا", "Nein, danke.", "لا، شكرًا.", "❌"),
                        wItem("de_g_10", "willkommen", "فيلكومن", "أهلًا وسهلًا", "Willkommen in Berlin!", "أهلًا بك في برلين!", "🎉")
                    )
                )
            )
        ),
        CourseUnit(
            id = "de_u_numbers",
            titleAr = "الأرقام",
            titleEn = "Numbers",
            emoji = "🔢",
            lessons = listOf(
                Lesson(
                    id = "de_numbers",
                    titleAr = "الأرقام من 1 إلى 10",
                    titleEn = "Numbers 1-10",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("de_n_1", "eins", "آينس", "واحد", "Eins, zwei, drei!", "واحد، اثنان، ثلاثة!", "1️⃣"),
                        wItem("de_n_2", "zwei", "تسفاي", "اثنان", "Ich habe zwei Katzen.", "عندي قطتان.", "2️⃣"),
                        wItem("de_n_3", "drei", "دراي", "ثلاثة", "Drei Äpfel, bitte.", "ثلاث تفاحات من فضلك.", "3️⃣"),
                        wItem("de_n_4", "vier", "فير", "أربعة", "Wir haben vier Stühle.", "عندنا أربعة كراسي.", "4️⃣"),
                        wItem("de_n_5", "fünf", "فُنف", "خمسة", "Ich stehe um fünf auf.", "أستيقظ في الخامسة.", "5️⃣"),
                        wItem("de_n_6", "sechs", "زيكس", "ستة", "Mein Sohn ist sechs Jahre alt.", "ابني عمره ست سنوات.", "6️⃣"),
                        wItem("de_n_7", "sieben", "زيبن", "سبعة", "Die Woche hat sieben Tage.", "الأسبوع فيه سبعة أيام.", "7️⃣"),
                        wItem("de_n_8", "acht", "آخت", "ثمانية", "Der Kurs beginnt um acht.", "الكورس يبدأ في الثامنة.", "8️⃣"),
                        wItem("de_n_9", "neun", "نوين", "تسعة", "Hier sind neun Studenten.", "هنا تسعة طلاب.", "9️⃣"),
                        wItem("de_n_10", "zehn", "تسين", "عشرة", "Ich habe zehn Finger.", "عندي عشرة أصابع.", "🔟")
                    )
                )
            )
        ),
        CourseUnit(
            id = "de_u_family",
            titleAr = "العائلة",
            titleEn = "Family",
            emoji = "👨‍👩‍👧‍👦",
            lessons = listOf(
                Lesson(
                    id = "de_family",
                    titleAr = "أفراد العائلة",
                    titleEn = "Family Members",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("de_f_1", "Mutter", "موتر", "الأم", "Meine Mutter ist freundlich.", "أمي لطيفة.", "👩"),
                        wItem("de_f_2", "Vater", "فاتر", "الأب", "Mein Vater arbeitet viel.", "أبي يعمل كثيرًا.", "👨"),
                        wItem("de_f_3", "Bruder", "برودر", "الأخ", "Mein Bruder ist groß.", "أخي طويل.", "👦"),
                        wItem("de_f_4", "Schwester", "شفستر", "الأخت", "Meine Schwester liest gern.", "أختي تحب القراءة.", "👧"),
                        wItem("de_f_5", "Sohn", "زون", "الابن", "Ihr Sohn ist klug.", "ابنهم ذكي.", "👶"),
                        wItem("de_f_6", "Tochter", "توختر", "الابنة", "Meine Tochter liebt Musik.", "ابنتي تحب الموسيقى.", "👧"),
                        wItem("de_f_7", "Oma", "أوما", "الجدة", "Meine Oma kocht gut.", "جدتي تطبخ جيدًا.", "👵"),
                        wItem("de_f_8", "Opa", "أوپا", "الجد", "Mein Opa erzählt Geschichten.", "جدي يحكي قصصًا.", "👴"),
                        wItem("de_f_9", "Familie", "فاميلية", "العائلة", "Ich liebe meine Familie.", "أحب عائلتي.", "👨‍👩‍👧‍👦"),
                        wItem("de_f_10", "Freund", "فرويند", "الصديق", "Er ist mein bester Freund.", "هو أفضل صديق لي.", "🧑‍🤝‍🧑")
                    )
                )
            )
        ),
        CourseUnit(
            id = "de_u_food",
            titleAr = "الطعام والشراب",
            titleEn = "Food & Drink",
            emoji = "🍽️",
            lessons = listOf(
                Lesson(
                    id = "de_food",
                    titleAr = "الطعام والشراب",
                    titleEn = "Food & Drink",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("de_fd_1", "Wasser", "فاسر", "الماء", "Ich trinke jeden Tag Wasser.", "أشرب الماء كل يوم.", "💧"),
                        wItem("de_fd_2", "Brot", "بروت", "الخبز", "Wir essen Brot zum Frühstück.", "نأكل الخبز في الفطار.", "🍞"),
                        wItem("de_fd_3", "Milch", "ميلش", "اللبن / الحليب", "Das Kind trinkt Milch.", "الطفل يشرب الحليب.", "🥛"),
                        wItem("de_fd_4", "Reis", "رايس", "الأرز", "Ich mag Reis mit Hähnchen.", "أحب الأرز بالفراخ.", "🍚"),
                        wItem("de_fd_5", "Hähnchen", "هينشين", "الفراخ / الدجاج", "Wir haben Hähnchen gekocht.", "طبخنا الفراخ.", "🍗"),
                        wItem("de_fd_6", "Apfel", "آپفل", "التفاحة", "Dieser Apfel ist rot.", "هذه التفاحة حمراء.", "🍎"),
                        wItem("de_fd_7", "Tee", "تيه", "الشاي", "Möchtest du Tee?", "تحب شاي؟", "🍵"),
                        wItem("de_fd_8", "Kaffee", "كافيه", "القهوة", "Er trinkt morgens Kaffee.", "هو يشرب القهوة في الصباح.", "☕"),
                        wItem("de_fd_9", "Ei", "آي", "البيضة", "Ich esse ein Ei zum Frühstück.", "آكل بيضة في الفطار.", "🥚"),
                        wItem("de_fd_10", "Käse", "كيزه", "الجبنة", "Dieser Käse ist lecker.", "هذه الجبنة لذيذة.", "🧀")
                    )
                )
            )
        ),
        CourseUnit(
            id = "de_u_colors",
            titleAr = "الألوان",
            titleEn = "Colors",
            emoji = "🎨",
            lessons = listOf(
                Lesson(
                    id = "de_colors",
                    titleAr = "الألوان الأساسية",
                    titleEn = "Colors",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("de_c_1", "rot", "روت", "الأحمر", "Der Apfel ist rot.", "التفاحة حمراء.", "🔴"),
                        wItem("de_c_2", "blau", "بلاو", "الأزرق", "Der Himmel ist blau.", "السماء زرقاء.", "🔵"),
                        wItem("de_c_3", "grün", "جرون", "الأخضر", "Das Gras ist grün.", "العشب أخضر.", "🟢"),
                        wItem("de_c_4", "gelb", "جيلب", "الأصفر", "Die Sonne ist gelb.", "الشمس صفراء.", "🟡"),
                        wItem("de_c_5", "schwarz", "شفارتس", "الأسود", "Meine Katze ist schwarz.", "قطتي سوداء.", "⚫"),
                        wItem("de_c_6", "weiß", "فايس", "الأبيض", "Der Schnee ist weiß.", "الثلج أبيض.", "⚪"),
                        wItem("de_c_7", "orange", "أورانجه", "البرتقالي", "Ich mag die Farbe Orange.", "أحب اللون البرتقالي.", "🟠"),
                        wItem("de_c_8", "lila", "ليلا", "البنفسجي", "Sie trägt ein lila Kleid.", "لبست فستانًا بنفسجيًا.", "🟣"),
                        wItem("de_c_9", "braun", "براون", "البني", "Der Bär ist braun.", "الدب بني.", "🟤"),
                        wItem("de_c_10", "rosa", "روزا", "الوردي", "Ihre Tasche ist rosa.", "شنطتها وردية.", "🌸")
                    )
                )
            )
        ),
        CourseUnit(
            id = "de_u_verbs",
            titleAr = "أفعال شائعة",
            titleEn = "Common Verbs",
            emoji = "🏃",
            lessons = listOf(
                Lesson(
                    id = "de_verbs",
                    titleAr = "أفعال شائعة",
                    titleEn = "Common Verbs",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("de_v_1", "essen", "إسن", "يأكل", "Wir essen zusammen.", "نأكل معًا.", "🍽️"),
                        wItem("de_v_2", "trinken", "ترينكن", "يشرب", "Ich trinke Tee.", "أشرب الشاي.", "🥤"),
                        wItem("de_v_3", "gehen", "جيهن", "يذهب", "Ich gehe zur Arbeit.", "أذهب إلى العمل.", "🚶"),
                        wItem("de_v_4", "kommen", "كومن", "يأتي", "Komm bitte hierher.", "تعال هنا من فضلك.", "🔜"),
                        wItem("de_v_5", "sehen", "زيهن", "يرى", "Ich sehe einen Vogel.", "أرى عصفورًا.", "👀"),
                        wItem("de_v_6", "hören", "هورن", "يسمع", "Kannst du mich hören?", "هل تسمعني؟", "👂"),
                        wItem("de_v_7", "sprechen", "شپريشن", "يتحدث", "Sie spricht gut Englisch.", "هي تتحدث الإنجليزية جيدًا.", "🗣️"),
                        wItem("de_v_8", "schreiben", "شرايبن", "يكتب", "Ich schreibe einen Brief.", "أكتب رسالة.", "✍️"),
                        wItem("de_v_9", "lesen", "ليزن", "يقرأ", "Er liest jeden Abend ein Buch.", "يقرأ كتابًا كل مساء.", "📖"),
                        wItem("de_v_10", "schlafen", "شلافن", "ينام", "Das Baby schläft viel.", "الطفل ينام كثيرًا.", "😴")
                    )
                )
            )
        )
    )
)
