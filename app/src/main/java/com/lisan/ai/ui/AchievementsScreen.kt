@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.content.Badges
import com.lisan.ai.data.content.Xp

@Composable
fun AchievementsScreen(vm: LisanViewModel, texts: Texts, settings: AppSettings, onBack: () -> Unit) {
    val unlocked by vm.achievements.collectAsState()
    val profile by vm.activeProfile.collectAsState()
    val unlockedKeys = remember(unlocked) { unlocked.map { it.key }.toSet() }
    val xp = profile?.xp ?: 0

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🏅 ${texts.achievementsTitle}") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = texts.backLabel) }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("${profile?.emoji ?: "😀"} ${profile?.name ?: ""}", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Text("${texts.levelLabel} ${Xp.levelOf(xp)} · $xp ${texts.xpUnit}", style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { Xp.progress(xp) },
                            modifier = Modifier.fillMaxWidth().height(8.dp)
                        )
                        Spacer(Modifier.height(6.dp))
                        Text("${unlockedKeys.size} / ${Badges.all.size} ${texts.unlockedLabel}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            item {
                Text(texts.achievementsSubtitle, color = MaterialTheme.colorScheme.outline, style = MaterialTheme.typography.bodySmall)
            }
            items(Badges.all, key = { it.key }) { badge ->
                val isUnlocked = unlockedKeys.contains(badge.key)
                val bg = if (isUnlocked) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = bg)) {
                    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isUnlocked) badge.emoji else "🔒", fontSize = 30.sp)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(badge.title(settings.uiLang), fontWeight = FontWeight.Bold)
                            Text(badge.desc(settings.uiLang), style = MaterialTheme.typography.bodySmall)
                        }
                        Text(
                            if (isUnlocked) "✓ ${texts.unlockedLabel}" else texts.lockedLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isUnlocked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                        )
                    }
                }
            }
        }
    }
}
