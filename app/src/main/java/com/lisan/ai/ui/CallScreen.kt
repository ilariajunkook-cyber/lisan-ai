@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.SpeechHelper
import com.lisan.ai.data.content.CallCharacter
import com.lisan.ai.data.content.LibraryContent
import com.lisan.ai.data.content.Phrases
import com.lisan.ai.data.content.Teacher
import com.lisan.ai.data.model.TargetLanguage

@Composable
fun CallScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    onOpenSettings: () -> Unit
) {
    val lang = TargetLanguage.fromCode(settings.learnLang)
    val characters = remember(lang) { listOf(Teacher.character(lang)) + LibraryContent.characters(lang) }
    var active by remember { mutableStateOf<CallCharacter?>(null) }
    val chatReady = settings.chatProvider != "none" && settings.chatBaseUrl.isNotBlank() && settings.chatModel.isNotBlank()

    val current = active
    if (current == null) {
        Scaffold(
            topBar = { TopAppBar(title = { Text("📞 ${texts.callTitle}") }) }
        ) { padding ->
            Column(
                modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
            ) {
                Text(texts.callSubtitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text("${lang.flag} ${lang.arabicName}", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Text(Phrases.greeting(), modifier = Modifier.padding(10.dp), textAlign = TextAlign.Center, fontWeight = FontWeight.SemiBold)
                }
                if (!chatReady) {
                    Spacer(Modifier.height(8.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(texts.noChatConfigured)
                            Spacer(Modifier.height(6.dp))
                            Button(onClick = onOpenSettings) { Text(texts.openSettings) }
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                characters.forEach { c ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { active = c },
                        colors = CardDefaults.cardColors(containerColor = Color(c.color).copy(alpha = 0.22f))
                    ) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(64.dp).background(Color(c.color), CircleShape),
                                contentAlignment = Alignment.Center
                            ) { Text(c.emoji, fontSize = 36.sp) }
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(c.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                Text(c.styleAr, style = MaterialTheme.typography.bodySmall)
                            }
                            Button(onClick = { active = c }) { Text("📞 ${texts.startCall}") }
                        }
                    }
                }
            }
        }
    } else {
        ActiveCall(vm, texts, settings, lang, current, onEnd = { active = null }, onOpenSettings = onOpenSettings)
    }
}

@Composable
private fun ActiveCall(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    lang: TargetLanguage,
    character: CallCharacter,
    onEnd: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val context = LocalContext.current
    val speech = remember { SpeechHelper(context) }
    val turns = remember { mutableStateListOf<Pair<String, String>>() }
    var status by remember { mutableStateOf(texts.callingStatus) }
    var cheer by remember { mutableStateOf(Phrases.greeting()) }
    var busy by remember { mutableStateOf(false) }
    var listening by remember { mutableStateOf(false) }
    var speaking by remember { mutableStateOf(false) }
    val chatReady = settings.chatProvider != "none" && settings.chatBaseUrl.isNotBlank() && settings.chatModel.isNotBlank()

    fun speakReply(text: String) {
        speaking = true
        status = texts.speakingStatus
        cheer = Phrases.correct()
        vm.speak(text, lang, onDone = {
            speaking = false
            if (!listening && !busy) status = texts.tapToTalk
        })
    }

    fun sendText(text: String) {
        turns.add("user" to text)
        busy = true
        status = texts.thinkingStatus
        val history = turns.toList().dropLast(1)
        vm.characterReply(character, lang, history) { reply ->
            busy = false
            if (reply.isBlank()) {
                status = texts.callError
            } else {
                turns.add("char" to reply)
                speakReply(reply)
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

    LaunchedEffect(character.id) {
        turns.add("char" to character.greetingNative)
        speakReply(character.greetingNative)
    }

    DisposableEffect(Unit) {
        onDispose {
            speech.stop()
            vm.stopSpeaking()
        }
    }

    val pulse = rememberInfiniteTransition(label = "pulse")
    val scale by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(tween(700), RepeatMode.Reverse),
        label = "scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Color(character.color).copy(alpha = 0.85f), Color(0xFF101614)))
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))
            Text(character.name, color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text(character.styleAr, color = Color.White.copy(alpha = 0.8f))
            Spacer(Modifier.height(10.dp))
            Card(colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.2f))) {
                Text(cheer, color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp))
            }
            Spacer(Modifier.height(14.dp))
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .scale(if (speaking) scale else 1f)
                    .background(Color.White.copy(alpha = 0.25f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(character.emoji, fontSize = 100.sp)
            }
            Spacer(Modifier.height(10.dp))
            Text(status, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
            Spacer(Modifier.height(8.dp))
            Card(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.3f))
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp),
                    verticalArrangement = Arrangement.Bottom
                ) {
                    turns.forEach { (role, text) ->
                        val isUser = role == "user"
                        Text(
                            text = if (isUser) "${texts.youShort}: $text" else "${character.name}: $text",
                            color = if (isUser) Color(0xFFBDEBFF) else Color.White,
                            fontSize = 16.sp,
                            textAlign = if (isUser) TextAlign.End else TextAlign.Start,
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                        )
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            if (!chatReady) {
                Text(texts.noChatConfigured, color = Color(0xFFFFD180), fontSize = 12.sp, textAlign = TextAlign.Center)
                TextButton(onClick = onOpenSettings) { Text(texts.openSettings, color = Color.White) }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .scale(if (listening) scale else 1f)
                        .background(if (listening) Color(0xFFE53935) else Color.White, CircleShape)
                        .clickable(enabled = !busy) {
                            if (listening) {
                                speech.stop()
                                listening = false
                                status = texts.tapToTalk
                            } else if (!chatReady) {
                                status = texts.callError
                            } else if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                                startListening()
                            } else {
                                permLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        },
                    contentAlignment = Alignment.Center
                ) { Text("🎤", fontSize = 36.sp) }
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color(0xFFD32F2F), CircleShape)
                        .clickable {
                            speech.stop()
                            vm.stopSpeaking()
                            onEnd()
                        },
                    contentAlignment = Alignment.Center
                ) { Text("📵", fontSize = 32.sp) }
            }
            Spacer(Modifier.height(4.dp))
            Text(
                if (listening) texts.listeningStatus else texts.tapToTalk,
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 12.sp
            )
            Spacer(Modifier.height(10.dp))
        }
    }
}
