@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.uikit

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { App() }
    }
}

@Composable
fun App() {
    val ctx = LocalContext.current
    val prefs = remember { ctx.getSharedPreferences("uikit", Context.MODE_PRIVATE) }

    var mode by rememberSaveable { mutableStateOf(prefs.getInt("mode", 0)) }
    var palette by rememberSaveable { mutableStateOf(prefs.getInt("palette", 0)) }
    var dynamic by rememberSaveable { mutableStateOf(prefs.getBoolean("dynamic", false)) }
    var tab by rememberSaveable { mutableStateOf(0) }
    var openId by rememberSaveable { mutableStateOf<String?>(null) }
    val favs = remember {
        mutableStateListOf<String>().apply {
            addAll(prefs.getStringSet("favs", emptySet()) ?: emptySet())
        }
    }

    fun toggleFav(id: String) {
        if (id in favs) favs.remove(id) else favs.add(id)
        prefs.edit().putStringSet("favs", favs.toSet()).apply()
    }

    val sysDark = isSystemInDarkTheme()
    val isDark = mode == 2 || (mode == 0 && sysDark)

    val view = LocalView.current
    SideEffect {
        val act = view.context as? Activity
        if (act != null) {
            val c = WindowCompat.getInsetsController(act.window, view)
            c.isAppearanceLightStatusBars = !isDark
            c.isAppearanceLightNavigationBars = !isDark
        }
    }

    UiKitTheme(mode, palette, dynamic) {
        val current = openId?.let { id -> AllSamples.firstOrNull { it.id == id } }
        if (current != null) {
            BackHandler { openId = null }
            DetailScreen(
                s = current,
                isDark = isDark,
                fav = current.id in favs,
                onFav = { toggleFav(current.id) },
                onBack = { openId = null },
                onToggleDark = {
                    mode = if (isDark) 1 else 2
                    prefs.edit().putInt("mode", mode).apply()
                },
            )
        } else {
            val titles = listOf("Komponent", "Şablon", "Halanýan", "Tema")
            val icons = listOf(Icons.Filled.Home, Icons.Filled.Menu, Icons.Filled.Favorite, Icons.Filled.Settings)
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(title = { Text("UI Kit Studio") })
                },
                bottomBar = {
                    NavigationBar {
                        titles.forEachIndexed { i, t ->
                            NavigationBarItem(
                                selected = tab == i,
                                onClick = { tab = i },
                                icon = { Icon(icons[i], contentDescription = null) },
                                label = { Text(t) },
                            )
                        }
                    }
                },
            ) { pad ->
                val onOpen: (Sample) -> Unit = { openId = it.id }
                when (tab) {
                    0 -> SampleList(Components, pad, true, onOpen)
                    1 -> SampleList(Templates, pad, false, onOpen)
                    2 -> SampleList(AllSamples.filter { it.id in favs }, pad, false, onOpen)
                    else -> ThemeScreen(
                        pad = pad,
                        mode = mode,
                        palette = palette,
                        dynamic = dynamic,
                        onMode = { mode = it; prefs.edit().putInt("mode", it).apply() },
                        onPalette = {
                            palette = it
                            dynamic = false
                            prefs.edit().putInt("palette", it).putBoolean("dynamic", false).apply()
                        },
                        onDynamic = { dynamic = it; prefs.edit().putBoolean("dynamic", it).apply() },
                    )
                }
            }
        }
    }
}

