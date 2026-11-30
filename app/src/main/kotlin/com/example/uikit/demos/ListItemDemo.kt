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
fun ListItemDemo() {
    Column {
        ListItem(
            headlineContent = { Text("Aman") },
            supportingContent = { Text("Salam, nähili?") },
            leadingContent = { Icon(Icons.Filled.Person, contentDescription = null) },
            trailingContent = { Text("12:30") }
        )
        HorizontalDivider()
        ListItem(
            headlineContent = { Text("Aýna") },
            supportingContent = { Text("Ertir duşuşarys") },
            leadingContent = { Icon(Icons.Filled.Person, contentDescription = null) },
            trailingContent = { Text("11:05") }
        )
    }
}
