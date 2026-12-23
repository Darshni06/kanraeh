package com.kanraeh.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.kanraeh.app.core.Mood
import com.kanraeh.app.cycle.HairAreas
import com.kanraeh.app.food.Food
import com.kanraeh.app.food.FoodDatabase
import com.kanraeh.app.meds.MedClass
import com.kanraeh.app.safety.RedFlag

/** MODULE: ui/components - input dialogs. Each is pure UI: it reports a choice through a lambda. */

@Composable
private fun Pop(
    title: String,
    onDismiss: () -> Unit,
    confirmLabel: String? = null,
    confirmEnabled: Boolean = true,
    onConfirm: () -> Unit = {},
    content: @Composable () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(28.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        titleContentColor = MaterialTheme.colorScheme.onSurface,
        textContentColor = MaterialTheme.colorScheme.onSurface,
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(
                Modifier
                    .heightIn(max = 460.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) { content() }
        },
        confirmButton = {
            if (confirmLabel != null) {
                Button(
                    onClick = onConfirm,
                    enabled = confirmEnabled,
                    modifier = Modifier.heightIn(min = 52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp)
                ) { Text(confirmLabel) }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss, modifier = Modifier.heightIn(min = 52.dp)) {
                Text("Close", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    )
}

@Composable
fun FoodPickerDialog(
    foods: FoodDatabase, favorites: List<Food>,
    onPick: (String) -> Unit, onCustom: (String, List<String>) -> Unit, onDismiss: () -> Unit
) {
    var q by remember { mutableStateOf("") }
    var adding by remember { mutableStateOf(false) }
    var tags by remember { mutableStateOf(setOf<String>()) }
    val results = foods.search(q)
    Pop(
        title = "What did you eat or drink?",
        onDismiss = onDismiss,
        confirmLabel = if (adding && q.isNotBlank()) "Save" else null,
        onConfirm = { onCustom(q, tags.toList()) }
    ) {
        OutlinedTextField(
            value = q,
            onValueChange = { q = it; adding = false },
            label = { Text("Type a few letters") },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        )
        if (q.isBlank() && favorites.isNotEmpty()) {
            Text("Your usual foods", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            ButtonGrid(favorites, 2, { it.name }) { onPick(it.id) }
        }
        if (q.isNotBlank()) {
            if (results.isNotEmpty()) {
                ButtonGrid(results, 2, { it.name }) { onPick(it.id) }
            }
            if (!adding) SoftButton("Not here. Add \"$q\"", Modifier.fillMaxWidth()) { adding = true }
        }
        if (adding) {
            Text("What is it like? (pick any)", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            FoodDatabase.TAG_LABELS.entries.toList().chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    row.forEach { entry ->
                        SelectableTile(
                            label = entry.value,
                            selected = entry.key in tags,
                            modifier = Modifier.weight(1f)
                        ) {
                            tags = if (entry.key in tags) tags - entry.key else tags + entry.key
                        }
                    }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun MoodDialog(onPick: (Mood, String?) -> Unit, onDismiss: () -> Unit) {
    var song by remember { mutableStateOf("") }
    Pop("How are you feeling?", onDismiss) {
        Mood.values().toList().chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                row.forEach { mood ->
                    Surface(
                        onClick = { onPick(mood, song.ifBlank { null }) },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            MoodFaceIcon(mood = mood, size = 24.dp, tint = MaterialTheme.colorScheme.primary)
                            Text(mood.label, style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
        OutlinedTextField(
            value = song,
            onValueChange = { song = it },
            label = { Text("Song you're listening to (optional)") },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun SleepDialog(onPick: (Double) -> Unit, onDismiss: () -> Unit) {
    Pop("How long did you sleep?", onDismiss) {
        ButtonGrid(
            listOf("Under 5 h" to 4.0, "5 to 6 h" to 5.5, "7 to 8 h" to 7.5, "9 h or more" to 9.5),
            2,
            { it.first }
        ) { onPick(it.second) }
    }
}

@Composable
fun MedDialog(onSave: (String, MedClass, String) -> Unit, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var dose by remember { mutableStateOf("") }
    Pop("Medicine taken", onDismiss) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = dose,
            onValueChange = { dose = it },
            label = { Text("Dose (optional)") },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = if (name.isBlank()) "Type the medicine name, then tap its kind" else "Tap the kind to save",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ButtonGrid(MedClass.values().toList(), 1, { it.label }) {
            if (name.isNotBlank()) onSave(name, it, dose)
        }
    }
}

@Composable
fun LabDialog(onSave: (String, Double, String) -> Unit, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var value by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("") }
    val valid = name.isNotBlank() && value.toDoubleOrNull() != null
    Pop(
        title = "Lab result",
        onDismiss = onDismiss,
        confirmLabel = "Save",
        confirmEnabled = valid,
        onConfirm = { value.toDoubleOrNull()?.let { if (name.isNotBlank()) onSave(name, it, unit) } }
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Test (e.g. testosterone, HbA1c)") },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = value,
            onValueChange = { value = it },
            label = { Text("Value") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = unit,
            onValueChange = { unit = it },
            label = { Text("Unit") },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun HairDialog(onSave: (String, Int) -> Unit, onDismiss: () -> Unit) {
    var area by remember { mutableStateOf<String?>(null) }
    Pop(if (area == null) "Which area?" else "How much hair: $area", onDismiss) {
        if (area == null) {
            ButtonGrid(HairAreas.areas, 2, { it }) { area = it }
        } else {
            ButtonGrid(
                listOf("0 none" to 0, "1 light" to 1, "2 some" to 2, "3 clear" to 3, "4 heavy" to 4),
                2,
                { it.first }
            ) { onSave(area!!, it.second) }
        }
    }
}

@Composable
fun RedFlagDialog(onReport: (Set<RedFlag>) -> Unit, onDismiss: () -> Unit) {
    var sel by remember { mutableStateOf(setOf<RedFlag>()) }
    Pop(
        title = "Is something different or worse?",
        onDismiss = onDismiss,
        confirmLabel = "Continue",
        onConfirm = { onReport(sel) }
    ) {
        Text(
            "Select anything that feels unusual right now.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            RedFlag.values().forEach { flag ->
                SelectableTile(
                    label = flag.label,
                    selected = flag in sel,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    sel = if (flag in sel) sel - flag else sel + flag
                }
            }
        }
    }
}

@Composable
fun PassphraseDialog(title: String, onOk: (CharArray) -> Unit, onDismiss: () -> Unit) {
    var p by remember { mutableStateOf("") }
    Pop(
        title = title,
        onDismiss = onDismiss,
        confirmLabel = "OK",
        confirmEnabled = p.length >= 6,
        onConfirm = { if (p.length >= 6) onOk(p.toCharArray()) }
    ) {
        Text(
            "At least 6 characters. If you forget it, the backup cannot be opened.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        OutlinedTextField(
            value = p,
            onValueChange = { p = it },
            label = { Text("Passphrase") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        )
    }
}
