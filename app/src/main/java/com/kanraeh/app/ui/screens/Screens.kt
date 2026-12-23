package com.kanraeh.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.kanraeh.app.companion.Prompt
import com.kanraeh.app.companion.PromptAction
import com.kanraeh.app.core.FactorKeys
import com.kanraeh.app.core.Time
import com.kanraeh.app.pain.HeadRegion
import com.kanraeh.app.pain.PainLevel
import com.kanraeh.app.patterns.PatternResult
import com.kanraeh.app.stories.StoryCard
import com.kanraeh.app.ui.components.BigIconButton
import com.kanraeh.app.ui.components.ButtonGrid
import com.kanraeh.app.ui.components.HeadOutlineSelector
import com.kanraeh.app.ui.components.KanraehEmblem
import com.kanraeh.app.ui.components.KanraehIcons
import com.kanraeh.app.ui.components.PainFaceIcon
import com.kanraeh.app.ui.components.SectionHeader
import com.kanraeh.app.ui.components.SoftCard
import com.kanraeh.app.ui.components.SoftIconButton
import com.kanraeh.app.ui.components.TintedCard

/**
 * MODULE: ui/screens - PURE screens. Each takes a State and an Actions object (see docs/SCREEN_CONTRACTS.md).
 * They never touch the database or other modules. Antigravity: restyle these freely, keep the parameters.
 */

// ---------------------------------------------------------------- Today
data class TodayState(
    val message: String, val prompt: Prompt?, val glassesToday: Int, val mealsToday: Int,
    val lastMood: String?, val songSuggestion: String?, val safetyNotes: List<String>
)
data class TodayActions(
    val onMigraine: () -> Unit, val onWater: () -> Unit, val onFood: () -> Unit,
    val onMood: () -> Unit, val onSleep: () -> Unit, val onAnswer: (PromptAction) -> Unit
)

