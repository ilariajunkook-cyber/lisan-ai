@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.lisan.ai.data.model.TargetLanguage

@Composable
fun WordsScreen(vm: LisanViewModel, texts: Texts, settings: AppSettings, onBack: () -> Unit) {
    val lang = TargetLanguage.fromCode(settings.learnLang)
    val words by vm.savedWords.collectAsState()
    val filtered = remember(words, lang) { words.filter { it.languageCode == lang.code } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("⭐ ${texts.myWordsTitle}") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = texts.backLabel) }
                }
            )
        }
    ) { padding ->
        if (filtered.isEmpty()) {
            Box(
                Modifier.padding(padding).fillMaxSize().padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(texts.myWordsEmpty, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.outline)
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).fillMaxSize(),
                contentPadding = PaddingValues(12.dp)
            ) {
                items(filtered, key = { it.id }) { w ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(w.word, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                Text(w.meaning.ifBlank { "—" }, style = MaterialTheme.typography.bodyMedium)
                            }
                            TextButton(onClick = { vm.speak(w.word, lang) }) { Text("🔊") }
                            TextButton(onClick = { vm.deleteWord(w.id) }) { Text("🗑️") }
                        }
                    }
                }
            }
        }
    }
}
