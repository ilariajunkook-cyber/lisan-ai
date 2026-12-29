@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.content.Badges
import com.lisan.ai.data.content.Curriculum
import com.lisan.ai.data.content.Teacher
import com.lisan.ai.data.content.Xp
import com.lisan.ai.data.model.LessonKind
import com.lisan.ai.data.model.TargetLanguage

fun placementLevelLabel(texts: Texts, unitIndex: Int): String = when {
    unitIndex <= 0 -> texts.levelBeginner
    unitIndex <= 3 -> texts.levelBasic
    unitIndex <= 5 -> texts.levelIntermediate
    else -> texts.levelAdvanced
}

@Composable
fun HomeScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    onOpenLesson: (String) -> Unit,
    onChangeLang: () -> Unit,
    onOpenTutor: () -> Unit,
    onOpenWords: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenAchievements: () -> Unit,
    onOpenProfiles: () -> Unit,
    onOpenPlacement: () -> Unit,
    onOpenCall: () -> Unit,
    onOpenMap: () -> Unit
) {
    val lang = TargetLanguage.fromCode(settings.learnLang)
    val course = remember(lang) { Curriculum.course(lang) }
    val progress by vm.progress.collectAsState()
    val activity by vm.activityDays.collectAsState()
    val savedWords by vm.savedWords.collectAsState()
    val profile by vm.activeProfile.collectAsState()
    val achievements by vm.achievements.collectAsState()
    val progressMap = remember(progress) { progress.associateBy { it.lessonId } }
    val streak = remember(activity) { vm.computeStreak(activity.map { it.day }) }
    val completedCount = remember(progress, lang) { progress.count { it.languageCode == lang.code && it.completed } }
    val wordsCount = remember(savedWords, lang) { savedWords.count { it.languageCode == lang.code } }
    val xp = profile?.xp ?: 0
    val level = Xp.levelOf(xp)
    val placementRaw = settings.placements[lang.code]
    val placementUnit = remember(placementRaw) { placementRaw?.split("|")?.firstOrNull()?.toIntOrNull() }

    Scaffold(
        topBar = { TopAppBar(title = { Text(texts.appName, fontWeight = FontWeight.Bold) }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Text(
                        texts.freeBanner,
                        modifier = Modifier.padding(14.dp).fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(12.dp))
            }
            item {
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Column(Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(48.dp).background(MaterialTheme.colorScheme.surface, CircleShape),
                                contentAlignment = Alignment.Center
                            ) { Text(Teacher.EMOJI, fontSize = 26.sp) }
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text(Teacher.name(settings.uiLang), fontWeight = FontWeight.Bold)
                                Text(texts.teacherTag, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                            Button(onClick = onOpenCall) { Text("📞 ${texts.talkToTeacher}", fontSize = 12.sp) }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(Teacher.homeGreeting(lang, settings.uiLang), style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
            item {
                Card(Modifier.fillMaxWidth().clickable { onOpenProfiles() }) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(52.dp).background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                            contentAlignment = Alignment.Center
                        ) { Text(profile?.emoji ?: "😀", fontSize = 28.sp) }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(profile?.name ?: "", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                            Text("${texts.levelLabel} $level · $xp ${texts.xpUnit}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { Xp.progress(xp) },
                                modifier = Modifier.fillMaxWidth().height(8.dp)
                            )
                            Text(
                                "${Xp.xpIntoLevel(xp)} / ${Xp.PER_LEVEL} ${texts.xpUnit}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.outline
                            )
                        }
                        Text("›", fontSize = 22.sp)
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
            item {
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(lang.flag, fontSize = 36.sp)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(texts.learningNow, style = MaterialTheme.typography.labelMedium)
                            Text("${lang.arabicName} · ${lang.nativeName}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        TextButton(onClick = onChangeLang) { Text(texts.changeLanguage) }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
            item {
                if (placementUnit == null) {
                    Card(Modifier.fillMaxWidth()) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("🎯", fontSize = 30.sp)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(texts.placementTitle, fontWeight = FontWeight.Bold)
                                Text(texts.placementSubtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                            }
                            Button(onClick = onOpenPlacement) { Text(texts.placementNoTest) }
                        }
                    }
                } else {
                    val recommendedUnit = course.units.getOrNull(placementUnit.coerceIn(0, (course.units.size - 1).coerceAtLeast(0)))
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("🎯", fontSize = 26.sp)
                                Spacer(Modifier.width(10.dp))
                                Text("${texts.placementRecLabel}: ${placementLevelLabel(texts, placementUnit)}", fontWeight = FontWeight.Bold)
                            }
                            if (recommendedUnit != null) {
                                Spacer(Modifier.height(4.dp))
                                Text("${recommendedUnit.emoji} ${recommendedUnit.titleAr}", style = MaterialTheme.typography.bodyMedium)
                                Spacer(Modifier.height(8.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Button(onClick = {
                                        val firstLesson = recommendedUnit.lessons.firstOrNull()
                                        if (firstLesson != null) onOpenLesson(firstLesson.id) else onOpenPlacement()
                                    }) { Text(texts.placementStartHere) }
                                    Spacer(Modifier.width(8.dp))
                                    TextButton(onClick = onOpenPlacement) { Text(texts.placementRetake, fontSize = 12.sp) }
                                }
                            } else {
                                Spacer(Modifier.height(8.dp))
                                Button(onClick = onOpenPlacement) { Text(texts.placementRetake) }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
            item {
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Column(Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🔥", fontSize = 32.sp)
                            Spacer(Modifier.width(10.dp))
                            Text(
                                if (streak > 0) "$streak ${texts.streakLabel}" else texts.streakZero,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Text("$completedCount / ${Curriculum.totalLessons(lang)} ${texts.lessonsCompletedLabel}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
            item {
                QuickCard("🗺️", texts.progressMapTitle, texts.progressMapSubtitle, onOpenMap)
                Spacer(Modifier.height(8.dp))
                QuickCard("🧑‍🏫", texts.tutorTitle, texts.tutorIntro, onOpenTutor)
                Spacer(Modifier.height(8.dp))
                QuickCard("🏅", texts.achievementsTitle, "${achievements.size} / ${Badges.all.size} ${texts.unlockedLabel}", onOpenAchievements)
                Spacer(Modifier.height(8.dp))
                QuickCard("⭐", texts.myWordsTitle, "$wordsCount", onOpenWords)
                Spacer(Modifier.height(8.dp))
                QuickCard("ℹ️", texts.aboutTitle, texts.versionLine, onOpenAbout)
                Spacer(Modifier.height(20.dp))
            }
            course.units.forEach { unit ->
                item(key = "unit_${unit.id}") {
                    Row(Modifier.padding(top = 8.dp, bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(unit.emoji, fontSize = 26.sp)
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(unit.titleAr, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(unit.titleEn, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.outline)
                        }
                    }
                }
                items(unit.lessons, key = { it.id }) { lesson ->
                    val lp = progressMap[lesson.id]
                    val kindEmoji = when (lesson.kind) {
                        LessonKind.LETTERS -> "🔤"
                        LessonKind.SOUNDS -> "🔊"
                        LessonKind.WORDS -> "📚"
                    }
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { onOpenLesson(lesson.id) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(kindEmoji, fontSize = 24.sp)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(lesson.titleAr, fontWeight = FontWeight.SemiBold)
                                Text(
                                    if (lp != null && lp.completed) "${texts.bestLabel}: ${lp.bestScore} / ${lp.totalQuestions}"
                                    else "${lesson.items.size} • ${texts.notDoneLabel}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.outline
                                )
                            }
                            Text(if (lp != null && lp.completed) "✅" else "▶️", fontSize = 22.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickCard(emoji: String, title: String, subtitle: String, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(emoji, fontSize = 26.sp)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
            }
            Text("›", fontSize = 22.sp)
        }
    }
}
