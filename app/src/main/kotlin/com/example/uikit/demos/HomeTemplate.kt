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
fun HomeTemplate() {
    var tab by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize()) {
        CenterAlignedTopAppBar(
            title = { Text("Habarlar") },
            actions = {
                IconButton(onClick = {}) { Icon(Icons.Filled.Search, contentDescription = null) }
            }
        )
        LazyColumn(
            Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(5) { i ->
                ElevatedCard(Modifier.fillMaxWidth()) {
                    Column {
                        Box(
                            Modifier.fillMaxWidth().height(110.dp)
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                        )
                        Column(Modifier.padding(16.dp)) {
                            Text("Makala " + (i + 1), style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Gysgaça düşündiriş ýazuwy şu ýerde durýar.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
        NavigationBar {
            val icons = listOf(Icons.Filled.Home, Icons.Filled.Search, Icons.Filled.Person)
            val names = listOf("Baş", "Gözle", "Profil")
            icons.forEachIndexed { i, ic ->
                NavigationBarItem(
                    selected = tab == i,
                    onClick = { tab = i },
                    icon = { Icon(ic, contentDescription = null) },
                    label = { Text(names[i]) }
                )
            }
        }
    }
}
