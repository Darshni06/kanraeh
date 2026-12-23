package com.kanraeh.app.ui.screens

import android.graphics.Bitmap
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.kanraeh.app.theme.Palette
import com.kanraeh.app.ui.components.ButtonGrid
import com.kanraeh.app.ui.components.KanraehIcons
import com.kanraeh.app.ui.components.SectionHeader
import com.kanraeh.app.ui.components.SelectableTile
import com.kanraeh.app.ui.components.SoftButton
import com.kanraeh.app.ui.components.SoftCard
import com.kanraeh.app.ui.components.SoftIconButton
import com.kanraeh.app.ui.components.TintedCard

/** MODULE: ui/screens - "Me": colours, avatar, companion settings, permissions, logs, privacy, knowledge, report. Pure UI. */
data class PermState(val label: String, val granted: Boolean, val why: String, val onOpen: () -> Unit)

data class MeState(
    val palettes: List<Palette>, val selectedPaletteId: String, val custom: Palette,
    val companionEnabled: Boolean, val stillMode: Boolean, val dailyCap: Int,
    val lockEnabled: Boolean, val secureScreen: Boolean, val takesEstrogen: Boolean,
    val futureNote: String, val onlineAvatarAllowed: Boolean, val avatarPreview: Bitmap?,
    val permissions: List<PermState>, val kbVersion: String, val kbImported: Boolean, val kbPlaceholder: Boolean,
    val overuseNotes: List<String>, val status: String?
)

data class MeActions(
    val onPalette: (String) -> Unit, val onCustomPalette: (bg: String, card: String, accent: String, text: String, dark: Boolean) -> Unit,
    val onCompanion: (Boolean) -> Unit, val onStill: (Boolean) -> Unit, val onCap: (Int) -> Unit,
    val onLock: (Boolean) -> Unit, val onSecure: (Boolean) -> Unit, val onEstrogen: (Boolean) -> Unit,
    val onFutureNote: (String) -> Unit, val onOnlineAvatar: (Boolean) -> Unit,
    val onPickPhoto: (hairStyle: Int) -> Unit, val onResetAvatar: () -> Unit,
    val onPeriod: () -> Unit, val onAura: () -> Unit, val onCraving: (String) -> Unit,
    val onMeds: () -> Unit, val onLab: () -> Unit, val onHair: () -> Unit, val onAcne: (Int) -> Unit,
    val onBackup: () -> Unit, val onRestore: () -> Unit, val onImportKnowledge: () -> Unit, val onReport: () -> Unit,
    val onVivoHelp: () -> Unit
)

