@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.Presets
import com.lisan.ai.data.model.TargetLanguage

@Composable
fun SettingsScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    onChangeLang: () -> Unit,
    onOpenAbout: () -> Unit
) {
    val context = LocalContext.current
    val lang = TargetLanguage.fromCode(settings.learnLang)
    var testState by remember { mutableStateOf("") }
    var voiceLoading by remember { mutableStateOf(false) }

    val notificationPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { }

    var ttsBaseUrl by remember(settings.ttsBaseUrl) { mutableStateOf(settings.ttsBaseUrl) }
    var ttsApiKey by remember(settings.ttsApiKey) { mutableStateOf(settings.ttsApiKey) }
    var ttsModel by remember(settings.ttsModel) { mutableStateOf(settings.ttsModel) }
    var ttsVoice by remember(settings.ttsVoice) { mutableStateOf(settings.ttsVoice) }
    var ttsFormat by remember(settings.ttsFormat) { mutableStateOf(settings.ttsFormat) }
    var ttsSaved by remember { mutableStateOf(false) }

    var chatBaseUrl by remember(settings.chatBaseUrl) { mutableStateOf(settings.chatBaseUrl) }
    var chatApiKey by remember(settings.chatApiKey) { mutableStateOf(settings.chatApiKey) }
    var chatModel by remember(settings.chatModel) { mutableStateOf(settings.chatModel) }
    var chatSaved by remember { mutableStateOf(false) }

    var showTimeDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("⚙️ ${texts.settingsTitle}") }) }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SectionCard(texts.sectionGeneral) {
                Text(texts.learningLanguageLabel, style = MaterialTheme.typography.labelLarge)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "${lang.flag} ${lang.arabicName} · ${lang.nativeName}",
                        modifier = Modifier.weight(1f),
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedButton(onClick = onChangeLang) { Text(texts.changeLanguage) }
                }
                Spacer(Modifier.height(8.dp))
                Text(texts.appLanguageLabel, style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = settings.uiLang == "ar", onClick = { vm.setUiLang("ar") }, label = { Text("العربية") })
                    FilterChip(selected = settings.uiLang == "en", onClick = { vm.setUiLang("en") }, label = { Text("English") })
                }
                Spacer(Modifier.height(8.dp))
                Text(texts.themeLabel, style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = settings.theme == "system", onClick = { vm.setTheme("system") }, label = { Text(texts.themeSystem) })
                    FilterChip(selected = settings.theme == "light", onClick = { vm.setTheme("light") }, label = { Text(texts.themeLight) })
                    FilterChip(selected = settings.theme == "dark", onClick = { vm.setTheme("dark") }, label = { Text(texts.themeDark) })
                }
            }

            SectionCard(texts.sectionVoice) {
                Text(texts.voiceProviderLabel, style = MaterialTheme.typography.labelLarge)
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Presets.tts.forEach { preset ->
                        FilterChip(
                            selected = settings.ttsProvider == preset.id,
                            onClick = {
                                vm.applyTtsPreset(preset)
                                ttsSaved = false
                            },
                            label = { Text(preset.label) }
                        )
                    }
                }
                val preset = Presets.ttsPreset(settings.ttsProvider)
                if (preset.voices.isNotEmpty()) {
                    Text(texts.voiceLabel, style = MaterialTheme.typography.labelLarge)
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        preset.voices.forEach { v ->
                            FilterChip(
                                selected = ttsVoice == v,
                                onClick = {
                                    ttsVoice = v
                                    vm.updateTtsConfig(ttsBaseUrl, ttsApiKey, ttsModel, v, ttsFormat)
                                },
                                label = { Text(v) }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = ttsBaseUrl,
                    onValueChange = { ttsBaseUrl = it },
                    label = { Text(texts.baseUrlLabel) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = ttsApiKey,
                    onValueChange = { ttsApiKey = it },
                    label = { Text(texts.apiKeyLabel) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation()
                )
                OutlinedTextField(
                    value = ttsModel,
                    onValueChange = { ttsModel = it },
                    label = { Text(texts.modelLabel) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = ttsVoice,
                        onValueChange = { ttsVoice = it },
                        label = { Text(texts.voiceLabel) },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = ttsFormat,
                        onValueChange = { ttsFormat = it },
                        label = { Text(texts.formatLabel) },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(onClick = {
                        vm.updateTtsConfig(ttsBaseUrl, ttsApiKey, ttsModel, ttsVoice, ttsFormat)
                        ttsSaved = true
                    }) { Text(texts.save) }
                    OutlinedButton(onClick = {
                        voiceLoading = false
                        testState = ""
                        vm.speak(
                            texts.testVoiceSample,
                            TargetLanguage.ENGLISH,
                            onSource = { src -> testState = if (src == "ai") texts.voiceSourceAi else texts.voiceSourceDevice },
                            onLoading = { voiceLoading = it }
                        )
                    }) { Text(if (voiceLoading) "⏳" else "🔊 ${texts.testVoice}") }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (ttsSaved) Text(texts.saved, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
                    if (testState.isNotBlank()) Text(testState, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                }
            }

            SectionCard(texts.sectionChat) {
                Text(texts.chatProviderLabel, style = MaterialTheme.typography.labelLarge)
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Presets.chat.forEach { preset ->
                        FilterChip(
                            selected = settings.chatProvider == preset.id,
                            onClick = {
                                vm.applyChatPreset(preset)
                                chatSaved = false
                            },
                            label = { Text(preset.label) }
                        )
                    }
                }
                OutlinedTextField(
                    value = chatBaseUrl,
                    onValueChange = { chatBaseUrl = it },
                    label = { Text(texts.baseUrlLabel) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = chatApiKey,
                    onValueChange = { chatApiKey = it },
                    label = { Text(texts.apiKeyLabel) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation()
                )
                OutlinedTextField(
                    value = chatModel,
                    onValueChange = { chatModel = it },
                    label = { Text(texts.modelLabel) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(onClick = {
                        vm.updateChatConfig(chatBaseUrl, chatApiKey, chatModel)
                        chatSaved = true
                    }) { Text(texts.save) }
                    if (chatSaved) Text(texts.saved, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
                }
                Text(texts.chatNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
            }

            SectionCard(texts.sectionReminder) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(texts.reminderEnable, modifier = Modifier.weight(1f))
                    Switch(
                        checked = settings.reminderEnabled,
                        onCheckedChange = { checked ->
                            if (checked && Build.VERSION.SDK_INT >= 33 &&
                                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                            ) {
                                notificationPerm.launch(Manifest.permission.POST_NOTIFICATIONS)
                            }
                            vm.setReminder(checked, settings.reminderHour, settings.reminderMinute)
                        }
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(texts.reminderTime, modifier = Modifier.weight(1f))
                    OutlinedButton(onClick = { showTimeDialog = true }) {
                        Text(String.format("%02d:%02d", settings.reminderHour, settings.reminderMinute))
                    }
                }
                Text(texts.reminderNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
            }

            OutlinedButton(onClick = onOpenAbout, modifier = Modifier.fillMaxWidth()) { Text("ℹ️ ${texts.aboutTitle}") }
            Spacer(Modifier.height(16.dp))
        }
    }

    if (showTimeDialog) {
        var hour by remember { mutableStateOf(settings.reminderHour) }
        var minute by remember { mutableStateOf(settings.reminderMinute) }
        AlertDialog(
            onDismissRequest = { showTimeDialog = false },
            title = { Text(texts.timeTitle) },
            text = {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                        OutlinedButton(onClick = { hour = (hour + 23) % 24 }) { Text("−") }
                        Text(String.format("%02d", hour), modifier = Modifier.padding(horizontal = 12.dp), fontWeight = FontWeight.Bold)
                        OutlinedButton(onClick = { hour = (hour + 1) % 24 }) { Text("+") }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                        OutlinedButton(onClick = { minute = (minute + 55) % 60 }) { Text("−") }
                        Text(String.format("%02d", minute), modifier = Modifier.padding(horizontal = 12.dp), fontWeight = FontWeight.Bold)
                        OutlinedButton(onClick = { minute = (minute + 5) % 60 }) { Text("+") }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    vm.setReminder(settings.reminderEnabled, hour, minute)
                    showTimeDialog = false
                }) { Text(texts.ok) }
            },
            dismissButton = {
                TextButton(onClick = { showTimeDialog = false }) { Text(texts.cancel) }
            }
        )
    }
}

@Composable
private fun SectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            content()
        }
    }
}
