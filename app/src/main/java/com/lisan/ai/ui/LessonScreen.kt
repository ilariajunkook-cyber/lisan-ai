@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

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
import com.lisan.ai.data.curriculum.Curriculum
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
    val correct: String
)

fun buildQuiz(lesson: Lesson): List<QuizQuestion> {
    val pool = lesson.items.filter { it.type != ItemType.SENTENCE }
    if (pool.isEmpty()) return emptyList()
    val picked = pool.shuffled().take(8)
    return picked.mapIndexed { index, item ->
        val type = when (index % 3) {
            0 -> QuizType.MEANING
            1 -> QuizType.WORD
            else -> QuizType.LISTEN
        }
        val others = pool.filter { it.id != item.id }
        if (type == QuizType.MEANING) {
            val correct = item.meaning
            val distractors = others.map { it.meaning }.filter { it != correct }.distinct().shuffled().take(3)
            QuizQuestion(item, type, item.text, (listOf(correct) + distractors).shuffled(), correct)
        } else {
            val correct = item.text
            val distractors = others.map { it.text }.filter { it != correct }.distinct().shuffled().take(3)
            QuizQuestion(item, type, item.meaning, (listOf(correct) + distractors).shuffled(), correct)
        }
    }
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
    val quiz = remember(lesson.id) { buildQuiz(lesson) }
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
        if (phase == 1 && qIndex < quiz.size && quiz[qIndex].type == QuizType.LISTEN) {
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
                    val item = lesson.items[cardIndex]
                    Text("${cardIndex + 1} / ${lesson.items.size}", style = MaterialTheme.typography.labelLarge)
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
                            Text(item.text, fontSize = 44.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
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
                                    phase = 2
                                } else {
                                    phase = 1
                                }
                            }) { Text(texts.startQuiz) }
                        }
                    }
                }
                1 -> {
                    val q = quiz[qIndex]
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${qIndex + 1} / ${quiz.size}", style = MaterialTheme.typography.labelLarge)
                        Text("${texts.scoreLabel}: $score", style = MaterialTheme.typography.labelLarge)
                    }
                    Spacer(Modifier.height(8.dp))
                    when (q.type) {
                        QuizType.MEANING -> {
                            Text(if (q.item.type == ItemType.LETTER) texts.askLetterName else texts.askMeaning, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text(q.prompt, fontSize = 44.sp, fontWeight = FontWeight.Bold)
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
                    Spacer(Modifier.height(16.dp))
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
                                    } else {
                                        wrongThisQuestion = true
                                        wrongOptions = wrongOptions + opt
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
                    if (answeredCorrect) {
                        Text(texts.correct, color = Color(0xFF1B8A4B), fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(6.dp))
                        Button(
                            onClick = {
                                if (qIndex + 1 >= quiz.size) {
                                    vm.completeLesson(lesson.id, lang, score, quiz.size)
                                    phase = 2
                                } else {
                                    qIndex++
                                    wrongThisQuestion = false
                                    wrongOptions = emptySet()
                                    answeredCorrect = false
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) {
                            Text(if (qIndex + 1 >= quiz.size) texts.finishLesson else texts.nextQuestion)
                        }
                    } else if (wrongThisQuestion) {
                        Text(texts.wrong, color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(texts.tryAgain, style = MaterialTheme.typography.bodySmall)
                    }
                }
                else -> {
                    Spacer(Modifier.height(24.dp))
                    Text("🎉", fontSize = 64.sp)
                    Text(texts.lessonDone, fontSize = 22.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(12.dp))
                    Text("${texts.scoreLabel}: $score / ${quiz.size}", fontSize = 20.sp)
                    Spacer(Modifier.height(24.dp))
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
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(texts.retryLesson) }
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text(texts.backHome) }
                }
            }
        }
    }
}