@Composable
private fun SwitchRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
private fun PaletteSwatchCard(
    palette: Palette,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val borderColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
        animationSpec = tween(240, easing = FastOutSlowInEasing),
        label = "swatchBorder"
    )
    val bgColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
        animationSpec = tween(240, easing = FastOutSlowInEasing),
        label = "swatchBg"
    )
    Surface(
        onClick = onClick,
        modifier = modifier
            .heightIn(min = 76.dp)
            .semantics { contentDescription = "${palette.name} theme${if (selected) ", selected" else ""}" },
        shape = RoundedCornerShape(20.dp),
        color = bgColor,
        border = BorderStroke(if (selected) 2.dp else 1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    SwatchDot(palette.bg)
                    SwatchDot(palette.card)
                    SwatchDot(palette.accent)
                    SwatchDot(palette.text)
                }
                if (selected) {
                    Icon(
                        imageVector = KanraehIcons.Check,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Text(
                text = palette.name,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun SwatchDot(color: Color) {
    Box(
        modifier = Modifier
            .size(16.dp)
            .clip(CircleShape)
            .background(color)
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), CircleShape)
    )
}

@Composable
private fun HexColorField(value: String, onValueChange: (String) -> Unit, label: String) {
    val parsed = remember(value) {
        try { Color(android.graphics.Color.parseColor(value.trim())) } catch (_: Exception) { null }
    }
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        shape = RoundedCornerShape(18.dp),
        trailingIcon = {
            if (parsed != null) {
                SwatchDot(parsed)
            }
        },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun MeScreen(s: MeState, a: MeActions) {
    var hairStyle by remember { mutableStateOf(1) }
    var bg by remember { mutableStateOf(hex(s.custom.bg)) }
    var card by remember { mutableStateOf(hex(s.custom.card)) }
    var accent by remember { mutableStateOf(hex(s.custom.accent)) }
    var text by remember { mutableStateOf(hex(s.custom.text)) }
    var customDark by remember { mutableStateOf(s.custom.dark) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        s.status?.let {
            TintedCard(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ) {
                Text(it, style = MaterialTheme.typography.bodyMedium)
            }
        }
        s.overuseNotes.forEach {
            TintedCard(
                containerColor = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer,
                borderColor = MaterialTheme.colorScheme.error.copy(alpha = 0.35f)
            ) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        KanraehIcons.Shield,
                        contentDescription = "Safety note",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(top = 2.dp).size(20.dp)
                    )
                    Text(it, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        SectionHeader("Log something", icon = KanraehIcons.Calendar)
        ButtonGrid(
            listOf(
                "Period started" to a.onPeriod,
                "Aura" to a.onAura,
                "Craving sweet" to { a.onCraving("sweet") },
                "Craving salt" to { a.onCraving("salt") },
                "Medicine" to a.onMeds,
                "Lab result" to a.onLab,
                "Hair check" to a.onHair,
                "Acne today" to { a.onAcne(2) }
            ),
            2,
            { it.first }
        ) { it.second() }

        SectionHeader(
            title = "Colours",
            subtitle = "Six calm themes, or make your own.",
            icon = KanraehIcons.Patterns
        )
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            s.palettes.chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    row.forEach { palette ->
                        PaletteSwatchCard(
                            palette = palette,
                            selected = palette.id == s.selectedPaletteId,
                            modifier = Modifier.weight(1f)
                        ) { a.onPalette(palette.id) }
                    }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
        SoftCard {
            Text(
                text = if (s.selectedPaletteId == "custom") "Custom colours (active)" else "Make your own (hex colours)",
                style = MaterialTheme.typography.titleSmall
            )
            HexColorField(bg, { bg = it }, "Background")
            HexColorField(card, { card = it }, "Cards")
            HexColorField(accent, { accent = it }, "Buttons")
            HexColorField(text, { text = it }, "Text")
            SwitchRow("Dark style", customDark) { customDark = it }
            SoftButton("Use my colours", Modifier.fillMaxWidth()) { a.onCustomPalette(bg, card, accent, text, customDark) }
        }

        SectionHeader("My avatar", icon = KanraehIcons.Me)
        SoftCard {
            s.avatarPreview?.let { bmp ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                ) {
                    Box(
                        modifier = Modifier.padding(vertical = 14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            bitmap = bmp.asImageBitmap(),
                            contentDescription = "Your companion avatar",
                            modifier = Modifier.height(150.dp)
                        )
                    }
                }
            }
            Text("Hair style", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                listOf("Short" to 0, "Long" to 1, "Bun" to 2).forEach { (label, style) ->
                    SelectableTile(
                        label = label,
                        selected = style == hairStyle,
                        modifier = Modifier.weight(1f)
                    ) { hairStyle = style }
                }
            }
            SwitchRow(
                "Allow one-time online creation (your photo is sent once, then deleted)",
                s.onlineAvatarAllowed,
                a.onOnlineAvatar
            )
            SoftButton("Create from my photo", Modifier.fillMaxWidth()) { a.onPickPhoto(hairStyle) }
            SoftButton("Reset avatar", Modifier.fillMaxWidth(), a.onResetAvatar)
        }

        SectionHeader("Companion", icon = KanraehIcons.Sun)
        SoftCard {
            SwitchRow("Avatar walks in to ask me things", s.companionEnabled, a.onCompanion)
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            SwitchRow("Still mode (no walking or motion)", s.stillMode, a.onStill)
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(
                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Asks at most ${s.dailyCap} times a day",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    onClick = { a.onCap(s.dailyCap - 1) },
                    modifier = Modifier.size(52.dp).semantics { contentDescription = "Decrease daily check-ins" },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(KanraehIcons.Minus, contentDescription = null, modifier = Modifier.size(20.dp))
                    }
                }
                Surface(
                    onClick = { a.onCap(s.dailyCap + 1) },
                    modifier = Modifier.size(52.dp).semantics { contentDescription = "Increase daily check-ins" },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(KanraehIcons.Plus, contentDescription = null, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }

        SectionHeader("Permissions it needs", icon = KanraehIcons.Shield)
        s.permissions.forEach { p ->
            SoftCard {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = if (p.granted) KanraehIcons.Check else KanraehIcons.CircleOutline,
                        contentDescription = if (p.granted) "Granted" else "Not granted",
                        tint = if (p.granted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(p.label, style = MaterialTheme.typography.titleSmall)
                }
                Text(
                    p.why,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (!p.granted) SoftButton("Open settings", Modifier.fillMaxWidth(), p.onOpen)
            }
        }
        SoftButton("Vivo: keep Kanraeh running (autostart)", Modifier.fillMaxWidth(), a.onVivoHelp)

        SectionHeader("Private", icon = KanraehIcons.Lock)
        SoftCard {
            SwitchRow("Lock with fingerprint or phone PIN", s.lockEnabled, a.onLock)
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            SwitchRow("Hide from screenshots and recent apps", s.secureScreen, a.onSecure)
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            SwitchRow("I take an estrogen-containing pill", s.takesEstrogen, a.onEstrogen)
            OutlinedTextField(
                value = s.futureNote,
                onValueChange = a.onFutureNote,
                label = { Text("A note to myself for hard attacks") },
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            )
            SoftIconButton("Save encrypted backup file", KanraehIcons.Shield, Modifier.fillMaxWidth(), onClick = a.onBackup)
            SoftIconButton("Restore from backup file", KanraehIcons.Undo, Modifier.fillMaxWidth(), onClick = a.onRestore)
        }

        SectionHeader("Knowledge", icon = KanraehIcons.Book)
        SoftCard {
            Text(
                text = "Version: ${s.kbVersion}${if (s.kbImported) " (imported)" else " (built-in)"}${if (s.kbPlaceholder) "  - placeholder content" else ""}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            SoftButton("Import knowledge file", Modifier.fillMaxWidth(), a.onImportKnowledge)
        }

        SectionHeader("For my doctor", icon = KanraehIcons.Document)
        SoftIconButton("Create summary PDF", KanraehIcons.Document, Modifier.fillMaxWidth(), onClick = a.onReport)
        Spacer(Modifier.height(16.dp))
    }
}

private fun hex(c: Color): String = "#%06X".format(0xFFFFFF and c.toArgb())
