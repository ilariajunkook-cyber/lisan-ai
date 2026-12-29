@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.SpeechHelper
import com.lisan.ai.data.model.TargetLanguage

@Composable
fun TutorScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val lang = TargetLanguage.fromCode(settings.learnLang)
    val messagesFlow = remember(lang.code) { vm.chatMessages(lang.code) }
    val messages by messagesFlow.collectAsState(initial = emptyList())
    var input by remember { mutableStateOf("") }
    var sending by remember { mutableStateOf(false) }
    var listening by remember { mutableStateOf(false) }
    var speechNote by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val context = LocalContext.current
    val speech = remember { SpeechHelper(context) }
    val chatReady = settings.chatProvider != "none" && settings.chatBaseUrl.isNotBlank() && settings.chatModel.isNotBlank()

    DisposableEffect(Unit) {
        onDispose { speech.stop() }
    }

    fun startListening() {
        speechNote = ""
        listening = true
        speech.start(
            lang.localeTag,
            onResult = { txt ->
                listening = false
                if (txt.isNotBlank()) input = txt else speechNote = texts.speechError
            },
            onError = {
                listening = false
                speechNote = texts.speechError
            }
        )
    }

    val permLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) startListening() else speechNote = texts.micDenied
    }

    LaunchedEffect(messages.size, sending) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    fun submit() {
        val t = input.trim()
        if (t.isEmpty() || sending) return
        input = ""
        sending = true
        vm.sendTutorMessage(lang, t) { sending = false }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🧑‍🏫 ${texts.tutorTitle}") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = texts.backLabel) }
                },
                actions = {
                    TextButton(onClick = { vm.clearChat(lang) }) { Text(texts.clearChat, fontSize = 12.sp) }
                }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            if (!chatReady) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(texts.noChatConfigured)
                        Spacer(Modifier.height(6.dp))
                        Button(onClick = onOpenSettings) { Text(texts.openSettings) }
                    }
                }
            }
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                state = listState,
                contentPadding = PaddingValues(12.dp)
            ) {
                if (messages.isEmpty()) {
                    item {
                        Text(texts.tutorIntro, color = MaterialTheme.colorScheme.outline, modifier = Modifier.padding(8.dp))
                    }
                }
                items(messages, key = { it.id }) { m ->
                    val isUser = m.role == "user"
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isUser) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.widthIn(max = 320.dp)
                        ) {
                            Column(Modifier.padding(10.dp)) {
                                Text(m.content)
                                if (!isUser) {
                                    TextButton(onClick = { vm.speak(m.content, lang) }) {
                                        Text("🔊 ${texts.listen}", fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }
                }
                if (sending) {
                    item {
                        Text(texts.thinking, modifier = Modifier.padding(8.dp), color = MaterialTheme.colorScheme.outline)
                    }
                }
            }
            if (listening) {
                Text("🎤 ${texts.listeningNow}", modifier = Modifier.padding(horizontal = 12.dp), color = MaterialTheme.colorScheme.primary)
            }
            if (speechNote.isNotBlank()) {
                Text(
                    speechNote,
                    modifier = Modifier.padding(horizontal = 12.dp),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text(texts.tutorInputHint) },
                    maxLines = 4
                )
                IconButton(onClick = {
                    if (listening) {
                        speech.stop()
                        listening = false
                    } else if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                        startListening()
                    } else {
                        permLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    }
                }) { Text("🎤", fontSize = 22.sp) }
                IconButton(onClick = { submit() }, enabled = chatReady && !sending) { Text("➤", fontSize = 22.sp) }
            }
        }
    }
}
