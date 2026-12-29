@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.content.Curriculum
import com.lisan.ai.data.model.TargetLanguage

@Composable
fun ProgressMapScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    onOpenLesson: (String) -> Unit,
    onBack: () -> Unit
) {
    val lang = TargetLanguage.fromCode(settings.learnLang)
    val course = remember(lang) { Curriculum.course(lang) }
    val progress by vm.progress.collectAsState()
    val progressMap = remember(progress) { progress.associateBy { it.lessonId } }
    val allLessons = remember(lang) { course.units.flatMap { it.lessons } }
    val doneCount = remember(progress, allLessons) { allLessons.count { progressMap[it.id]?.completed == true } }
    val percent = if (allLessons.isEmpty()) 0 else (doneCount * 100) / allLessons.size
    val currentUnit = course.units.firstOrNull { u -> u.lessons.any { progressMap[it.id]?.completed != true } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🗺️ ${texts.progressMapTitle}") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = texts.backLabel) }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("${lang.flag} ${lang.arabicName} · ${lang.nativeName}", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(texts.progressPercentLabel, modifier = Modifier.weight(1f))
                            Text("$percent%  ($doneCount / ${allLessons.size})", fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { percent / 100f },
                            modifier = Modifier.fillMaxWidth().height(10.dp)
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(texts.progressMapSubtitle, style = MaterialTheme.typography.bodySmall)
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
            course.units.forEach { unit ->
                val unitDone = unit.lessons.all { progressMap[it.id]?.completed == true }
                val isCurrentUnit = currentUnit?.id == unit.id
                item(key = "mh_${unit.id}") {
                    Row(Modifier.padding(top = 10.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(unit.emoji, fontSize = 24.sp)
                        Spacer(Modifier.width(8.dp))
                        Column(Modifier.weight(1f)) {
                            Text(unit.titleAr, fontWeight = FontWeight.Bold)
                            Text(unit.titleEn, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.outline)
                        }
                        when {
                            unitDone -> Text("⭐ ✓", fontSize = 16.sp)
                            isCurrentUnit -> Text("▶ ${texts.learningNow}", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
                            else -> Text("🔒", fontSize = 14.sp)
                        }
                    }
                }
                itemsIndexed(unit.lessons, key = { _, lesson -> lesson.id }) { li, lesson ->
                    val lp = progressMap[lesson.id]
                    val done = lp?.completed == true
                    val firstIncomplete = unit.lessons.firstOrNull { progressMap[it.id]?.completed != true }
                    val current = !done && lesson.id == firstIncomplete?.id && isCurrentUnit
                    val nodeColor = when {
                        done -> Color(0xFF2E7D32)
                        current -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                    val nodeText = when {
                        done -> "✓"
                        current -> "▶"
                        else -> "•"
                    }
                    val nodeTextColor = when {
                        done -> Color.White
                        current -> MaterialTheme.colorScheme.onPrimary
                        else -> MaterialTheme.colorScheme.outline
                    }
                    val isLast = li == unit.lessons.size - 1
                    val stars = if (done && lp != null && lp.totalQuestions > 0) {
                        ((lp.bestScore * 3 + lp.totalQuestions - 1) / lp.totalQuestions).coerceIn(1, 3)
                    } else 0
                    Row(
                        modifier = Modifier.fillMaxWidth().clickable { onOpenLesson(lesson.id) },
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(52.dp)) {
                            val nodeMod = if (current) {
                                Modifier.size(42.dp).background(nodeColor, CircleShape).border(3.dp, MaterialTheme.colorScheme.secondary, CircleShape)
                            } else {
                                Modifier.size(42.dp).background(nodeColor, CircleShape)
                            }
                            Box(modifier = nodeMod, contentAlignment = Alignment.Center) {
                                Text(nodeText, color = nodeTextColor, fontWeight = FontWeight.Bold)
                            }
                            if (!isLast) {
                                Box(
                                    Modifier.width(4.dp).height(24.dp)
                                        .background(if (done) Color(0xFF2E7D32) else MaterialTheme.colorScheme.outlineVariant)
                                )
                            }
                        }
                        Spacer(Modifier.width(10.dp))
                        Card(
                            modifier = Modifier.weight(1f).padding(bottom = 0.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (current) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        lesson.titleAr,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (!done && !current) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.onSurface
                                    )
                                    if (done && lp != null) {
                                        Text(
                                            "${texts.bestLabel}: ${lp.bestScore} / ${lp.totalQuestions}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.outline
                                        )
                                    }
                                }
                                if (stars > 0) Text("⭐".repeat(stars), fontSize = 14.sp)
                            }
                        }
                    }
                }
                item(key = "ms_${unit.id}") { Spacer(Modifier.height(10.dp)) }
            }
        }
    }
}
