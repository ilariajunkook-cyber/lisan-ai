@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.content.Curriculum
import com.lisan.ai.data.content.LessonGuide
import com.lisan.ai.data.content.Teacher
import com.lisan.ai.data.model.ItemType
import com.lisan.ai.data.model.Lesson
import com.lisan.ai.data.model.LessonItem
import com.lisan.ai.data.model.LessonKind
import com.lisan.ai.data.model.TargetLanguage
import kotlinx.coroutines.delay

enum class QuizType { MEANING, WORD, LISTEN }

data class QuizQuestion(
    val item: LessonItem,
    val type: QuizType,
    val prompt: String,
    val options: List<String>,
    val correct: String,
    val isReview: Boolean = false
)

private fun makeQuestion(item: LessonItem, pool: List<LessonItem>, type: QuizType, isReview: Boolean): QuizQuestion {
    val others = pool.filter { it.id != item.id }
    return if (type == QuizType.MEANING) {
        val correct = item.meaning
        val distractors = others.map { it.meaning }.filter { it != correct }.distinct().shuffled().take(3)
        QuizQuestion(item, type, item.text, (listOf(correct) + distractors).shuffled(), correct, isReview)
    } else {
        val correct = item.text
        val distractors = others.map { it.text }.filter { it != correct }.distinct().shuffled().take(3)
        QuizQuestion(item, type, item.meaning, (listOf(correct) + distractors).shuffled(), correct, isReview)
    }
}

fun buildQuiz(lesson: Lesson, previous: Lesson? = null): List<QuizQuestion> {
    val pool = lesson.items.filter { it.type != ItemType.SENTENCE }
    if (pool.isEmpty()) return emptyList()
    val picked = pool.shuffled().take(8)
    val types = listOf(QuizType.MEANING, QuizType.WORD, QuizType.LISTEN)
    val main = picked.mapIndexed { index, item ->
        makeQuestion(item, pool, types[index % 3], false)
    }
    val review = mutableListOf<QuizQuestion>()
    if (previous != null) {
        val prevPool = previous.items.filter { it.type != ItemType.SENTENCE }
        if (prevPool.isNotEmpty()) {
            val rItems = prevPool.shuffled().take(2)
            rItems.forEachIndexed { i, item ->
                val type = if (i == 0) QuizType.MEANING else QuizType.WORD
                review.add(makeQuestion(item, prevPool + pool, type, true))
            }
        }
    }
    return main + review
}

