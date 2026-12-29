@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lisan.ai.data.content.Xp

private val profileEmojis = listOf("😀", "🦊", "🐱", "🐼", "🚀", "🎧", "🧠", "🐯", "🦄", "🌟")

@Composable
fun ProfilesScreen(vm: LisanViewModel, texts: Texts, onBack: () -> Unit) {
    val profiles by vm.profiles.collectAsState()
    val active by vm.activeProfile.collectAsState()
    var newName by remember { mutableStateOf("") }
    var newEmoji by remember { mutableStateOf(profileEmojis.first()) }
    val ranked = remember(profiles) { profiles.sortedByDescending { it.xp } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("👥 ${texts.profilesTitle}") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = texts.backLabel) }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text(texts.profilesSubtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.outline)
            }
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(texts.addProfile, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                        OutlinedTextField(
                            value = newName,
                            onValueChange = { newName = it },
                            label = { Text(texts.profileNameHint) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        Text(texts.chooseEmoji, style = MaterialTheme.typography.labelLarge)
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            profileEmojis.forEach { e ->
                                FilterChip(
                                    selected = newEmoji == e,
                                    onClick = { newEmoji = e },
                                    label = { Text(e, fontSize = 20.sp) }
                                )
                            }
                        }
                        Button(
                            onClick = {
                                vm.addProfile(newName, newEmoji)
                                newName = ""
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text(texts.createProfile) }
                    }
                }
            }
            item {
                Text(texts.leaderboardTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(texts.leaderboardNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
            }
            items(ranked, key = { it.id }) { p ->
                val rank = ranked.indexOf(p) + 1
                val medal = when (rank) {
                    1 -> "🥇"
                    2 -> "🥈"
                    3 -> "🥉"
                    else -> "$rank"
                }
                val isActive = p.id == active?.id
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { vm.switchProfile(p.id) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isActive) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                    )
                ) {
                    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(medal, fontSize = 22.sp, modifier = Modifier.width(34.dp))
                        Box(
                            modifier = Modifier.size(46.dp).background(MaterialTheme.colorScheme.surface, CircleShape),
                            contentAlignment = Alignment.Center
                        ) { Text(p.emoji, fontSize = 26.sp) }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(p.name, fontWeight = FontWeight.Bold)
                            Text(
                                "${texts.levelLabel} ${Xp.levelOf(p.xp)} · ${p.xp} ${texts.xpUnit}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        if (isActive) {
                            Text(texts.currentLabel, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        } else {
                            TextButton(onClick = { vm.switchProfile(p.id) }) { Text(texts.switchLabel) }
                        }
                        if (profiles.size > 1) {
                            TextButton(onClick = { vm.deleteProfile(p.id) }) { Text("🗑️") }
                        }
                    }
                }
            }
        }
    }
}
