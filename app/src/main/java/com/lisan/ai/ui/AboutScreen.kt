@file:OptIn(ExperimentalMaterial3Api::class)

package com.lisan.ai.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen(texts: Texts, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ℹ️ ${texts.aboutTitle}") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = texts.backLabel) }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(texts.appName, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(texts.versionLine, style = MaterialTheme.typography.bodyMedium)
            Text(texts.aboutFreeLine, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(texts.aboutWorksTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            texts.aboutWorks.forEach { line -> Text("• $line") }
            Text(texts.aboutLaterTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            texts.aboutLater.forEach { line -> Text("• $line") }
            Text(texts.aboutLicenseNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
            Spacer(Modifier.height(12.dp))
        }
    }
}
