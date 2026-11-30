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
fun NavBarDemo() {
    var sel by remember { mutableIntStateOf(0) }
    val items = listOf(
        "Baş" to Icons.Filled.Home,
        "Gözle" to Icons.Filled.Search,
        "Halanýan" to Icons.Filled.Favorite
    )
    NavigationBar {
        items.forEachIndexed { i, item ->
            NavigationBarItem(
                selected = sel == i,
                onClick = { sel = i },
                icon = { Icon(item.second, contentDescription = null) },
                label = { Text(item.first) }
            )
        }
    }
}
