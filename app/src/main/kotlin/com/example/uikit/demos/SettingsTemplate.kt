@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.uikit

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.*
import androidx.compose.ui.unit.*

@Composable
fun SettingsTemplate() {
    var notif by remember { mutableStateOf(true) }
    var sync by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Text(
            "Umumy",
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )
        ListItem(
            headlineContent = { Text("Bildirişler") },
            supportingContent = { Text("Täzelikler barada habar ber") },
            leadingContent = { Icon(Icons.Filled.Info, contentDescription = null) },
            trailingContent = { Switch(checked = notif, onCheckedChange = { notif = it }) }
        )
        ListItem(
            headlineContent = { Text("Awto-sinhron") },
            supportingContent = { Text("Wi-Fi bilen") },
            leadingContent = { Icon(Icons.Filled.Settings, contentDescription = null) },
            trailingContent = { Switch(checked = sync, onCheckedChange = { sync = it }) }
        )
        HorizontalDivider()
        Text(
            "Hasap",
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )
        ListItem(
            headlineContent = { Text("Profil") },
            leadingContent = { Icon(Icons.Filled.Person, contentDescription = null) },
            trailingContent = { Icon(Icons.Filled.KeyboardArrowRight, contentDescription = null) }
        )
        ListItem(
            headlineContent = { Text("Howpsuzlyk") },
            leadingContent = { Icon(Icons.Filled.Lock, contentDescription = null) },
            trailingContent = { Icon(Icons.Filled.KeyboardArrowRight, contentDescription = null) }
        )
        ListItem(
            headlineContent = { Text("Kömek") },
            leadingContent = { Icon(Icons.Filled.Info, contentDescription = null) },
            trailingContent = { Icon(Icons.Filled.KeyboardArrowRight, contentDescription = null) }
        )
    }
}