@Composable
fun TodayScreen(s: TodayState, a: TodayActions) {
    Column(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero card: Avatar's question when active, otherwise calm companion greeting
            if (s.prompt != null) {
                TintedCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        KanraehEmblem(
                            size = 34.dp,
                            accent = MaterialTheme.colorScheme.primary,
                            softSurface = MaterialTheme.colorScheme.surface
                        )
                        Text(
                            text = "Checking in",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = s.prompt.text,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    ButtonGrid(s.prompt.options, 2, { it.label }) { a.onAnswer(it.action) }
                }
                if (s.message.isNotBlank()) {
                    SoftCard {
                        Text(
                            text = s.message,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                TintedCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        KanraehEmblem(
                            size = 34.dp,
                            accent = MaterialTheme.colorScheme.primary,
                            softSurface = MaterialTheme.colorScheme.surface
                        )
                        Text(
                            text = "Today",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = s.message,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Quick log row with consistent icons
            SectionHeader("Quick log", icon = KanraehIcons.Sun)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickLogTile("Water", KanraehIcons.Water, Modifier.weight(1f), a.onWater)
                QuickLogTile("Food", KanraehIcons.Food, Modifier.weight(1f), a.onFood)
                QuickLogTile("Mood", KanraehIcons.MoodFace, Modifier.weight(1f), a.onMood)
                QuickLogTile("Sleep", KanraehIcons.Sleep, Modifier.weight(1f), a.onSleep)
            }

            // Today so far summary
            SoftCard {
                Text(
                    text = "Today so far",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SummaryChip("Water", "${s.glassesToday}", Modifier.weight(1f))
                    SummaryChip("Meals", "${s.mealsToday}", Modifier.weight(1f))
                    SummaryChip("Mood", s.lastMood ?: "—", Modifier.weight(1f))
                }
            }

            s.songSuggestion?.let { suggestion ->
                SoftCard {
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            KanraehIcons.Music,
                            contentDescription = "Song suggestion",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(top = 2.dp).size(22.dp)
                        )
                        Text(suggestion, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            s.safetyNotes.forEach { note ->
                TintedCard(
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer,
                    borderColor = MaterialTheme.colorScheme.error.copy(alpha = 0.3f)
                ) {
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            KanraehIcons.Shield,
                            contentDescription = "Safety note",
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(top = 2.dp).size(22.dp)
                        )
                        Text(note, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

        // Giant "I have a migraine" button pinned in the exact same place
        Surface(
            color = MaterialTheme.colorScheme.background,
            tonalElevation = 0.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                BigIconButton(
                    label = "I have a migraine",
                    icon = KanraehIcons.MigraineCloud,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    onClick = a.onMigraine
                )
            }
        }
    }
}

@Composable
private fun QuickLogTile(
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .heightIn(min = 76.dp)
            .semantics { contentDescription = "Log $label" },
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun SummaryChip(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                value,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

// ---------------------------------------------------------------- Attack mode (dim)
data class AttackState(val message: String, val timeline: List<String>, val emergencyText: String?)
data class AttackActions(
    val onLevel: (PainLevel) -> Unit, val onRegion: (HeadRegion) -> Unit, val onUndo: () -> Unit,
    val onMedicine: () -> Unit, val onSomethingWrong: () -> Unit, val onDismissEmergency: () -> Unit
)

@Composable
fun AttackScreen(s: AttackState, a: AttackActions) {
    var recentLevel by remember { mutableStateOf<PainLevel?>(null) }
    var showHistory by remember { mutableStateOf(false) }

    val primaryLevels = remember {
        listOf(
            PainLevel.STARTING,
            PainLevel.MANAGEABLE,
            PainLevel.HURTING,
            PainLevel.VERY_HARD,
            PainLevel.UNBEARABLE,
            PainLevel.EASING
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Quiet reassurance line
        if (s.message.isNotBlank()) {
            Text(
                text = s.message,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Emergency card (only red-tinted element in attack mode)
        s.emergencyText?.let { emergency ->
            TintedCard(
                containerColor = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer,
                borderColor = MaterialTheme.colorScheme.error.copy(alpha = 0.5f)
            ) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        KanraehIcons.Alert,
                        contentDescription = "Urgent medical notice",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(26.dp)
                    )
                    Text(emergency, style = MaterialTheme.typography.titleMedium)
                }
                Button(
                    onClick = a.onDismissEmergency,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp)
                ) {
                    Text("OK", style = MaterialTheme.typography.labelLarge)
                }
            }
        }

        // 7 Pain levels with face icons — very large icon-led tiles, minimal reading
        Text(
            text = "Pain",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            primaryLevels.chunked(2).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row.forEach { level ->
                        PainLevelTile(
                            level = level,
                            selected = recentLevel == level,
                            modifier = Modifier.weight(1f).fillMaxHeight()
                        ) {
                            recentLevel = level
                            a.onLevel(level)
                        }
                    }
                }
            }
            // "It's gone" stands alone peacefully at full width
            PainLevelWideTile(
                level = PainLevel.GONE,
                selected = recentLevel == PainLevel.GONE
            ) {
                recentLevel = PainLevel.GONE
                a.onLevel(PainLevel.GONE)
            }
        }

        // Head outline selector
        Text(
            text = "Where",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        HeadOutlineSelector(onRegion = a.onRegion)

        // Quiet large icon-led action buttons
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            SoftIconButton(
                label = "Took medicine",
                icon = KanraehIcons.Medicine,
                modifier = Modifier.fillMaxWidth().heightIn(min = 60.dp),
                containerColor = MaterialTheme.colorScheme.surface,
                onClick = a.onMedicine
            )
            SoftIconButton(
                label = "Something is different",
                icon = KanraehIcons.Alert,
                modifier = Modifier.fillMaxWidth().heightIn(min = 60.dp),
                containerColor = MaterialTheme.colorScheme.surface,
                onClick = a.onSomethingWrong
            )
            SoftIconButton(
                label = "Undo",
                icon = KanraehIcons.Undo,
                modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                onClick = a.onUndo
            )
        }

        // Quiet collapsible tap history
        if (s.timeline.isNotEmpty()) {
            Surface(
                onClick = { showHistory = !showHistory },
                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "So far (${s.timeline.size})",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Icon(
                        imageVector = if (showHistory) KanraehIcons.ChevronUp else KanraehIcons.ChevronDown,
                        contentDescription = if (showHistory) "Hide timeline" else "Show timeline",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            AnimatedVisibility(
                visible = showHistory,
                enter = fadeIn(tween(240)) + expandVertically(tween(240)),
                exit = fadeOut(tween(200)) + shrinkVertically(tween(200))
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    s.timeline.forEach { line ->
                        Text(
                            text = line,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun PainLevelTile(
    level: PainLevel,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val bg by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
        animationSpec = tween(250, easing = FastOutSlowInEasing),
        label = "painBg"
    )
    val border by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
        animationSpec = tween(250, easing = FastOutSlowInEasing),
        label = "painBorder"
    )
    Surface(
        onClick = onClick,
        modifier = modifier.heightIn(min = 82.dp),
        shape = RoundedCornerShape(22.dp),
        color = bg,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(if (selected) 1.5.dp else 1.dp, border)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PainFaceIcon(
                level = level,
                size = 34.dp,
                tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = level.label,
                style = MaterialTheme.typography.labelLarge,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun PainLevelWideTile(
    level: PainLevel,
    selected: Boolean,
    onClick: () -> Unit
) {
    val bg by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
        animationSpec = tween(250, easing = FastOutSlowInEasing),
        label = "goneBg"
    )
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().heightIn(min = 66.dp),
        shape = RoundedCornerShape(22.dp),
        color = bg,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            PainFaceIcon(
                level = level,
                size = 32.dp,
                tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.width(14.dp))
            Text(level.label, style = MaterialTheme.typography.titleMedium)
        }
    }
}

// ---------------------------------------------------------------- My body (timeline)
data class TimelineItem(val ts: Long, val title: String, val detail: String = "")

@Composable
fun BodyScreen(entries: List<TimelineItem>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            SectionHeader(
                title = "My body, in order",
                subtitle = "Everything you tap stays private on your phone.",
                icon = KanraehIcons.BodyRipple
            )
        }
        if (entries.isEmpty()) {
            item {
                SoftCard {
                    Text(
                        "Nothing logged yet.",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        "Everything you tap appears here gently with its time.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        items(entries.size) { i ->
            val row = entries[i]
            val showDay = i == 0 || Time.fmtDate(entries[i - 1].ts) != Time.fmtDate(row.ts)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (showDay) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier.padding(top = if (i == 0) 4.dp else 10.dp)
                    ) {
                        Text(
                            text = Time.fmtDate(row.ts),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.7f))
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(row.title, style = MaterialTheme.typography.bodyLarge)
                            if (row.detail.isNotBlank()) {
                                Text(
                                    row.detail,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Text(
                            text = Time.fmtTime(row.ts),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        item { Spacer(Modifier.height(16.dp)) }
    }
}

// ---------------------------------------------------------------- Patterns & Story Cards
@Composable
fun PatternsScreen(patterns: PatternResult, stories: List<StoryCard>, issueStories: List<StoryCard>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionHeader(
                title = "What I'm noticing",
                subtitle = "Learned quietly from your own entries.",
                icon = KanraehIcons.Patterns
            )
        }
        if (!patterns.enoughData) {
            item {
                SoftCard {
                    Text(
                        text = "Building your picture",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        text = "Not enough attacks logged yet (${patterns.totalAttacks}). Patterns appear after about 3.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        repeat(3) { idx ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(
                                        if (idx < patterns.totalAttacks) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.surfaceVariant
                                    )
                            )
                        }
                    }
                }
            }
        }
        patterns.patterns.forEach { p ->
            item {
                val ratio = if (p.total > 0) (p.hits.toFloat() / p.total.toFloat()).coerceIn(0f, 1f) else 0f
                SoftCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = FactorKeys.label(p.factor).replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.titleSmall,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Text(
                                text = p.confidence.name.lowercase().replaceFirstChar { it.uppercase() },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Text(
                        text = "Came before ${p.hits} of ${p.total} attacks",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(ratio)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(4.dp))
                                .background(MaterialTheme.colorScheme.primary)
                        )
                    }
                }
            }
        }

        item {
            SectionHeader(
                title = "Story cards",
                subtitle = "What happened, what it may mean, and gentle ideas.",
                icon = KanraehIcons.Book
            )
        }
        val allStories = stories + issueStories
        if (allStories.isEmpty()) {
            item {
                SoftCard {
                    Text(
                        text = "Your stories will appear here as you log attacks, moods, cravings, or cycles.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            items(allStories) { StoryCardView(it) }
        }
        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
fun StoryCardView(c: StoryCard) {
    var evidence by remember { mutableStateOf(false) }
    SoftCard {
        Text(c.title, style = MaterialTheme.typography.titleMedium)

        if (c.steps.isNotEmpty()) {
            Text(
                text = "What happened",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                c.steps.forEachIndexed { idx, step ->
                    Row(
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 6.dp)
                                    .size(9.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary)
                            )
                            if (idx < c.steps.lastIndex) {
                                Box(
                                    modifier = Modifier
                                        .width(2.dp)
                                        .weight(1f)
                                        .padding(top = 3.dp)
                                        .background(MaterialTheme.colorScheme.outlineVariant)
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f).padding(bottom = 4.dp)) {
                            Text(
                                text = step.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(step.text, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }

        if (c.mayMean.isNotEmpty()) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "What it may mean",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    c.mayMean.forEach { line ->
                        Text(line, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

        if (c.tryNext.isNotEmpty()) {
            Text(
                text = "What you could try next time",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                c.tryNext.forEach { tip ->
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 8.dp)
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary)
                        )
                        Text(tip, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        Text(
            text = c.doctorNote,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Surface(
            onClick = { evidence = !evidence },
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        KanraehIcons.Book,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (evidence) "Hide the evidence" else "See the evidence",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
                Icon(
                    imageVector = if (evidence) KanraehIcons.ChevronUp else KanraehIcons.ChevronDown,
                    contentDescription = if (evidence) "Collapse evidence" else "Expand evidence",
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        AnimatedVisibility(
            visible = evidence,
            enter = fadeIn(tween(240)) + expandVertically(tween(240)),
            exit = fadeOut(tween(200)) + shrinkVertically(tween(200))
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        c.evidenceNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    c.science.forEach {
                        Text(it, style = MaterialTheme.typography.bodySmall)
                    }
                    c.sources.forEach {
                        Text(
                            "Source: $it",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

// ---------------------------------------------------------------- Lock
@Composable
fun LockScreen(onUnlock: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        KanraehEmblem(
            size = 84.dp,
            accent = MaterialTheme.colorScheme.primary,
            softSurface = MaterialTheme.colorScheme.surface
        )
        Spacer(Modifier.height(20.dp))
        Text("Kanraeh", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(6.dp))
        Text(
            text = "Private, calm, and always offline.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(28.dp))
        BigIconButton(
            label = "Unlock",
            icon = KanraehIcons.Lock,
            onClick = onUnlock
        )
    }
}
