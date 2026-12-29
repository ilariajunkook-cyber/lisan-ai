@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.lisan.ai.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.SpeechHelper
import com.lisan.ai.data.content.LibraryContent
import com.lisan.ai.data.content.Scenario
import com.lisan.ai.data.content.ScenarioContent
import com.lisan.ai.data.model.TargetLanguage
import kotlin.math.abs

@Composable
fun SpeedSelector(vm: LisanViewModel) {
    val speed by vm.speechSpeed.collectAsState()
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("سرعة الكلام:", style = MaterialTheme.typography.labelMedium)
        listOf(0.75f to "بطيء", 1f to "عادي", 1.25f to "سريع").forEach { (s, label) ->
            FilterChip(
                selected = abs(speed - s) < 0.01f,
                onClick = { vm.setSpeechSpeed(s) },
                label = { Text(label, fontSize = 12.sp) }
            )
        }
    }
}

@Composable
fun ScenarioScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    onOpenCharacterCalls: () -> Unit
) {
    val lang = TargetLanguage.fromCode(settings.learnLang)
    var active by remember { mutableStateOf<Scenario?>(null) }

    val current = active
    if (current == null) {
        Scaffold(
            topBar = { TopAppBar(title = { Text("🤝 مواقف حقيقية") }) }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.padding(padding).fillMaxSize(),
                contentPadding = PaddingValues(16.dp)
            ) {
                item {
                    Text("محادثات صوتية بشخصيات حسب موقف حقيقي — اختر الموقف وابدأ الكلام", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "المستويات: A1 و A2 و B1 حسب مقياس الإطار الأوروبي (CEFR) — المستويين C1 و C2 لسه مش متوفرين بصدق",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.outline
                    )
                    Spacer(Modifier.height(6.dp))
                    Text("${lang.flag} ${lang.arabicName} · ${lang.nativeName}", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    SpeedSelector(vm)
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(onClick = onOpenCharacterCalls, modifier = Modifier.fillMaxWidth()) {
                        Text("☎️ مكالمة مع الشخصيات والمعلّم")
                    }
                    Spacer(Modifier.height(10.dp))
                }
                items(ScenarioContent.scenarios, key = { it.id }) { s ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).clickable { active = s }
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(s.emoji, fontSize = 30.sp)
                                Spacer(Modifier.width(10.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(s.titleAr, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                    Text("الهدف: ${s.goalAr}", style = MaterialTheme.typography.bodySmall)
                                }
                                Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                                    Text(s.level, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(s.npcEmoji, fontSize = 18.sp)
                                Spacer(Modifier.width(6.dp))
                                Text("الشخصية: ${s.npcName}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.weight(1f))
                                Button(onClick = { active = s }) { Text("ابدأ المحادثة") }
                            }
                        }
                    }
                }
            }
        }
    } else {
        ScenarioCall(vm, texts, settings, lang, current, onBack = { active = null })
    }
}