@Composable
fun LessonScreen(vm: LisanViewModel, texts: Texts, settings: AppSettings, lessonId: String, onBack: () -> Unit) {
    val lang = TargetLanguage.fromCode(settings.learnLang)
    val lesson = remember(lessonId, lang) { Curriculum.findLesson(lang, lessonId) }
    if (lesson == null) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(texts.appName) },
                    navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.Close, contentDescription = texts.backLabel) } }
                )
            }
        ) { padding ->
            Box(Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) { Text("—") }
        }
        return
    }
    val guide = remember(lang, lesson.id) { LessonGuide.guide(lang, lesson) }
    val previous = remember(lang, lesson.id) { LessonGuide.previousLesson(lang, lesson.id) }
    val quiz = remember(lesson.id) { buildQuiz(lesson, previous) }
    var phase by remember { mutableStateOf(0) }
    var cardIndex by remember { mutableStateOf(0) }
    var qIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var wrongThisQuestion by remember { mutableStateOf(false) }
    var wrongOptions by remember { mutableStateOf(setOf<String>()) }
    var answeredCorrect by remember { mutableStateOf(false) }
    var confetti by remember { mutableStateOf(false) }
    var loadingAudio by remember { mutableStateOf(false) }
    var source by remember { mutableStateOf("") }
    var feedback by remember { mutableStateOf("") }

    fun playText(t: String) {
        vm.speak(t, lang, onSource = { source = it }, onLoading = { loadingAudio = it })
    }

    fun currentPlayText(item: LessonItem): String =
        if (lesson.kind == LessonKind.SOUNDS && !item.example.isNullOrBlank()) item.example else item.text

    LaunchedEffect(confetti) {
        if (confetti) {
            delay(900)
            confetti = false
        }
    }

    LaunchedEffect(phase, qIndex) {
        if (phase == 2 && qIndex < quiz.size && quiz[qIndex].type == QuizType.LISTEN) {
            playText(currentPlayText(quiz[qIndex].item))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(lesson.titleAr, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = {
                        vm.stopSpeaking()
                        onBack()
                    }) { Icon(Icons.Default.Close, contentDescription = texts.backLabel) }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when (phase) {
                0 -> {
                    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
                        Row(verticalAlignment = Alignment.Top) {
                            Box(
                                modifier = Modifier.size(46.dp).background(MaterialTheme.colorScheme.secondaryContainer, CircleShape),
                                contentAlignment = Alignment.Center
                            ) { Text(Teacher.EMOJI, fontSize = 24.sp) }
                            Spacer(Modifier.width(10.dp))
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(Modifier.padding(12.dp)) {
                                    Text(Teacher.name(settings.uiLang), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text(Teacher.lessonIntro(lesson, lang, settings.uiLang), style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("📖 ${texts.lessonDone.take(0)}الشرح", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.weight(1f))
                            Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                                Text("${texts.levelLabel}: ${guide.level}", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(guide.explanationAr, style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(12.dp))
                        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                            Column(Modifier.padding(12.dp)) {
                                Text("📌 قاعدة مبسطة", fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(4.dp))
                                Text(guide.grammarRuleAr, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Card(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp)) {
                                Text("📝 في الدرس ده", fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(4.dp))
                                Text("• ${lesson.items.size} عنصر: مفردات وأمثلة بجمل كاملة\n• تدريب اختياري: اختيار من متعدد + استماع\n• مراجعة سريعة من الدرس السابق: ${if (previous != null) "«${previous.titleAr}»" else "لسه أول درس"}", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        Spacer(Modifier.height(14.dp))
                        Button(
                            onClick = { phase = 1; cardIndex = 0 },
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) { Text("${texts.next} ▶") }
                        Spacer(Modifier.height(10.dp))
                    }
                }
                1 -> {
                    val item = lesson.items[cardIndex]
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${cardIndex + 1} / ${lesson.items.size}", style = MaterialTheme.typography.labelLarge)
                        Text("${texts.levelLabel}: ${guide.level}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    }
                    Spacer(Modifier.height(8.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth().weight(1f).clickable { playText(currentPlayText(item)) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            if (!item.emoji.isNullOrBlank()) Text(item.emoji, fontSize = 56.sp)
                            Spacer(Modifier.height(8.dp))
                            Text(item.text, fontSize = 40.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                            if (item.phonetic.isNotBlank()) {
                                Spacer(Modifier.height(6.dp))
                                Text(item.phonetic, fontSize = 20.sp, color = MaterialTheme.colorScheme.primary)
                            }
                            if (lesson.kind != LessonKind.LETTERS) {
                                Spacer(Modifier.height(10.dp))
                                Text(item.meaning, fontSize = 20.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
                            } else if (item.hint != null) {
                                Spacer(Modifier.height(10.dp))
                                Text(item.hint, fontSize = 16.sp, textAlign = TextAlign.Center)
                            }
                            if (!item.example.isNullOrBlank()) {
                                Spacer(Modifier.height(14.dp))
                                Text("${texts.listen}: ${item.example}", fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
                                if (!item.exampleAr.isNullOrBlank()) Text(item.exampleAr, textAlign = TextAlign.Center)
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(texts.tapToHear, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextButton(onClick = { playText(currentPlayText(item)) }) { Text("🔊 ${texts.listen}") }
                        if (source == "device") Text(texts.voiceSourceDevice, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
                        if (loadingAudio) Text("⏳", modifier = Modifier.padding(start = 6.dp))
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        OutlinedButton(
                            onClick = { if (cardIndex > 0) cardIndex-- },
                            enabled = cardIndex > 0
                        ) { Text(texts.prev) }
                        if (cardIndex < lesson.items.size - 1) {
                            Button(onClick = { cardIndex++ }) { Text(texts.next) }
                        } else {
                            Button(onClick = {
                                if (quiz.isEmpty()) {
                                    vm.completeLesson(lesson.id, lang, 0, 0)
                                    phase = 3
                                } else {
                                    qIndex = 0
                                    score = 0
                                    wrongThisQuestion = false
                                    wrongOptions = emptySet()
                                    answeredCorrect = false
                                    feedback = ""
                                    phase = 2
                                }
                            }) { Text(texts.startQuiz) }
                        }
                    }
                }
                2 -> {
                    val q = quiz[qIndex]
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${if (q.isReview) "🔁 " else ""}${qIndex + 1} / ${quiz.size}", style = MaterialTheme.typography.labelLarge)
                        Text("${texts.scoreLabel}: $score", style = MaterialTheme.typography.labelLarge)
                    }
                    Spacer(Modifier.height(8.dp))
                    when (q.type) {
                        QuizType.MEANING -> {
                            Text(if (q.item.type == ItemType.LETTER) texts.askLetterName else texts.askMeaning, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text(q.prompt, fontSize = 40.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                        }
                        QuizType.WORD -> {
                            Text(texts.askWord, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text(q.prompt, fontSize = 26.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                        }
                        QuizType.LISTEN -> {
                            Text(texts.askListening, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(12.dp))
                            Button(onClick = { playText(currentPlayText(q.item)) }) { Text("🔊 ${texts.listen}") }
                            if (answeredCorrect) {
                                Spacer(Modifier.height(8.dp))
                                Text(q.item.text, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                                Text(q.item.meaning, textAlign = TextAlign.Center)
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Column(Modifier.fillMaxWidth().weight(1f), verticalArrangement = Arrangement.Center) {
                        q.options.forEach { opt ->
                            val isCorrectOpt = opt == q.correct && answeredCorrect
                            val isWrongOpt = wrongOptions.contains(opt)
                            val bg = when {
                                isCorrectOpt -> Color(0xFFB9F6CA)
                                isWrongOpt -> Color(0xFFFFCDD2)
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                            val fg = if (isCorrectOpt || isWrongOpt) Color(0xFF1B1B1B) else MaterialTheme.colorScheme.onSurfaceVariant
                            Card(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).clickable(enabled = !answeredCorrect && !isWrongOpt) {
                                    if (opt == q.correct) {
                                        answeredCorrect = true
                                        if (!wrongThisQuestion) score++
                                        confetti = true
                                        feedback = Teacher.encourage(true, settings.uiLang, qIndex)
                                    } else {
                                        wrongThisQuestion = true
                                        wrongOptions = wrongOptions + opt
                                        feedback = Teacher.encourage(false, settings.uiLang, qIndex)
                                    }
                                },
                                colors = CardDefaults.cardColors(containerColor = bg)
                            ) {
                                Text(
                                    opt,
                                    modifier = Modifier.padding(14.dp).fillMaxWidth(),
                                    fontSize = 20.sp,
                                    color = fg,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                    if (confetti) Text("🎉 ✨ 🎊", fontSize = 28.sp)
                    if (feedback.isNotBlank()) {
                        Text(
                            feedback,
                            color = if (answeredCorrect) Color(0xFF1B8A4B) else MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(6.dp))
                    }
                    if (answeredCorrect) {
                        Button(
                            onClick = {
                                if (qIndex + 1 >= quiz.size) {
                                    vm.completeLesson(lesson.id, lang, score, quiz.size)
                                    phase = 3
                                } else {
                                    qIndex++
                                    wrongThisQuestion = false
                                    wrongOptions = emptySet()
                                    answeredCorrect = false
                                    feedback = ""
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) {
                            Text(if (qIndex + 1 >= quiz.size) texts.finishLesson else texts.nextQuestion)
                        }
                    }
                }
                else -> {
                    val total = quiz.size
                    val mastery = if (total > 0) (score * 100) / total else 100
                    val mastered = mastery >= 60
                    val stars = if (total > 0) ((score * 3 + total - 1) / total).coerceIn(1, 3) else 3
                    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
                        Spacer(Modifier.height(16.dp))
                        Text("🎉", fontSize = 64.sp)
                        Text(Teacher.doneMessage(settings.uiLang), fontSize = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                        Spacer(Modifier.height(8.dp))
                        Text("⭐".repeat(stars), fontSize = 28.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("${texts.scoreLabel}: $score / $total  ($mastery%)", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("🎖️ +${5 + score * 2} ${texts.xpUnit}", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        if (mastered) {
                            Text("✓ ${texts.unlockedLabel}", color = Color(0xFF1B8A4B), fontWeight = FontWeight.Bold)
                        } else {
                            Text("${texts.tryAgain} — لازم 60% عشان الدرس يتسجل كمكتمل", color = MaterialTheme.colorScheme.error, textAlign = TextAlign.Center)
                        }
                        Spacer(Modifier.height(20.dp))
                        Button(
                            onClick = {
                                phase = 0
                                cardIndex = 0
                                qIndex = 0
                                score = 0
                                wrongThisQuestion = false
                                wrongOptions = emptySet()
                                answeredCorrect = false
                                confetti = false
                                feedback = ""
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text(texts.retryLesson) }
                        Spacer(Modifier.height(8.dp))
                        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text(texts.backHome) }
                        Spacer(Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}
