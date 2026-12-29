@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.lisan.ai.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.content.LibraryContent
import com.lisan.ai.data.model.TargetLanguage

fun openExternalUrl(context: Context, url: String) {
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } catch (_: Exception) {
    }
}

@Composable
fun BooksScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    onOpenBook: (String) -> Unit
) {
    val lang = TargetLanguage.fromCode(settings.learnLang)
    val books = remember(lang) { LibraryContent.books(lang) }
    val context = LocalContext.current

    Scaffold(
        topBar = { TopAppBar(title = { Text("📚 ${texts.booksTitle}") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Text(texts.booksSubtitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(texts.publicDomainNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                Text(texts.librivoxNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                Spacer(Modifier.height(12.dp))
            }
            items(books, key = { it.id }) { book ->
                Card(Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { onOpenBook(book.id) }) {
                    Column(Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(book.emoji, fontSize = 34.sp)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(book.titleAr, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                Text(book.titleNative, style = MaterialTheme.typography.bodyMedium)
                            }
                            Text("📖", fontSize = 22.sp)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(book.authorNoteAr, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                        Spacer(Modifier.height(10.dp))
                        Button(onClick = { onOpenBook(book.id) }, modifier = Modifier.fillMaxWidth()) {
                            Text(texts.readNow)
                        }
                        Spacer(Modifier.height(6.dp))
                        OutlinedButton(onClick = { openExternalUrl(context, book.librivoxSearchUrl) }, modifier = Modifier.fillMaxWidth()) {
                            Text("🎧 ${texts.listenOnLibriVox}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ReaderScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    bookId: String,
    onBack: () -> Unit
) {
    val book = remember(bookId) { LibraryContent.book(bookId) }
    if (book == null) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(texts.booksTitle) },
                    navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = texts.backLabel) } }
                )
            }
        ) { padding ->
            Column(Modifier.padding(padding).padding(16.dp)) { Text(texts.wordNotFound) }
        }
        return
    }
    val lang = book.language
    val sentences = remember(book.id) {
        book.paragraphs.flatMap { p ->
            p.split(Regex("(?<=[.!?])\\s+")).map { it.trim() }.filter { it.isNotEmpty() }
        }
    }
    var playing by remember { mutableStateOf(false) }
    var currentSentence by remember { mutableStateOf(-1) }
    var selectedWord by remember { mutableStateOf<String?>(null) }
    var selectedMeaning by remember { mutableStateOf<String?>(null) }
    var translating by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        onDispose { vm.stopSpeaking() }
    }

    fun playFrom(index: Int) {
        if (index >= sentences.size) {
            playing = false
            currentSentence = -1
            return
        }
        playing = true
        currentSentence = index
        vm.speak(sentences[index], lang, onDone = { playFrom(index + 1) })
    }

    fun stop() {
        playing = false
        currentSentence = -1
        vm.stopSpeaking()
    }

    fun onWordTap(raw: String) {
        val w = LibraryContent.normalizeWord(raw)
        if (w.isEmpty()) return
        selectedWord = w
        selectedMeaning = null
        translating = true
        vm.translateWord(raw, lang) { meaning ->
            selectedMeaning = meaning
            translating = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(book.titleAr, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = { stop(); onBack() }) { Icon(Icons.Default.ArrowBack, contentDescription = texts.backLabel) }
                },
                actions = {
                    TextButton(onClick = { if (playing) stop() else playFrom(maxOf(0, currentSentence)) }) {
                        Text(if (playing) "⏹ ${texts.stopAudio}" else "🔊 ${texts.listenBook}", fontSize = 13.sp)
                    }
                }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp)) {
                Text(book.titleNative, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(book.authorNoteAr, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                Spacer(Modifier.height(4.dp))
                Text(texts.tapWordHint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(12.dp))
                var sIndex = 0
                book.paragraphs.forEach { paragraph ->
                    val paraSentences = paragraph.split(Regex("(?<=[.!?])\\s+")).map { it.trim() }.filter { it.isNotEmpty() }
                    Column(Modifier.padding(bottom = 14.dp)) {
                        paraSentences.forEach { sentence ->
                            val idx = sIndex
                            sIndex++
                            val isCurrent = playing && idx == currentSentence
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (isCurrent) MaterialTheme.colorScheme.secondaryContainer else Color.Transparent,
                                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
                            ) {
                                FlowRow(Modifier.padding(2.dp)) {
                                    sentence.split(" ").forEach { token ->
                                        Text(
                                            token,
                                            fontSize = 22.sp,
                                            lineHeight = 30.sp,
                                            color = if (isCurrent) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.clickable { onWordTap(token) }.padding(horizontal = 2.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(80.dp))
            }
            selectedWord?.let { w ->
                Surface(tonalElevation = 4.dp, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(w, fontWeight = FontWeight.Bold, fontSize = 20.sp, modifier = Modifier.weight(1f))
                            TextButton(onClick = { vm.speak(w, lang) }) { Text("🔊") }
                            TextButton(onClick = {
                                selectedWord = null
                                selectedMeaning = null
                            }) { Text("✕") }
                        }
                        if (translating) {
                            Text(texts.translatingWord, style = MaterialTheme.typography.bodySmall)
                        } else {
                            Text(selectedMeaning ?: texts.wordNotFound, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(4.dp))
                            Text("⭐ ${texts.addWord} ✓", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}
