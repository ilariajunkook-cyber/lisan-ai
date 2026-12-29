package com.lisan.ai.data.curriculum

import com.lisan.ai.data.model.Course
import com.lisan.ai.data.model.CourseUnit
import com.lisan.ai.data.model.Lesson
import com.lisan.ai.data.model.LessonKind
import com.lisan.ai.data.model.TargetLanguage

fun italianCourse(): Course = Course(
    language = TargetLanguage.ITALIAN,
    units = listOf(
        CourseUnit(
            id = "it_u_letters",
            titleAr = "الحروف والأبجدية",
            titleEn = "Alphabet",
            emoji = "🔤",
            lessons = listOf(
                Lesson(
                    id = "it_letters",
                    titleAr = "الحروف الإيطالية (21 + المشددة)",
                    titleEn = "Italian Alphabet",
                    kind = LessonKind.LETTERS,
                    items = listOf(
                        lItem("it_l_01", "A", "آ", "فتحة مفتوحة زي «آ» في amore", "Amore", "حب", "❤️"),
                        lItem("it_l_02", "B", "بي", "باء عادية زي «بي»", "Bella", "جميلة", "✨"),
                        lItem("it_l_03", "C", "تشي", "قبل a,o,u تُنطق «ك»؛ قبل e,i تُنطق «تش»", "Casa", "منزل", "🏠"),
                        lItem("it_l_04", "D", "دي", "دال عادية زي «دي»", "Dente", "سن", "🦷"),
                        lItem("it_l_05", "E", "إيه", "فتحة/إيه مفتوحة زي «إيه»", "Elefante", "فيل", "🐘"),
                        lItem("it_l_06", "F", "إفِّي", "فاء عادية", "Fiore", "زهرة", "🌸"),
                        lItem("it_l_07", "G", "جي", "قبل a,o,u «ج»؛ قبل e,i «ج» ناعمة", "Gatto", "قطة", "🐱"),
                        lItem("it_l_08", "H", "أكّا", "حرف صامت لا يُنطق، بيغيّر صوت C و G بس", "Hotel", "فندق", "🏨"),
                        lItem("it_l_09", "I", "إي", "إي ممدودة أو قصيرة", "Isola", "جزيرة", "🏝️"),
                        lItem("it_l_10", "L", "إلْلي", "لام عادية", "Luna", "قمر", "🌙"),
                        lItem("it_l_11", "M", "إمْمي", "ميم عادية", "Mela", "تفاحة", "🍎"),
                        lItem("it_l_12", "N", "إنْني", "نون عادية", "Notte", "ليل", "🌃"),
                        lItem("it_l_13", "O", "أوه", "واو مفتوحة زي «أوه»", "Occhio", "عين", "👁️"),
                        lItem("it_l_14", "P", "پي", "باء مهموسة زي «پي»", "Pane", "خبز", "🍞"),
                        lItem("it_l_15", "Q", "كو", "دايمًا مع u وتتنطق «كو»", "Quadro", "لوحة", "🖼️"),
                        lItem("it_l_16", "R", "إرْري", "راء مرتجّة (بتُرَجَّح باللسان)", "Rosa", "وردة", "🌹"),
                        lItem("it_l_17", "S", "إسْسي", "سين مهموسة أو مجهورة حسب الكلمة", "Sole", "شمس", "☀️"),
                        lItem("it_l_18", "T", "تي", "تاء عادية", "Tavolo", "طاولة", "🪑"),
                        lItem("it_l_19", "U", "أُوو", "واو مضمومة زي «أُو»", "Uva", "عنب", "🍇"),
                        lItem("it_l_20", "V", "ڤي", "فاء مع اهتزاز الشفة السفلى زي «ڤ»", "Vino", "نبيذ", "🍷"),
                        lItem("it_l_21", "Z", "دزيتا", "تُنطق «تس» أو «دز» حسب الكلمة", "Zebra", "حمار وحشي", "🦓"),
                        lItem("it_l_22", "À", "آ مفتوحة", "a مفتوحة مشددة على آخر الكلمة", "Città", "مدينة", "🏙️"),
                        lItem("it_l_23", "È", "إيه مفتوحة", "e مفتوحة مشددة", "Caffè", "قهوة", "☕"),
                        lItem("it_l_24", "É", "إيه مغلقة", "e مغلقة مشددة", "Perché", "لماذا", "❓"),
                        lItem("it_l_25", "Ì", "إي مشددة", "i مشددة", "Sì", "نعم", "✅"),
                        lItem("it_l_26", "Ò", "أو مفتوحة", "o مفتوحة مشددة", "Però", "لكن", "🤔"),
                        lItem("it_l_27", "Ù", "أو مضمومة", "u مشددة", "Più", "أكثر", "➕")
                    )
                )
            )
        ),
        CourseUnit(
            id = "it_u_sounds",
            titleAr = "الأصوات والنطق",
            titleEn = "Sounds",
            emoji = "🔊",
            lessons = listOf(
                Lesson(
                    id = "it_sounds_cg",
                    titleAr = "أصوات C و G",
                    titleEn = "C and G Sounds",
                    kind = LessonKind.SOUNDS,
                    items = listOf(
                        sItem("it_sc_1", "ca / co / cu", "كا / كو / كو", "صوت «ك» (C قوية)", "C قبل a,o,u تُنطق «ك»", "casa", "منزل", "🏠"),
                        sItem("it_sc_2", "ce / ci", "تشي", "صوت «تش»", "C قبل e,i تُنطق «تش»", "ciao", "مرحبًا", "👋"),
                        sItem("it_sc_3", "che / chi", "كي", "صوت «ك» (C قبل h)", "h بتخلّي C صوتها «ك» حتى قبل e,i", "chiave", "مفتاح", "🔑"),
                        sItem("it_sc_4", "ga / go / gu", "جا / جو / جو", "صوت «ج» قوية", "G قبل a,o,u تُنطق «ج»", "gatto", "قطة", "🐱"),
                        sItem("it_sc_5", "ge / gi", "جي ناعمة", "صوت «ج» قبل e,i", "G قبل e,i تُنطق «ج» ناعمة زي «جي»", "gelato", "آيس كريم", "🍦"),
                        sItem("it_sc_6", "ghe / ghi", "جي", "صوت «ج» قبل h", "h بتخلّي G صوتها «ج» قوية", "ghiaccio", "ثلج", "🧊"),
                        sItem("it_sc_7", "h", "صامت", "حرف صامت لا يُنطق", "بيغيّر صوت C و G بس", "hotel", "فندق", "🏨"),
                        sItem("it_sc_8", "sc + e / i", "ش", "صوت «ش»", "sc قبل e,i تُنطق «ش»", "pesce", "سمك", "🐟")
                    )
                ),
                Lesson(
                    id = "it_sounds_special",
                    titleAr = "أصوات خاصة",
                    titleEn = "Special Sounds",
                    kind = LessonKind.SOUNDS,
                    items = listOf(
                        sItem("it_ss_1", "gl(i)", "لْي", "صوت «لْي»", "لام ناعمة زي gl في famiglia", "famiglia", "عائلة", "👨‍👩‍👧"),
                        sItem("it_ss_2", "gn", "نْي", "صوت «نْي»", "زي «ني» من الأنف", "bagno", "حمام", "🛁"),
                        sItem("it_ss_3", "z", "تس / دز", "صوت «تس» أو «دز»", "تتنوع حسب الكلمة", "pizza", "بيتزا", "🍕"),
                        sItem("it_ss_4", "doppie (ll, tt)", "مشددة", "الحرف المشدد يُنطق أطول", "زي «مَمّا» في ماما", "mamma", "ماما", "👩"),
                        sItem("it_ss_5", "qu", "كو", "صوت «كو»", "q دايمًا بتيجي مع u", "quattro", "أربعة", "4️⃣"),
                        sItem("it_ss_6", "v", "ڤ", "صوت «ڤ»", "فاء مع اهتزاز الشفة", "vino", "نبيذ", "🍷")
                    )
                )
            )
        ),
        CourseUnit(
            id = "it_u_greetings",
            titleAr = "التحيات والتعارف",
            titleEn = "Greetings",
            emoji = "👋",
            lessons = listOf(
                Lesson(
                    id = "it_greetings",
                    titleAr = "التحيات والتعارف",
                    titleEn = "Greetings",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("it_g_1", "ciao", "تشاو", "مرحبًا / أهلًا", "Ciao, come stai?", "أهلًا، كيف حالك؟", "👋"),
                        wItem("it_g_2", "buongiorno", "بونجورنو", "صباح الخير", "Buongiorno, signora.", "صباح الخير يا سيدة.", "🌅"),
                        wItem("it_g_3", "buonasera", "بوناسيرا", "مساء الخير", "Buonasera a tutti.", "مساء الخير للجميع.", "🌆"),
                        wItem("it_g_4", "arrivederci", "أريفيديرتشي", "إلى اللقاء", "Arrivederci, domani!", "إلى اللقاء غدًا!", "👋"),
                        wItem("it_g_5", "per favore", "پير فافوري", "من فضلك", "Un caffè, per favore.", "قهوة من فضلك.", "🙏"),
                        wItem("it_g_6", "grazie", "جراتسي", "شكرًا", "Grazie mille!", "شكرًا جزيلًا!", "😊"),
                        wItem("it_g_7", "scusa", "سكوزا", "عفوًا / آسف", "Scusa, non capisco.", "آسف، لا أفهم.", "😔"),
                        wItem("it_g_8", "sì", "سي", "نعم", "Sì, va bene.", "نعم، حسنًا.", "✅"),
                        wItem("it_g_9", "no", "نو", "لا", "No, grazie.", "لا، شكرًا.", "❌"),
                        wItem("it_g_10", "prego", "پريجو", "تفضل / عفوًا", "Prego, accomodati.", "تفضل، استرح.", "🙌")
                    )
                )
            )
        ),
        CourseUnit(
            id = "it_u_numbers",
            titleAr = "الأرقام",
            titleEn = "Numbers",
            emoji = "🔢",
            lessons = listOf(
                Lesson(
                    id = "it_numbers",
                    titleAr = "الأرقام من 1 إلى 10",
                    titleEn = "Numbers 1-10",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("it_n_1", "uno", "أونو", "واحد", "Uno, due, tre!", "واحد، اثنان، ثلاثة!", "1️⃣"),
                        wItem("it_n_2", "due", "دُوِه", "اثنان", "Ho due gatti.", "عندي قطتان.", "2️⃣"),
                        wItem("it_n_3", "tre", "تريه", "ثلاثة", "Mangio tre mele.", "آكل ثلاث تفاحات.", "3️⃣"),
                        wItem("it_n_4", "quattro", "كواترو", "أربعة", "Ci sono quattro sedie.", "هناك أربعة كراسي.", "4️⃣"),
                        wItem("it_n_5", "cinque", "تشينكويه", "خمسة", "Mi alzo alle cinque.", "أستيقظ في الخامسة.", "5️⃣"),
                        wItem("it_n_6", "sei", "ساي", "ستة", "Mio figlio ha sei anni.", "ابني عمره ست سنوات.", "6️⃣"),
                        wItem("it_n_7", "sette", "سيتيه", "سبعة", "La settimana ha sette giorni.", "الأسبوع فيه سبعة أيام.", "7️⃣"),
                        wItem("it_n_8", "otto", "أوتو", "ثمانية", "Il negozio apre alle otto.", "المحل يفتح في الثامنة.", "8️⃣"),
                        wItem("it_n_9", "nove", "نوفيه", "تسعة", "Ci sono nove studenti.", "هناك تسعة طلاب.", "9️⃣"),
                        wItem("it_n_10", "dieci", "دياتشي", "عشرة", "Ho dieci dita.", "عندي عشرة أصابع.", "🔟")
                    )
                )
            )
        ),
        CourseUnit(
            id = "it_u_family",
            titleAr = "العائلة",
            titleEn = "Family",
            emoji = "👨‍👩‍👧‍👦",
            lessons = listOf(
                Lesson(
                    id = "it_family",
                    titleAr = "أفراد العائلة",
                    titleEn = "Family Members",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("it_f_1", "madre", "مادريه", "الأم", "Mia madre è gentile.", "أمي طيبة.", "👩"),
                        wItem("it_f_2", "padre", "پادريه", "الأب", "Mio padre lavora molto.", "أبي يعمل كثيرًا.", "👨"),
                        wItem("it_f_3", "fratello", "فراتيللو", "الأخ", "Mio fratello è alto.", "أخي طويل.", "👦"),
                        wItem("it_f_4", "sorella", "سوريللا", "الأخت", "Mia sorella ama leggere.", "أختي تحب القراءة.", "👧"),
                        wItem("it_f_5", "figlio", "فيلْيو", "الابن", "Il loro figlio è intelligente.", "ابنهم ذكي.", "👶"),
                        wItem("it_f_6", "figlia", "فيلْيا", "الابنة", "Mia figlia ama la musica.", "ابنتي تحب الموسيقى.", "👧"),
                        wItem("it_f_7", "nonna", "نونّا", "الجدة", "Mia nonna cucina bene.", "جدتي تطبخ جيدًا.", "👵"),
                        wItem("it_f_8", "nonno", "نونّو", "الجد", "Mio nonno racconta storie.", "جدي يحكي قصصًا.", "👴"),
                        wItem("it_f_9", "famiglia", "فاميلْيا", "العائلة", "Amo la mia famiglia.", "أحب عائلتي.", "👨‍👩‍👧‍👦"),
                        wItem("it_f_10", "amico", "أميكو", "الصديق", "Marco è il mio migliore amico.", "ماركو أفضل صديق لي.", "🧑‍🤝‍🧑")
                    )
                )
            )
        ),
        CourseUnit(
            id = "it_u_food",
            titleAr = "الطعام والشراب",
            titleEn = "Food & Drink",
            emoji = "🍽️",
            lessons = listOf(
                Lesson(
                    id = "it_food",
                    titleAr = "الطعام والشراب",
                    titleEn = "Food & Drink",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("it_fd_1", "acqua", "أكوا", "الماء", "Bevo acqua ogni giorno.", "أشرب الماء كل يوم.", "💧"),
                        wItem("it_fd_2", "pane", "پانه", "الخبز", "Mangiamo pane a colazione.", "نأكل الخبز في الفطار.", "🍞"),
                        wItem("it_fd_3", "latte", "لاتيه", "اللبن / الحليب", "Il bambino beve latte.", "الطفل يشرب الحليب.", "🥛"),
                        wItem("it_fd_4", "riso", "ريزو", "الأرز", "Mi piace il riso con il pollo.", "أحب الأرز بالفراخ.", "🍚"),
                        wItem("it_fd_5", "pollo", "پوللو", "الفراخ / الدجاج", "Abbiamo cucinato il pollo.", "طبخنا الفراخ.", "🍗"),
                        wItem("it_fd_6", "mela", "ميلا", "التفاحة", "Questa mela è rossa.", "هذه التفاحة حمراء.", "🍎"),
                        wItem("it_fd_7", "tè", "تيه", "الشاي", "Vuoi del tè?", "تحب شاي؟", "🍵"),
                        wItem("it_fd_8", "caffè", "كاففيه", "القهوة", "Lui beve caffè la mattina.", "هو يشرب القهوة في الصباح.", "☕"),
                        wItem("it_fd_9", "uovo", "أوڤو", "البيضة", "Mangio un uovo a colazione.", "آكل بيضة في الفطار.", "🥚"),
                        wItem("it_fd_10", "formaggio", "فورماجّو", "الجبنة", "Questo formaggio è buonissimo.", "هذه الجبنة لذيذة جدًا.", "🧀")
                    )
                )
            )
        ),
        CourseUnit(
            id = "it_u_colors",
            titleAr = "الألوان",
            titleEn = "Colors",
            emoji = "🎨",
            lessons = listOf(
                Lesson(
                    id = "it_colors",
                    titleAr = "الألوان الأساسية",
                    titleEn = "Colors",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("it_c_1", "rosso", "روسو", "الأحمر", "La mela è rossa.", "التفاحة حمراء.", "🔴"),
                        wItem("it_c_2", "blu", "بلو", "الأزرق", "Il cielo è blu.", "السماء زرقاء.", "🔵"),
                        wItem("it_c_3", "verde", "ڤيرديه", "الأخضر", "L'erba è verde.", "العشب أخضر.", "🟢"),
                        wItem("it_c_4", "giallo", "جاللو", "الأصفر", "Il sole è giallo.", "الشمس صفراء.", "🟡"),
                        wItem("it_c_5", "nero", "نيرو", "الأسود", "Il mio gatto è nero.", "قطتي سوداء.", "⚫"),
                        wItem("it_c_6", "bianco", "بيانكو", "الأبيض", "La neve è bianca.", "الثلج أبيض.", "⚪"),
                        wItem("it_c_7", "arancione", "أرانتشونيه", "البرتقالي", "Mi piace il colore arancione.", "أحب اللون البرتقالي.", "🟠"),
                        wItem("it_c_8", "viola", "ڤيولا", "البنفسجي", "Lei ha un vestito viola.", "عندها فستان بنفسجي.", "🟣"),
                        wItem("it_c_9", "marrone", "مارّونيه", "البني", "L'orso è marrone.", "الدب بني.", "🟤"),
                        wItem("it_c_10", "rosa", "روزا", "الوردي", "La sua borsa è rosa.", "شنطتها وردية.", "🌸")
                    )
                )
            )
        ),
        CourseUnit(
            id = "it_u_verbs",
            titleAr = "أفعال شائعة",
            titleEn = "Common Verbs",
            emoji = "🏃",
            lessons = listOf(
                Lesson(
                    id = "it_verbs",
                    titleAr = "أفعال شائعة",
                    titleEn = "Common Verbs",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("it_v_1", "mangiare", "مانجاره", "يأكل", "Mangiamo insieme.", "نأكل معًا.", "🍽️"),
                        wItem("it_v_2", "bere", "بيريه", "يشرب", "Bevo tè ogni sera.", "أشرب الشاي كل مساء.", "🥤"),
                        wItem("it_v_3", "andare", "أنداره", "يذهب", "Vado al lavoro in autobus.", "أذهب إلى العمل بالباص.", "🚶"),
                        wItem("it_v_4", "venire", "ڤينيره", "يأتي", "Vieni qui, per favore.", "تعال هنا من فضلك.", "🔜"),
                        wItem("it_v_5", "vedere", "ڤيديره", "يرى", "Vedo un uccello.", "أرى عصفورًا.", "👀"),
                        wItem("it_v_6", "sentire", "سينتيره", "يسمع / يحس", "Senti la musica?", "تسمع الموسيقى؟", "👂"),
                        wItem("it_v_7", "parlare", "پارلاره", "يتحدث", "Parla inglese molto bene.", "هو يتحدث الإنجليزية جيدًا.", "🗣️"),
                        wItem("it_v_8", "scrivere", "سكريڤيره", "يكتب", "Scrivo una lettera.", "أكتب رسالة.", "✍️"),
                        wItem("it_v_9", "leggere", "ليجّيره", "يقرأ", "Legge un libro ogni notte.", "يقرأ كتابًا كل ليلة.", "📖"),
                        wItem("it_v_10", "dormire", "دورميره", "ينام", "Il bambino dorme molto.", "الطفل ينام كثيرًا.", "😴")
                    )
                )
            )
        )
    )
)
