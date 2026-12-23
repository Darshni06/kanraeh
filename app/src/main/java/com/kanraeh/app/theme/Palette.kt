package com.kanraeh.app.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kanraeh.app.companion.CompanionSettings
import org.json.JSONObject

/** MODULE: theme - six calm built-in palettes + one custom palette the user edits. Attack mode always dims whichever she chose. */
data class Palette(val id: String, val name: String, val bg: Color, val card: Color, val accent: Color, val text: Color, val dark: Boolean)

object Palettes {
    val all = listOf(
        Palette("dusk_lavender", "Dusk Lavender", Color(0xFF282534), Color(0xFF353146), Color(0xFFB5A4D6), Color(0xFFE5E0EE), true),
        Palette("sage_calm", "Sage Calm", Color(0xFFE9EEE6), Color(0xFFD9E3D4), Color(0xFF55755D), Color(0xFF28362B), false),
        Palette("warm_sand", "Warm Sand", Color(0xFFF1E9DE), Color(0xFFE5D8C6), Color(0xFF8F6248), Color(0xFF3B2D24), false),
        Palette("ocean_mist", "Ocean Mist", Color(0xFFE0EBEC), Color(0xFFCCE0E2), Color(0xFF427780), Color(0xFF1E3236), false),
        Palette("rose_quartz", "Rose Quartz", Color(0xFFF2E4E5), Color(0xFFE7D3D5), Color(0xFF965E68), Color(0xFF3F2328), false),
        Palette("midnight_teal", "Midnight Teal", Color(0xFF1B272B), Color(0xFF26363B), Color(0xFF82B5B7), Color(0xFFD9E5E5), true)
    )
    fun byId(id: String) = all.firstOrNull { it.id == id } ?: all.first()
}

/** Attack mode: always dark and low-contrast-glare, tinted softly by her accent colour. */
fun Palette.dimmed(): Palette {
    val base = Color(0xFF14181A)
    return copy(
        bg = base,
        card = lerp(base, accent, 0.11f),
        accent = lerp(accent, base, 0.42f),
        text = Color(0xFFB4BFC1),
        dark = true
    )
}

class PaletteStore(private val s: CompanionSettings) {
    fun current(): Palette {
        if (s.paletteId == "custom") parseCustom()?.let { return it }
        return Palettes.byId(s.paletteId)
    }
    fun select(id: String) { s.paletteId = id }

    /** Colours are hex strings like "#2E2B3A". Invalid input is ignored. */
    fun saveCustom(bg: String, card: String, accent: String, text: String, dark: Boolean): Boolean = try {
        parse(bg); parse(card); parse(accent); parse(text)
        s.customPalette = JSONObject().put("bg", bg).put("card", card).put("accent", accent).put("text", text).put("dark", dark).toString()
        s.paletteId = "custom"; true
    } catch (e: Exception) { false }

    fun customOrDefault(): Palette = parseCustom() ?: Palettes.all.first().copy(id = "custom", name = "Custom")

    private fun parseCustom(): Palette? = try {
        val o = JSONObject(s.customPalette)
        Palette("custom", "Custom", parse(o.getString("bg")), parse(o.getString("card")), parse(o.getString("accent")), parse(o.getString("text")), o.getBoolean("dark"))
    } catch (e: Exception) { null }

    private fun parse(hex: String): Color = Color(android.graphics.Color.parseColor(hex.trim()))
}

val LocalPalette = staticCompositionLocalOf { Palettes.all.first() }

