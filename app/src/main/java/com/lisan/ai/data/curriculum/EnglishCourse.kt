package com.lisan.ai.data.curriculum

import com.lisan.ai.data.model.Course
import com.lisan.ai.data.model.CourseUnit
import com.lisan.ai.data.model.Lesson
import com.lisan.ai.data.model.LessonKind
import com.lisan.ai.data.model.TargetLanguage

fun englishCourse(): Course = Course(
    language = TargetLanguage.ENGLISH,
    units = listOf(
        CourseUnit(
            id = "en_u_letters",
            titleAr = "الحروف والأبجدية",
            titleEn = "Alphabet",
            emoji = "🔤",
            lessons = listOf(
                Lesson(
                    id = "en_letters",
                    titleAr = "حروف الإنجليزية الـ26",
                    titleEn = "The 26 Letters",
                    kind = LessonKind.LETTERS,
                    items = listOf(
                        lItem("en_l_a", "A", "إيه", "صوت مفتوح بين الألف والكسرة، زي الألف في cat", "Apple", "تفاحة", "🍎"),
                        lItem("en_l_b", "B", "بي", "باء مع فتحة خفيفة، زي «بَت»", "Ball", "كرة", "⚽"),
                        lItem("en_l_c", "C", "سي", "تُنطق «ك» أو «س» حسب الكلمة", "Cat", "قطة", "🐱"),
                        lItem("en_l_d", "D", "دي", "دال عادية زي «دُوج»", "Dog", "كلب", "🐶"),
                        lItem("en_l_e", "E", "إي", "كسرة أو ياء خفيفة زي «إيج»", "Elephant", "فيل", "🐘"),
                        lItem("en_l_f", "F", "إف", "فاء مع همسة ونفس خفيف", "Fish", "سمكة", "🐟"),
                        lItem("en_l_g", "G", "جي", "جيم مصرية غير معطّشة زي «جوو»", "Goat", "ماعز", "🐐"),
                        lItem("en_l_h", "H", "إيتش", "هاء مع نفس خفيف زي «هَت»", "Hat", "قبعة", "🎩"),
                        lItem("en_l_i", "I", "آي", "زي «آي» أو الكسرة القصيرة", "Ice cream", "آيس كريم", "🍦"),
                        lItem("en_l_j", "J", "جيه", "جيم مصرية مع صوت «دج» زي «جَمب»", "Juice", "عصير", "🧃"),
                        lItem("en_l_k", "K", "كيه", "كاف مهموسة زي «كَيْ»", "Key", "مفتاح", "🔑"),
                        lItem("en_l_l", "L", "إل", "لام زي «لايون»", "Lion", "أسد", "🦁"),
                        lItem("en_l_m", "M", "إم", "ميم زي «مُون»", "Moon", "قمر", "🌙"),
                        lItem("en_l_n", "N", "إن", "نون زي «نُوز»", "Nose", "أنف", "👃"),
                        lItem("en_l_o", "O", "أوه", "واو مضمومة زي «أورانج»", "Orange", "برتقال", "🍊"),
                        lItem("en_l_p", "P", "پي", "باء مهموسة مع نفس خفيف زي «پيت»", "Pizza", "بيتزا", "🍕"),
                        lItem("en_l_q", "Q", "كيو", "دايمًا بتيجي مع u وتتنطق «كو»", "Queen", "ملكة", "👑"),
                        lItem("en_l_r", "R", "آر", "راء مع تدوير اللسان للخلف قليلًا", "Rabbit", "أرنب", "🐰"),
                        lItem("en_l_s", "S", "إس", "سين مهموسة زي «سَن»", "Sun", "شمس", "☀️"),
                        lItem("en_l_t", "T", "تي", "تاء مهموسة زي «تري»", "Tree", "شجرة", "🌳"),
                        lItem("en_l_u", "U", "يو", "ياء مع ضم الشفاه زي «يُو»", "Umbrella", "مظلة", "☂️"),
                        lItem("en_l_v", "V", "ڤي", "فاء مع اهتزاز الشفة السفلى (قريبة من «ف» مجهورة)", "Van", "عربة صغيرة", "🚐"),
                        lItem("en_l_w", "W", "دبليو", "واو ممدودة زي «ووتر»", "Water", "ماء", "💧"),
                        lItem("en_l_x", "X", "إكس", "صوتها «كس» زي «إكس»", "Xylophone", "زيلوفون (آلة موسيقية)", "🎼"),
                        lItem("en_l_y", "Y", "واي", "ياء زي «يِلُو»", "Yellow", "أصفر", "💛"),
                        lItem("en_l_z", "Z", "زي", "زاي مجهورة زي «زيبرا»", "Zebra", "حمار وحشي", "🦓")
                    )
                )
            )
        ),
        CourseUnit(
            id = "en_u_sounds",
            titleAr = "الأصوات والنطق",
            titleEn = "Sounds",
            emoji = "🔊",
            lessons = listOf(
                Lesson(
                    id = "en_sounds_vowels",
                    titleAr = "أصوات الحروف المتحركة",
                    titleEn = "Vowel Sounds",
                    kind = LessonKind.SOUNDS,
                    items = listOf(
                        sItem("en_sv_1", "a /æ/", "آ قصيرة", "صوت الفتحة القصيرة /æ/", "زي «آ» قصيرة بين الفتح والكسر", "cat", "قطة", "🐱"),
                        sItem("en_sv_2", "e /e/", "إيه قصيرة", "صوت الكسرة القصيرة /e/", "زي «إيه» مختصرة", "bed", "سرير", "🛏️"),
                        sItem("en_sv_3", "i /ɪ/", "إي قصيرة", "صوت /ɪ/ قصير", "بين الكسرة والفتحة الخفيفة", "sit", "يجلس", "🪑"),
                        sItem("en_sv_4", "o /ɑː/", "أو مفتوحة", "صوت /ɑː/ مفتوح", "زي «آ» ممدودة من الحلق (اللهجة الأمريكية)", "dog", "كلب", "🐶"),
                        sItem("en_sv_5", "u /ʌ/", "أَ قصيرة", "صوت /ʌ/ قصير", "زي فتحة قصيرة في نص الكلمة", "cup", "كوب", "🥤"),
                        sItem("en_sv_6", "ee /iː/", "إي ممدودة", "صوت الياء الممدودة /iː/", "زي «إي» طويلة", "see", "يرى", "👀"),
                        sItem("en_sv_7", "a_e /eɪ/", "إيه ممدودة", "صوت /eɪ/ (إيه ممدودة)", "حرف a وبعده e صامتة تمد الصوت", "cake", "كيكة", "🍰"),
                        sItem("en_sv_8", "i_e /aɪ/", "آي", "صوت /aɪ/ (آي)", "حرف i وبعده e صامتة", "bike", "دراجة", "🚲")
                    )
                ),
                Lesson(
                    id = "en_sounds_digraphs",
                    titleAr = "الأصوات المزدوجة Digraphs",
                    titleEn = "Digraphs",
                    kind = LessonKind.SOUNDS,
                    items = listOf(
                        sItem("en_sd_1", "sh", "ش", "صوت «ش» /ʃ/", "حرفين مع بعض بصوت واحد", "ship", "سفينة", "🚢"),
                        sItem("en_sd_2", "ch", "تش", "صوت «تش» /tʃ/", "زي «تش» في «تشاي»", "chair", "كرسي", "🪑"),
                        sItem("en_sd_3", "th (think)", "ث", "صوت «ث» مهموس /θ/", "لسانك بين الأسنان مع نفس", "think", "يفكر", "🤔"),
                        sItem("en_sd_4", "th (this)", "ذ", "صوت «ذ» مجهور /ð/", "لسانك بين الأسنان مع اهتزاز", "this", "هذا", "👉"),
                        sItem("en_sd_5", "ph", "ف", "صوت «ف» /f/", "زي حرف f", "phone", "تليفون", "📱"),
                        sItem("en_sd_6", "wh", "و", "صوت «و» /w/", "حرف w قبل h", "what", "ماذا", "❓"),
                        sItem("en_sd_7", "ck", "ك", "صوت «ك» /k/", "حرفين في آخر الكلمة", "duck", "بطة", "🦆"),
                        sItem("en_sd_8", "ng", "نغ", "صوت /ŋ/ من الأنف", "زي «نغ» في آخر الكلمة", "ring", "خاتم", "💍")
                    )
                )
            )
        ),
        CourseUnit(
            id = "en_u_greetings",
            titleAr = "التحيات والتعارف",
            titleEn = "Greetings",
            emoji = "👋",
            lessons = listOf(
                Lesson(
                    id = "en_greetings",
                    titleAr = "التحيات والتعارف",
                    titleEn = "Greetings",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("en_g_1", "hello", "هَلُو", "مرحبًا", "Hello! How are you?", "مرحبًا! كيف حالك؟", "👋"),
                        wItem("en_g_2", "good morning", "جُود مورنينج", "صباح الخير", "Good morning, my friend.", "صباح الخير يا صديقي.", "🌅"),
                        wItem("en_g_3", "good evening", "جُود إيفنينج", "مساء الخير", "Good evening, everyone.", "مساء الخير للجميع.", "🌆"),
                        wItem("en_g_4", "goodbye", "جُود باي", "وداعًا / إلى اللقاء", "Goodbye, see you tomorrow.", "إلى اللقاء، أراك غدًا.", "👋"),
                        wItem("en_g_5", "please", "پليز", "من فضلك", "Please help me.", "من فضلك ساعدني.", "🙏"),
                        wItem("en_g_6", "thank you", "ثانك يو", "شكرًا لك", "Thank you very much.", "شكرًا جزيلًا.", "😊"),
                        wItem("en_g_7", "sorry", "سوري", "آسف", "I am sorry, my mistake.", "أنا آسف، خطئي.", "😔"),
                        wItem("en_g_8", "yes", "يِس", "نعم", "Yes, I understand.", "نعم، أنا أفهم.", "✅"),
                        wItem("en_g_9", "no", "نَو", "لا", "No, thank you.", "لا، شكرًا.", "❌"),
                        wItem("en_g_10", "excuse me", "إكسكيوز مي", "عفوًا / لو سمحت", "Excuse me, where is the station?", "عفوًا، أين المحطة؟", "🙋")
                    )
                )
            )
        ),
        CourseUnit(
            id = "en_u_numbers",
            titleAr = "الأرقام",
            titleEn = "Numbers",
            emoji = "🔢",
            lessons = listOf(
                Lesson(
                    id = "en_numbers",
                    titleAr = "الأرقام من 1 إلى 10",
                    titleEn = "Numbers 1-10",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("en_n_1", "one", "وَن", "واحد", "I have one brother.", "عندي أخ واحد.", "1️⃣"),
                        wItem("en_n_2", "two", "تو", "اثنان", "Two cups of tea, please.", "كوبان من الشاي من فضلك.", "2️⃣"),
                        wItem("en_n_3", "three", "ثري", "ثلاثة", "She has three cats.", "عندها ثلاث قطط.", "3️⃣"),
                        wItem("en_n_4", "four", "فور", "أربعة", "There are four chairs.", "هناك أربعة كراسي.", "4️⃣"),
                        wItem("en_n_5", "five", "فايف", "خمسة", "I wake up at five.", "أستيقظ في الخامسة.", "5️⃣"),
                        wItem("en_n_6", "six", "سيكس", "ستة", "My son is six years old.", "ابني عمره ست سنوات.", "6️⃣"),
                        wItem("en_n_7", "seven", "سيفن", "سبعة", "A week has seven days.", "الأسبوع فيه سبعة أيام.", "7️⃣"),
                        wItem("en_n_8", "eight", "إيت", "ثمانية", "The class starts at eight.", "الحصة تبدأ في الثامنة.", "8️⃣"),
                        wItem("en_n_9", "nine", "ناين", "تسعة", "Nine students are here.", "تسعة طلاب هنا.", "9️⃣"),
                        wItem("en_n_10", "ten", "تِن", "عشرة", "I have ten fingers.", "عندي عشرة أصابع.", "🔟")
                    )
                )
            )
        ),
        CourseUnit(
            id = "en_u_family",
            titleAr = "العائلة",
            titleEn = "Family",
            emoji = "👨‍👩‍👧‍👦",
            lessons = listOf(
                Lesson(
                    id = "en_family",
                    titleAr = "أفراد العائلة",
                    titleEn = "Family Members",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("en_f_1", "mother", "مَذر", "الأم", "My mother is kind.", "أمي طيبة.", "👩"),
                        wItem("en_f_2", "father", "فاذر", "الأب", "My father works hard.", "أبي يعمل بجد.", "👨"),
                        wItem("en_f_3", "brother", "برَذر", "الأخ", "My brother is tall.", "أخي طويل.", "👦"),
                        wItem("en_f_4", "sister", "سيستر", "الأخت", "My sister likes reading.", "أختي تحب القراءة.", "👧"),
                        wItem("en_f_5", "son", "سَن", "الابن", "Their son is smart.", "ابنهم ذكي.", "👶"),
                        wItem("en_f_6", "daughter", "دوتَر", "الابنة", "My daughter loves music.", "ابنتي تحب الموسيقى.", "👧"),
                        wItem("en_f_7", "grandmother", "جراندمَذر", "الجدة", "My grandmother makes delicious food.", "جدتي تطبخ أكلًا لذيذًا.", "👵"),
                        wItem("en_f_8", "grandfather", "جراندفاذر", "الجد", "My grandfather tells stories.", "جدي يحكي قصصًا.", "👴"),
                        wItem("en_f_9", "family", "فاميلي", "العائلة", "I love my family.", "أحب عائلتي.", "👨‍👩‍👧‍👦"),
                        wItem("en_f_10", "friend", "فريند", "الصديق", "He is my best friend.", "هو أفضل صديق لي.", "🧑‍🤝‍🧑")
                    )
                )
            )
        ),
        CourseUnit(
            id = "en_u_food",
            titleAr = "الطعام والشراب",
            titleEn = "Food & Drink",
            emoji = "🍽️",
            lessons = listOf(
                Lesson(
                    id = "en_food",
                    titleAr = "الطعام والشراب",
                    titleEn = "Food & Drink",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("en_fd_1", "water", "ووتر", "الماء", "I drink water every day.", "أشرب الماء كل يوم.", "💧"),
                        wItem("en_fd_2", "bread", "برِد", "الخبز", "We eat bread for breakfast.", "نأكل الخبز في الفطار.", "🍞"),
                        wItem("en_fd_3", "milk", "مِلك", "اللبن / الحليب", "The baby drinks milk.", "الطفل يشرب الحليب.", "🥛"),
                        wItem("en_fd_4", "rice", "رايس", "الأرز", "I like rice with chicken.", "أحب الأرز بالفراخ.", "🍚"),
                        wItem("en_fd_5", "chicken", "تشيكن", "الفراخ / الدجاج", "We cooked chicken for dinner.", "طبخنا فراخ للعشاء.", "🍗"),
                        wItem("en_fd_6", "apple", "آپل", "التفاحة", "Eating an apple a day is healthy.", "أكل تفاحة يوميًا صحي.", "🍎"),
                        wItem("en_fd_7", "tea", "تي", "الشاي", "Would you like some tea?", "تحب شاي؟", "🍵"),
                        wItem("en_fd_8", "coffee", "كوفي", "القهوة", "He drinks coffee in the morning.", "هو يشرب القهوة في الصباح.", "☕"),
                        wItem("en_fd_9", "egg", "إج", "البيضة", "I eat an egg for breakfast.", "آكل بيضة في الفطار.", "🥚"),
                        wItem("en_fd_10", "cheese", "تشيز", "الجبنة", "This cheese is delicious.", "هذه الجبنة لذيذة.", "🧀")
                    )
                )
            )
        ),
        CourseUnit(
            id = "en_u_colors",
            titleAr = "الألوان",
            titleEn = "Colors",
            emoji = "🎨",
            lessons = listOf(
                Lesson(
                    id = "en_colors",
                    titleAr = "الألوان الأساسية",
                    titleEn = "Colors",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("en_c_1", "red", "رِد", "الأحمر", "The apple is red.", "التفاحة حمراء.", "🔴"),
                        wItem("en_c_2", "blue", "بلو", "الأزرق", "The sky is blue.", "السماء زرقاء.", "🔵"),
                        wItem("en_c_3", "green", "جرين", "الأخضر", "The grass is green.", "العشب أخضر.", "🟢"),
                        wItem("en_c_4", "yellow", "يِلُو", "الأصفر", "The sun is yellow.", "الشمس صفراء.", "🟡"),
                        wItem("en_c_5", "black", "بلاك", "الأسود", "My cat is black.", "قطتي سوداء.", "⚫"),
                        wItem("en_c_6", "white", "وايت", "الأبيض", "Snow is white.", "الثلج أبيض.", "⚪"),
                        wItem("en_c_7", "orange", "أورانج", "البرتقالي", "I like the orange color.", "أحب اللون البرتقالي.", "🟠"),
                        wItem("en_c_8", "purple", "پِرپل", "البنفسجي", "She wore a purple dress.", "لبست فستانًا بنفسجيًا.", "🟣"),
                        wItem("en_c_9", "brown", "براون", "البني", "The bear is brown.", "الدب بني.", "🟤"),
                        wItem("en_c_10", "pink", "پينك", "الوردي", "Her bag is pink.", "شنطتها وردية.", "🌸")
                    )
                )
            )
        ),
        CourseUnit(
            id = "en_u_verbs",
            titleAr = "أفعال شائعة",
            titleEn = "Common Verbs",
            emoji = "🏃",
            lessons = listOf(
                Lesson(
                    id = "en_verbs",
                    titleAr = "أفعال شائعة",
                    titleEn = "Common Verbs",
                    kind = LessonKind.WORDS,
                    items = listOf(
                        wItem("en_v_1", "eat", "إيت", "يأكل", "We eat lunch at noon.", "نأكل الغداء وقت الظهر.", "🍽️"),
                        wItem("en_v_2", "drink", "درينك", "يشرب", "I drink tea every evening.", "أشرب الشاي كل مساء.", "🥤"),
                        wItem("en_v_3", "go", "جو", "يذهب", "I go to work by bus.", "أذهب إلى العمل بالباص.", "🚶"),
                        wItem("en_v_4", "come", "كَم", "يأتي", "Please come here.", "من فضلك تعال هنا.", "🔜"),
                        wItem("en_v_5", "see", "سي", "يرى", "I see a bird.", "أرى عصفورًا.", "👀"),
                        wItem("en_v_6", "hear", "هير", "يسمع", "Can you hear me?", "هل تسمعني؟", "👂"),
                        wItem("en_v_7", "speak", "سپيك", "يتكلم", "She speaks English well.", "هي تتحدث الإنجليزية جيدًا.", "🗣️"),
                        wItem("en_v_8", "write", "رايت", "يكتب", "I write a letter.", "أكتب رسالة.", "✍️"),
                        wItem("en_v_9", "read", "ريد", "يقرأ", "He reads a book every night.", "هو يقرأ كتابًا كل ليلة.", "📖"),
                        wItem("en_v_10", "sleep", "سليپ", "ينام", "The baby sleeps a lot.", "الطفل ينام كثيرًا.", "😴")
                    )
                )
            )
        )
    )
)
