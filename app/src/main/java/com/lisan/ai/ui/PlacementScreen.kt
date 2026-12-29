@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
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
import com.lisan.ai.data.content.Phrases
import com.lisan.ai.data.content.Placement
import com.lisan.ai.data.content.Teacher
import com.lisan.ai.data.model.TargetLanguage

@Composable
fun PlacementScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    onBack: () -> Unit,
    onFinish: () -> Unit
) {
    val lang = TargetLanguage.fromCode(settings.learnLang)
    val questions = remember(lang) { Placement.questions(lang) }
    var mode by remember { mutableStateOf(0) }
    var qIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var selected by remember { mutableStateOf<String?>(null) }
    var resultUnit by remember { mutableStateOf(0) }
    var resultScore by remember { mutableStateOf(0) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("🎯 ${texts.placementTitle}") }) }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("${Teacher.EMOJI} ${Teacher.name(settings.uiLang)} · ${lang.flag} ${lang.arabicName}", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                Text(
                    Phrases.greeting(),
                    modifier = Modifier.padding(12.dp),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(Modifier.height(14.dp))

            when (mode) {
                0 -> {
                    Text(texts.placementChooseTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text(texts.placementSubtitle, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(16.dp))
                    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                        Column(Modifier.padding(16.dp)) {
                            Text("🌱 ${texts.startFromZero}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(4.dp))
                            Text(texts.startFromZeroDesc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                            Spacer(Modifier.height(10.dp))
                            Button(
                                onClick = {
                                    vm.setPlacement(lang.code, 0, 0, 0)
                                    onFinish()
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text(texts.startFromZero) }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                        Column(Modifier.padding(16.dp)) {
                            Text("🎯 ${texts.takePlacement}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(4.dp))
                            Text(texts.takePlacementDesc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                            Spacer(Modifier.height(10.dp))
                            OutlinedButton(
                                onClick = {
                                    mode = 1
                                    qIndex = 0
                                    score = 0
                                    selected = null
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text(texts.takePlacement) }
                        }
                    }
                }
                1 -> {
                    val q = questions[qIndex]
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${qIndex + 1} / ${questions.size}", style = MaterialTheme.typography.labelLarge)
                        Text("${texts.placementScoreText}: $score", style = MaterialTheme.typography.labelLarge)
                    }
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { (qIndex + 1).toFloat() / questions.size.toFloat() },
                        modifier = Modifier.fillMaxWidth().height(8.dp)
                    )
                    Spacer(Modifier.height(20.dp))
                    Text(q.prompt, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(18.dp))
                    q.options.forEach { opt ->
                        val answered = selected != null
                        val isCorrectOpt = answered && opt == q.correct
                        val isWrongOpt = answered && opt == selected && opt != q.correct
                        val bg = when {
                            isCorrectOpt -> Color(0xFFB9F6CA)
                            isWrongOpt -> Color(0xFFFFCDD2)
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        val fg = if (isCorrectOpt || isWrongOpt) Color(0xFF1B1B1B) else MaterialTheme.colorScheme.onSurfaceVariant
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).clickable(enabled = !answered) {
                                selected = opt
                                if (opt == q.correct) score++
                            },
                            colors = CardDefaults.cardColors(containerColor = bg)
                        ) {
                            Text(opt, modifier = Modifier.padding(14.dp).fillMaxWidth(), fontSize = 18.sp, color = fg, textAlign = TextAlign.Center)
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    if (selected != null) {
                        val wasCorrect = selected == q.correct
                        Text(
                            if (wasCorrect) Phrases.correct() else "${Phrases.wrong()}\n${q.correct}",
                            color = if (wasCorrect) Color(0xFF1B8A4B) else MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(8.dp))
                        Button(
                            onClick = {
                                if (qIndex + 1 >= questions.size) {
                                    val unit = Placement.recommendedUnit(score)
                                    resultUnit = unit
                                    resultScore = score
                                    vm.setPlacement(lang.code, unit, score, questions.size)
                                    mode = 2
                                } else {
                                    qIndex++
                                    selected = null
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) {
                            Text(if (qIndex + 1 >= questions.size) texts.placementResultTitle else texts.placementNext)
                        }
                    }
                }
                else -> {
                    val unit = Curriculum.course(lang).units.getOrNull(resultUnit.coerceIn(0, (Curriculum.course(lang).units.size - 1).coerceAtLeast(0)))
                    Text("🎯 ${texts.placementResultTitle}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                        Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(texts.placementScoreText, style = MaterialTheme.typography.labelLarge)
                            Text("$resultScore / ${questions.size}", fontSize = 30.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text(placementLevelLabel(texts, resultUnit), fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            if (unit != null) {
                                Spacer(Modifier.height(6.dp))
                                Text("${unit.emoji} ${unit.titleAr}", style = MaterialTheme.typography.titleMedium)
                            }
                            Spacer(Modifier.height(10.dp))
                            Text(Phrases.correct(), fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(Teacher.doneMessage(settings.uiLang), textAlign = TextAlign.Center)
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = onFinish, modifier = Modifier.fillMaxWidth().height(50.dp)) { Text(texts.placementStartHere) }
                    Spacer(Modifier.height(8.dp))
                    TextButton(onClick = {
                        mode = 1
                        qIndex = 0
                        score = 0
                        selected = null
                    }) { Text(texts.placementRetake) }
                }
            }
            if (mode != 2) {
                Spacer(Modifier.height(16.dp))
                TextButton(onClick = onBack) { Text(texts.cancel) }
            }
        }
    }
}