val KanraehShapes = Shapes(
    extraSmall = RoundedCornerShape(12.dp),
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

val KanraehTypography = Typography(
    headlineMedium = TextStyle(fontSize = 28.sp, lineHeight = 36.sp, fontWeight = FontWeight.Medium, letterSpacing = (-0.2).sp),
    headlineSmall = TextStyle(fontSize = 23.sp, lineHeight = 31.sp, fontWeight = FontWeight.Medium),
    titleLarge = TextStyle(fontSize = 20.sp, lineHeight = 28.sp, fontWeight = FontWeight.Medium),
    titleMedium = TextStyle(fontSize = 18.sp, lineHeight = 26.sp, fontWeight = FontWeight.Medium),
    titleSmall = TextStyle(fontSize = 15.sp, lineHeight = 22.sp, fontWeight = FontWeight.SemiBold),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.Normal),
    bodyMedium = TextStyle(fontSize = 15.sp, lineHeight = 22.sp, fontWeight = FontWeight.Normal),
    bodySmall = TextStyle(fontSize = 13.sp, lineHeight = 19.sp, fontWeight = FontWeight.Normal),
    labelLarge = TextStyle(fontSize = 15.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium),
    labelMedium = TextStyle(fontSize = 13.sp, lineHeight = 18.sp, fontWeight = FontWeight.Medium),
    labelSmall = TextStyle(fontSize = 11.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium)
)

@Composable
fun KanraehTheme(p: Palette, content: @Composable () -> Unit) {
    val onAccent = if (p.dark) p.bg else lerp(p.bg, Color(0xFFF7F4F0), 0.55f)
    val primaryContainer = lerp(p.card, p.accent, if (p.dark) 0.28f else 0.24f)
    val secondaryContainer = lerp(p.card, p.accent, if (p.dark) 0.16f else 0.14f)
    val surfaceVariant = lerp(p.card, p.bg, 0.42f)
    val onSurfaceVariant = lerp(p.text, p.bg, 0.28f)
    val outline = lerp(p.text, p.bg, 0.72f)
    val outlineVariant = lerp(p.text, p.bg, 0.84f)
    // Soft muted rose-terracotta emergency tones — serious without harsh glare
    val emergencyContainer = lerp(p.card, Color(0xFF9C5356), if (p.dark) 0.34f else 0.22f)
    val onEmergencyContainer = p.text
    val emergencyAccent = lerp(Color(0xFFA85E62), p.text, if (p.dark) 0.25f else 0.0f)

    val scheme = if (p.dark) darkColorScheme(
        primary = p.accent,
        onPrimary = onAccent,
        primaryContainer = primaryContainer,
        onPrimaryContainer = p.text,
        secondary = onSurfaceVariant,
        onSecondary = p.bg,
        secondaryContainer = secondaryContainer,
        onSecondaryContainer = p.text,
        tertiary = lerp(p.accent, p.text, 0.25f),
        background = p.bg,
        onBackground = p.text,
        surface = p.card,
        onSurface = p.text,
        surfaceVariant = surfaceVariant,
        onSurfaceVariant = onSurfaceVariant,
        outline = outline,
        outlineVariant = outlineVariant,
        error = emergencyAccent,
        onError = p.bg,
        errorContainer = emergencyContainer,
        onErrorContainer = onEmergencyContainer
    ) else lightColorScheme(
        primary = p.accent,
        onPrimary = onAccent,
        primaryContainer = primaryContainer,
        onPrimaryContainer = p.text,
        secondary = onSurfaceVariant,
        onSecondary = p.bg,
        secondaryContainer = secondaryContainer,
        onSecondaryContainer = p.text,
        tertiary = lerp(p.accent, p.text, 0.25f),
        background = p.bg,
        onBackground = p.text,
        surface = p.card,
        onSurface = p.text,
        surfaceVariant = surfaceVariant,
        onSurfaceVariant = onSurfaceVariant,
        outline = outline,
        outlineVariant = outlineVariant,
        error = emergencyAccent,
        onError = onAccent,
        errorContainer = emergencyContainer,
        onErrorContainer = onEmergencyContainer
    )
    CompositionLocalProvider(LocalPalette provides p) {
        MaterialTheme(
            colorScheme = scheme,
            shapes = KanraehShapes,
            typography = KanraehTypography,
            content = content
        )
    }
}