@Composable
fun SampleList(list: List<Sample>, pad: PaddingValues, preview: Boolean, onOpen: (Sample) -> Unit) {
    if (list.isEmpty()) {
        Box(Modifier.padding(pad).fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                "Heniz halanýan ýok. Nusganyň içinde ★ basyň.",
                modifier = Modifier.padding(32.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        return
    }
    LazyColumn(
        modifier = Modifier.padding(pad).fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(list, key = { it.id }) { s ->
            ElevatedCard(onClick = { onOpen(s) }, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(s.title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        s.desc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (preview) {
                        Spacer(Modifier.height(12.dp))
                        Box(Modifier.fillMaxWidth().consumeWindowInsets(WindowInsets.systemBars)) {
                            s.preview()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DetailScreen(
    s: Sample,
    isDark: Boolean,
    fav: Boolean,
    onFav: () -> Unit,
    onBack: () -> Unit,
    onToggleDark: () -> Unit,
) {
    val ctx = LocalContext.current
    val clip = LocalClipboardManager.current
    val src = remember(s.file) { loadSource(ctx, s.file) }
    val cs = MaterialTheme.colorScheme
    val boxShape = RoundedCornerShape(24.dp)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(s.title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(onClick = onFav) {
                        Icon(
                            Icons.Filled.Star,
                            contentDescription = null,
                            tint = if (fav) Color(0xFFFFB300) else cs.onSurfaceVariant,
                        )
                    }
                },
            )
        },
    ) { pad ->
        Column(
            Modifier.padding(pad).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(s.desc, color = cs.onSurfaceVariant)
            Row {
                FilterChip(
                    selected = isDark,
                    onClick = onToggleDark,
                    label = { Text("Garaňky režim") },
                )
            }
            Text("Görnüş", style = MaterialTheme.typography.titleSmall, color = cs.primary)
            if (s.isTemplate) {
                Box(
                    Modifier.fillMaxWidth().height(560.dp)
                        .clip(boxShape)
                        .border(1.dp, cs.outlineVariant, boxShape)
                        .background(cs.background)
                        .consumeWindowInsets(WindowInsets.systemBars)
                ) { s.preview() }
            } else {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = cs.surface,
                    border = BorderStroke(1.dp, cs.outlineVariant),
                ) {
                    Box(Modifier.padding(16.dp).consumeWindowInsets(WindowInsets.systemBars)) {
                        s.preview()
                    }
                }
            }

            Text("Kotlin kody", style = MaterialTheme.typography.titleSmall, color = cs.primary)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    clip.setText(AnnotatedString(src.second))
                    Toast.makeText(ctx, "Kod göçürildi", Toast.LENGTH_SHORT).show()
                }) { Text("Göçür") }
                FilledTonalButton(onClick = {
                    val i = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, s.file)
                        putExtra(Intent.EXTRA_TEXT, src.second)
                    }
                    ctx.startActivity(Intent.createChooser(i, s.file))
                }) { Text("Paýlaş / sakla") }
            }
            CodeBlock(src.first, Modifier.fillMaxWidth())
            Text(
                "Göçürmekde importlar hem goşulýar.",
                style = MaterialTheme.typography.bodySmall,
                color = cs.onSurfaceVariant,
            )
        }
    }
}

@Composable
fun ThemeScreen(
    pad: PaddingValues,
    mode: Int,
    palette: Int,
    dynamic: Boolean,
    onMode: (Int) -> Unit,
    onPalette: (Int) -> Unit,
    onDynamic: (Boolean) -> Unit,
) {
    val cs = MaterialTheme.colorScheme
    Column(
        Modifier.padding(pad).verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Esasy reňk", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Palettes.forEachIndexed { i, p ->
                val selected = i == palette && !dynamic
                Box(
                    Modifier.size(40.dp)
                        .clip(CircleShape)
                        .background(p.seed)
                        .then(if (selected) Modifier.border(3.dp, cs.onSurface, CircleShape) else Modifier)
                        .clickable { onPalette(i) }
                )
            }
        }

        Text("Režim", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Ulgam", "Ýagty", "Garaňky").forEachIndexed { i, t ->
                FilterChip(selected = mode == i, onClick = { onMode(i) }, label = { Text(t) })
            }
        }

        val canDynamic = Build.VERSION.SDK_INT >= 31
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Dynamic color", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Fon suratdan reňk (Android 12+)",
                    style = MaterialTheme.typography.bodySmall,
                    color = cs.onSurfaceVariant,
                )
            }
            Switch(checked = dynamic, onCheckedChange = onDynamic, enabled = canDynamic)
        }

        Text("Önünden görmek", style = MaterialTheme.typography.titleMedium)
        ElevatedCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ButtonsDemo()
                ChipsDemo()
            }
        }
    }
}