@Composable
private fun ScenarioCall(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    lang: TargetLanguage,
    scenario: Scenario,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val speech = remember { SpeechHelper(context) }
    val npc = remember(scenario.id, lang) { ScenarioContent.npcCharacter(scenario, lang) }
    val turns = remember { mutableStateListOf<Pair<String, String>>() }
    var suggestions by remember { mutableStateOf(listOf<String>()) }
    var status by remember { mutableStateOf("المكالمة شغالة") }
    var busy by remember { mutableStateOf(false) }
    var listening by remember { mutableStateOf(false) }
    var report by remember { mutableStateOf<String?>(null) }
    var reportLoading by remember { mutableStateOf(false) }
    val savedNow = remember { mutableStateListOf<String>() }
    var selectedWord by remember { mutableStateOf<String?>(null) }
    var selectedMeaning by remember { mutableStateOf<String?>(null) }
    val chatReady = settings.chatProvider != "none" && settings.chatBaseUrl.isNotBlank() && settings.chatModel.isNotBlank()

    fun speakNpc(text: String) {
        status = "يتكلم..."
        vm.speak(text, lang, onDone = { if (!listening && !busy) status = texts.tapToTalk })
    }

    fun startScene() {
        if (!chatReady) {
            turns.add("npc" to scenario.opening(lang))
            status = texts.noChatConfigured
            speakNpc(scenario.opening(lang))
            return
        }
        busy = true
        status = "يفكر..."
        vm.scenarioOpening(scenario, npc, lang) { line, sugg ->
            busy = false
            val opening = if (line.isBlank()) scenario.opening(lang) else line
            turns.add("npc" to opening)
            suggestions = sugg
            speakNpc(opening)
        }
    }

    fun sendText(text: String) {
        turns.add("user" to text)
        busy = true
        status = "يفكر..."
        val history = turns.toList()
        vm.scenarioTurn(scenario, npc, lang, history) { reply, sugg ->
            busy = false
            if (reply.isBlank()) {
                status = texts.callError
            } else {
                turns.add("npc" to reply)
                suggestions = sugg
                speakNpc(reply)
            }
        }
    }

    fun startListening() {
        listening = true
        status = texts.listeningStatus
        speech.start(
            lang.localeTag,
            onResult = { txt ->
                listening = false
                if (txt.isNotBlank()) sendText(txt) else status = texts.speechError
            },
            onError = {
                listening = false
                status = texts.speechError
            }
        )
    }

    val permLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) startListening() else status = texts.micDenied
    }

    LaunchedEffect(scenario.id) { startScene() }

    DisposableEffect(Unit) {
        onDispose {
            speech.stop()
            vm.stopSpeaking()
        }
    }

    fun finishCall() {
        speech.stop()
        vm.stopSpeaking()
        val transcript = turns.joinToString("\n") { (r, t) -> if (r == "user") "Learner: $t" else "${npc.name}: $t" }
        if (transcript.isBlank()) {
            onBack()
            return
        }
        reportLoading = true
        report = ""
        vm.scenarioReport(scenario, lang, transcript) { text ->
            reportLoading = false
            report = text
        }
    }

    fun tapWord(raw: String) {
        val w = LibraryContent.normalizeWord(raw)
        if (w.isEmpty()) return
        selectedWord = w
        selectedMeaning = null
        vm.translateWord(raw, lang) { meaning ->
            selectedMeaning = meaning
            if (meaning != null && !savedNow.contains(w)) savedNow.add(w)
        }
    }

    if (report != null) {
        val raw = report ?: ""
        val fluency = Regex("FLUENCY:\\s*(\\d+(?:\\.\\d+)?)").find(raw)?.groupValues?.get(1)
        val vocab = Regex("VOCAB:\\s*(\\d+(?:\\.\\d+)?)").find(raw)?.groupValues?.get(1)
        val wordsLine = Regex("WORDS:\\s*(.+)").find(raw)?.groupValues?.get(1)?.trim().orEmpty()
        val tipsLine = Regex("TIPS:\\s*([\\s\\S]+)").find(raw)?.groupValues?.get(1)?.trim().orEmpty()
        Scaffold(
            topBar = { TopAppBar(title = { Text("📋 تقرير المكالمة") }) }
        ) { padding ->
            Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
                if (reportLoading) {
                    Text("جاري تجهيز التقرير...")
                    Spacer(Modifier.height(8.dp))
                    CircularProgressIndicator()
                } else {
                    Text("${scenario.emoji} ${scenario.titleAr} — ${scenario.level}", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                        Column(Modifier.padding(12.dp)) {
                            Text("Fluency: ${fluency ?: "—"} / 10", fontWeight = FontWeight.Bold)
                            Text("Vocabulary: ${vocab ?: "—"} / 10", fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(4.dp))
                            Text("تقدير تقريبي من مزود النص", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Text("كلمات جديدة", fontWeight = FontWeight.Bold)
                    val wordsList = wordsLine.split(",", "،").map { it.trim() }.filter { it.isNotEmpty() }
                    if (wordsList.isEmpty() && savedNow.isEmpty()) Text("—")
                    wordsList.forEach { Text("• $it") }
                    if (savedNow.isNotEmpty()) {
                        Text("اتحفظت في كلماتي: ${savedNow.joinToString(", ")}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    }
                    if (tipsLine.isNotEmpty()) {
                        Spacer(Modifier.height(10.dp))
                        Text("اقتراحات تحسين", fontWeight = FontWeight.Bold)
                        tipsLine.split("|").map { it.trim() }.filter { it.isNotEmpty() }.forEach { Text("• $it") }
                    }
                    if (fluency == null && vocab == null && raw.isNotBlank()) {
                        Spacer(Modifier.height(8.dp))
                        Text(raw, style = MaterialTheme.typography.bodySmall)
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("المحادثة", fontWeight = FontWeight.Bold)
                    turns.forEach { (r, t) ->
                        Text(
                            if (r == "user") "${texts.youShort}: $t" else "${npc.name}: $t",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("رجوع للمواقف") }
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            report = null
                            reportLoading = false
                            turns.clear()
                            suggestions = emptyList()
                            savedNow.clear()
                            selectedWord = null
                            selectedMeaning = null
                            startScene()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("🔄 مكالمة تانية") }
                    Spacer(Modifier.height(16.dp))
                }
            }
        }
        return
    }

    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(46.dp).background(Color(npc.color), CircleShape),
                contentAlignment = Alignment.Center
            ) { Text(npc.emoji, fontSize = 26.sp) }
            Spacer(Modifier.width(8.dp))
            Column(Modifier.weight(1f)) {
                Text(npc.name, fontWeight = FontWeight.Bold)
                Text("${scenario.emoji} ${scenario.titleAr} · ${scenario.level}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            TextButton(onClick = { finishCall() }) { Text("📊 تقرير", fontSize = 12.sp) }
        }
        Spacer(Modifier.height(4.dp))
        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
            Text("🎯 الهدف: ${scenario.goalAr}", modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall)
        }
        Spacer(Modifier.height(4.dp))
        SpeedSelector(vm)
        Spacer(Modifier.height(4.dp))
        Card(Modifier.weight(1f).fillMaxWidth()) {
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(10.dp)) {
                turns.forEach { (r, t) ->
                    if (r == "npc") {
                        FlowRow {
                            t.split(" ").forEach { token ->
                                Text(
                                    token,
                                    fontSize = 16.sp,
                                    lineHeight = 22.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.clickable { tapWord(token) }.padding(horizontal = 2.dp, vertical = 2.dp)
                                )
                            }
                        }
                    } else {
                        Text(
                            "${texts.youShort}: $t",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }
                    if (r == "npc") Spacer(Modifier.height(4.dp))
                }
                selectedWord?.let { w ->
                    Spacer(Modifier.height(6.dp))
                    Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(10.dp)) {
                            Text(w, fontWeight = FontWeight.Bold)
                            Text(selectedMeaning ?: "...", fontSize = 15.sp)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(4.dp))
        Text("اضغط على أي كلمة عند الشخصية تترجم وتتحفظ في كلماتي", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
        Spacer(Modifier.height(4.dp))
        if (suggestions.isNotEmpty()) {
            Text("اقتراحات لو واقف (اضغط تبعتها):", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                suggestions.forEach { s ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.clickable(enabled = !busy) { sendText(s) }
                    ) {
                        Text(s, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), fontSize = 13.sp)
                    }
                }
            }
            Spacer(Modifier.height(4.dp))
        }
        if (!chatReady) {
            Text(texts.noChatConfigured, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(if (listening) Color(0xFFE53935) else MaterialTheme.colorScheme.primary, CircleShape)
                    .clickable(enabled = !busy) {
                        if (listening) {
                            speech.stop()
                            listening = false
                            status = texts.tapToTalk
                        } else if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                            startListening()
                        } else {
                            permLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    },
                contentAlignment = Alignment.Center
            ) { Text("🎤", fontSize = 30.sp) }
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(Color(0xFFD32F2F), CircleShape)
                    .clickable { finishCall() },
                contentAlignment = Alignment.Center
            ) { Text("📊", fontSize = 28.sp) }
        }
        Spacer(Modifier.height(2.dp))
        Text(if (listening) texts.listeningStatus else status, style = MaterialTheme.typography.bodySmall, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
    }
}
