@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.lisan.ai.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.lisan.ai.data.AppSettings
import com.lisan.ai.data.content.LibraryContent
import com.lisan.ai.data.content.Subtitles
import com.lisan.ai.data.model.TargetLanguage
import kotlinx.coroutines.delay

fun isYoutubeLink(url: String): Boolean = url.contains("youtube.com") || url.contains("youtu.be")

fun isDirectVideo(url: String): Boolean {
    val u = url.lowercase().substringBefore("?")
    return u.endsWith(".mp4") || u.endsWith(".webm") || u.endsWith(".m3u8") || u.endsWith(".mkv") || u.endsWith(".mov")
}

@Composable
fun VideoPlayer(url: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val exoPlayer = remember(url) {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(Uri.parse(url)))
            prepare()
            playWhenReady = true
        }
    }
    DisposableEffect(url) {
        onDispose { exoPlayer.release() }
    }
    AndroidView(
        factory = { ctx ->
            PlayerView(ctx).apply {
                player = exoPlayer
                useController = true
            }
        },
        update = { view -> view.player = exoPlayer },
        modifier = modifier
    )
}

@Composable
fun WatchScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    onOpenMyVideo: () -> Unit
) {
    val context = LocalContext.current
    val userLinks by vm.userLinks.collectAsState()
    var linkInput by remember { mutableStateOf("") }
    var playingUrl by remember { mutableStateOf<String?>(null) }
    var playingTitle by remember { mutableStateOf("") }
    var playingDesc by remember { mutableStateOf("") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("🎬 ${texts.watchTitle}") }) }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            Text(texts.watchSubtitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(texts.openLicenseNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
            Spacer(Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth().clickable { onOpenMyVideo() },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("📱", fontSize = 28.sp)
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(texts.myVideoTitle, fontWeight = FontWeight.Bold)
                        Text(texts.tapWordHint, style = MaterialTheme.typography.bodySmall)
                    }
                    Text("›", fontSize = 22.sp)
                }
            }
            Spacer(Modifier.height(14.dp))

            val url = playingUrl
            if (url != null) {
                VideoPlayer(url = url, modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f))
                Spacer(Modifier.height(6.dp))
                Text(playingTitle, fontWeight = FontWeight.Bold)
                if (playingDesc.isNotBlank()) Text(playingDesc, style = MaterialTheme.typography.bodySmall)
                TextButton(onClick = { playingUrl = null }) { Text("⏹ ${texts.stopAudio}") }
                Spacer(Modifier.height(8.dp))
            }

            Text(texts.builtInFilms, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            LibraryContent.films.forEach { film ->
                Card(Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                    Column(Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(film.emoji, fontSize = 30.sp)
                            Spacer(Modifier.width(10.dp))
                            Text(film.titleAr, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(film.descAr, style = MaterialTheme.typography.bodySmall)
                        Text(film.licenseNote, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
                        Spacer(Modifier.height(8.dp))
                        Button(onClick = {
                            playingUrl = film.url
                            playingTitle = film.titleAr
                            playingDesc = film.descAr
                        }) { Text("▶️ ${texts.openLink}") }
                    }
                }
            }
            OutlinedButton(
                onClick = { openExternalUrl(context, LibraryContent.ARCHIVE_SEARCH_URL) },
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
            ) { Text(texts.archiveMore) }

            Spacer(Modifier.height(18.dp))
            Text(texts.myLinks, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(texts.youtubeNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = linkInput,
                    onValueChange = { linkInput = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text(texts.addVideoHint) },
                    singleLine = true
                )
                Spacer(Modifier.width(8.dp))
                Button(onClick = {
                    val clean = linkInput.trim()
                    if (clean.isNotEmpty()) {
                        vm.addUserLink(clean)
                        linkInput = ""
                    }
                }) { Text(texts.addVideo) }
            }
            Spacer(Modifier.height(8.dp))
            userLinks.forEach { link ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(link, modifier = Modifier.weight(1f), maxLines = 2, style = MaterialTheme.typography.bodySmall)
                        TextButton(onClick = {
                            if (isYoutubeLink(link) || !isDirectVideo(link)) {
                                openExternalUrl(context, link)
                            } else {
                                playingUrl = link
                                playingTitle = link
                                playingDesc = ""
                            }
                        }) { Text(texts.openLink) }
                        TextButton(onClick = { vm.removeUserLink(link) }) { Text(texts.remove) }
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
fun MyVideoScreen(
    vm: LisanViewModel,
    texts: Texts,
    settings: AppSettings,
    onBack: () -> Unit
) {
    val lang = TargetLanguage.fromCode(settings.learnLang)
    val context = LocalContext.current
    var srtText by remember(settings.userSrt) { mutableStateOf(settings.userSrt) }
    var linkInput by remember { mutableStateOf("") }
    var playingUrl by remember(settings.userVideoPath) {
        mutableStateOf(if (settings.userVideoPath.isNotBlank()) "file://${settings.userVideoPath}" else "")
    }
    var positionMs by remember { mutableStateOf(0L) }
    var selectedWord by remember { mutableStateOf<String?>(null) }
    var selectedMeaning by remember { mutableStateOf<String?>(null) }
    var translating by remember { mutableStateOf(false) }
    var note by remember { mutableStateOf("") }

    val videoPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            vm.importVideo(context, uri) { path ->
                if (path != null) {
                    playingUrl = "file://$path"
                    note = ""
                } else {
                    note = texts.noVideoChosen
                }
            }
        }
    }
    val srtPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            vm.importSrt(context, uri) { ok ->
                note = if (ok) texts.srtLoaded else texts.subtitlePlaceholder
            }
        }
    }

    val cues = remember(srtText) { Subtitles.parseSrt(srtText) }
    val plainText = remember(srtText, cues) { if (cues.isEmpty()) srtText.trim() else "" }

    val exoPlayer = remember(playingUrl) {
        if (playingUrl.isBlank()) null else ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(Uri.parse(playingUrl)))
            prepare()
            playWhenReady = true
        }
    }
    DisposableEffect(playingUrl) {
        onDispose { exoPlayer?.release() }
    }
    LaunchedEffect(exoPlayer) {
        if (exoPlayer != null) {
            while (true) {
                positionMs = exoPlayer.currentPosition
                delay(200)
            }
        }
    }

    val activeCue = remember(cues, positionMs) { Subtitles.cueAt(cues, positionMs) }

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
                title = { Text("📱 ${texts.myVideoTitle}", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = {
                        vm.stopSpeaking()
                        onBack()
                    }) { Icon(Icons.Default.ArrowBack, contentDescription = texts.backLabel) }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp)
        ) {
            if (exoPlayer != null) {
                AndroidView(
                    factory = { ctx ->
                        PlayerView(ctx).apply {
                            player = exoPlayer
                            useController = true
                        }
                    },
                    update = { view -> view.player = exoPlayer },
                    modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
                )
            } else {
                Card(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Text(texts.noVideoChosen, modifier = Modifier.padding(20.dp), textAlign = TextAlign.Center)
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { videoPicker.launch("video/*") }, modifier = Modifier.weight(1f)) {
                    Text("🎞️ ${texts.pickVideoFile}", fontSize = 12.sp)
                }
                OutlinedButton(onClick = { srtPicker.launch("*/*") }, modifier = Modifier.weight(1f)) {
                    Text("📝 ${texts.pickSrtFile}", fontSize = 12.sp)
                }
            }
            if (note.isNotBlank()) {
                Text(note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = linkInput,
                    onValueChange = { linkInput = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text(texts.videoFromLink) },
                    singleLine = true
                )
                Spacer(Modifier.width(6.dp))
                Button(onClick = {
                    val clean = linkInput.trim()
                    if (clean.isEmpty()) return@Button
                    if (isYoutubeLink(clean) || !isDirectVideo(clean)) {
                        openExternalUrl(context, clean)
                    } else {
                        playingUrl = clean
                    }
                }) { Text(texts.playLink) }
            }
            Spacer(Modifier.height(12.dp))
            Text(texts.currentLine, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            if (cues.isNotEmpty()) {
                if (activeCue != null) {
                    val words = activeCue.text.split(Regex("\\s+")).filter { it.isNotBlank() }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        FlowRow(Modifier.padding(10.dp)) {
                            words.forEach { token ->
                                Text(
                                    token,
                                    fontSize = 22.sp,
                                    lineHeight = 30.sp,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.clickable { onWordTap(token) }.padding(horizontal = 2.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                } else {
                    Text(texts.tapWordHint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                }
            } else if (plainText.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    FlowRow(Modifier.padding(10.dp)) {
                        plainText.split(Regex("\\s+")).filter { it.isNotBlank() }.forEach { token ->
                            Text(
                                token,
                                fontSize = 20.sp,
                                lineHeight = 28.sp,
                                modifier = Modifier.clickable { onWordTap(token) }.padding(horizontal = 2.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            } else {
                Text(texts.noSubtitles, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
            }
            selectedWord?.let { w ->
                Spacer(Modifier.height(10.dp))
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(w, fontWeight = FontWeight.Bold, fontSize = 20.sp, modifier = Modifier.weight(1f))
                            TextButton(onClick = { vm.speak(w, lang) }) { Text("🔊") }
                            TextButton(onClick = {
                                selectedWord = null
                                selectedMeaning = null
                            }) { Text("✕") }
                        }
                        if (translating) {
                            Text(texts.translatingWord)
                        } else {
                            Text(selectedMeaning ?: texts.translationFailed, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            if (selectedMeaning != null) {
                                Text("⭐ ${texts.addWord} ✓", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}
