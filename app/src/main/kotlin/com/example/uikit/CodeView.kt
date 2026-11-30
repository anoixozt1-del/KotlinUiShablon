package com.example.uikit

import android.content.Context
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Returns (görkezmek üçin kod, göçürmek üçin doly kod [importlar bilen]). */
fun loadSource(ctx: Context, file: String): Pair<String, String> {
    val raw = try {
        ctx.assets.open(file).bufferedReader().use { it.readText() }
    } catch (e: Exception) {
        "// " + file + " tapylmady"
    }
    val lines = raw.lines()
    val shown = lines
        .filterNot { it.startsWith("package ") || it.startsWith("import ") || it.startsWith("@file:") }
        .joinToString("\n").trim()
    val full = lines.filterNot { it.startsWith("package ") }.joinToString("\n").trim()
    return shown to full
}

private val Keywords = setOf(
    "fun", "val", "var", "if", "else", "true", "false", "null", "return",
    "when", "for", "in", "is", "object", "class", "private", "import", "package"
)

private val TokenRegex = Regex(
    "(//[^\\n]*)|(\"(?:[^\"\\\\]|\\\\.)*\")|(@\\w+)|(\\b\\d+(?:\\.\\d+)?f?\\b)|(\\b[A-Za-z_]\\w*\\b)"
)

fun highlight(
    code: String,
    keyword: Color,
    string: Color,
    comment: Color,
    annotation: Color,
    number: Color,
    type: Color,
): AnnotatedString = buildAnnotatedString {
    var last = 0
    for (m in TokenRegex.findAll(code)) {
        append(code.substring(last, m.range.first))
        val t = m.value
        val color: Color? = when {
            m.groups[1] != null -> comment
            m.groups[2] != null -> string
            m.groups[3] != null -> annotation
            m.groups[4] != null -> number
            t in Keywords -> keyword
            t[0].isUpperCase() -> type
            else -> null
        }
        if (color == null) {
            append(t)
        } else {
            withStyle(SpanStyle(color = color)) { append(t) }
        }
        last = m.range.last + 1
    }
    append(code.substring(last))
}

@Composable
fun CodeBlock(code: String, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    val text = highlight(
        code,
        keyword = cs.primary,
        string = cs.tertiary,
        comment = cs.outline,
        annotation = cs.secondary,
        number = cs.tertiary,
        type = cs.secondary,
    )
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = cs.surfaceContainerHighest,
    ) {
        Box(Modifier.horizontalScroll(rememberScrollState()).padding(16.dp)) {
            Text(
                text = text,
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp,
                lineHeight = 18.sp,
                softWrap = false,
                color = cs.onSurface,
            )
        }
    }
}
