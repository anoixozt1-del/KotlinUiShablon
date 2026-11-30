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
fun ControlsDemo() {
    var sw by remember { mutableStateOf(true) }
    var cb by remember { mutableStateOf(true) }
    var rb by remember { mutableIntStateOf(0) }
    var sl by remember { mutableFloatStateOf(0.4f) }
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(checked = sw, onCheckedChange = { sw = it })
            Spacer(Modifier.width(12.dp))
            Text("Switch")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = cb, onCheckedChange = { cb = it })
            Text("Checkbox")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = rb == 0, onClick = { rb = 0 })
            Text("A")
            Spacer(Modifier.width(16.dp))
            RadioButton(selected = rb == 1, onClick = { rb = 1 })
            Text("B")
        }
        Slider(value = sl, onValueChange = { sl = it })
    }
}
