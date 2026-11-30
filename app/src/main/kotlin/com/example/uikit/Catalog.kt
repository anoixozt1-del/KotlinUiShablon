package com.example.uikit

import androidx.compose.runtime.Composable

/** file = assets-daky .kt faýl (demos/ bukjasy): şol bir faýl hem preview, hem kod. */
class Sample(
    val id: String,
    val title: String,
    val desc: String,
    val isTemplate: Boolean,
    val file: String,
    val preview: @Composable () -> Unit,
)

val Components: List<Sample> = listOf(
    Sample("buttons", "Düwmeler", "Filled, tonal, outlined, text, elevated", false, "ButtonsDemo.kt") { ButtonsDemo() },
    Sample("cards", "Kartlar", "Elevated, filled, outlined", false, "CardsDemo.kt") { CardsDemo() },
    Sample("topbar", "Ýokarky panel", "CenterAlignedTopAppBar", false, "TopBarDemo.kt") { TopBarDemo() },
    Sample("navbar", "Aşaky nawigasiýa", "NavigationBar", false, "NavBarDemo.kt") { NavBarDemo() },
    Sample("fab", "FAB düwmeler", "Small, regular, extended", false, "FabDemo.kt") { FabDemo() },
    Sample("textfield", "Tekst meýdançalary", "Outlined we filled", false, "TextFieldDemo.kt") { TextFieldDemo() },
    Sample("chips", "Çipler", "Assist, filter, suggestion", false, "ChipsDemo.kt") { ChipsDemo() },
    Sample("controls", "Saýlaýjylar", "Switch, checkbox, radio, slider", false, "ControlsDemo.kt") { ControlsDemo() },
    Sample("listitem", "Sanaw elementleri", "ListItem + bölüji", false, "ListItemDemo.kt") { ListItemDemo() },
    Sample("dialog", "Dialog", "AlertDialog", false, "DialogDemo.kt") { DialogDemo() },
    Sample("progress", "Progres", "Linear we circular", false, "ProgressDemo.kt") { ProgressDemo() },
    Sample("tabs", "Tablar", "TabRow", false, "TabsDemo.kt") { TabsDemo() },
)

val Templates: List<Sample> = listOf(
    Sample("login", "Giriş (Login)", "E-poçta, parol, düwmeler", true, "LoginTemplate.kt") { LoginTemplate() },
    Sample("profile", "Profil", "Awatar, statistika, düwmeler", true, "ProfileTemplate.kt") { ProfileTemplate() },
    Sample("settings", "Sazlamalar", "Bölümler, switch, ListItem", true, "SettingsTemplate.kt") { SettingsTemplate() },
    Sample("home", "Baş sahypa (Feed)", "TopBar + kartlar + NavigationBar", true, "HomeTemplate.kt") { HomeTemplate() },
    Sample("chat", "Çat", "Habar köpürjikleri + giriş meýdany", true, "ChatTemplate.kt") { ChatTemplate() },
    Sample("dashboard", "Dashboard", "Statistika kartlary, diagramma", true, "DashboardTemplate.kt") { DashboardTemplate() },
)

val AllSamples: List<Sample> = Components + Templates
