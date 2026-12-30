package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.state.TeachDialogState

private val presetCategories = listOf(
    "Learned", "Nepal", "National Symbols", "Religions", "Global Figures", "Logic", "Numbers", "Languages", "Coding",
    "Nepal History", "World History", "History People",
    "Distances", "SciTech", "Countries", "Landmarks", "People", "Weights",
    "Shortcuts", "Geometry", "GK", "Science", "Grammar", "Translate", "Tech", "Health",
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TeachKnowledgeDialog(
    initial: TeachDialogState,
    onDismiss: () -> Unit,
    onSave: (id: Long, question: String, answer: String, category: String, keywords: String) -> Unit,
) {
    var question by remember(initial) { mutableStateOf(initial.question) }
    var answer by remember(initial) { mutableStateOf(initial.answer) }
    var category by remember(initial) { mutableStateOf(initial.category.ifBlank { "Learned" }) }
    var keywords by remember(initial) { mutableStateOf(initial.keywords) }

    val isEdit = initial.editingId > 0L
    val canSave = question.isNotBlank() && answer.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Text(
                text = stringResource(
                    if (isEdit) R.string.teach_dialog_title_edit else R.string.teach_dialog_title_add,
                ),
                style = MaterialTheme.typography.titleLarge,
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 420.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedTextField(
                    value = question,
                    onValueChange = { question = it },
                    label = { Text(stringResource(R.string.teach_question_label)) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("teach_question_input"),
                )
                OutlinedTextField(
                    value = answer,
                    onValueChange = { answer = it },
                    label = { Text(stringResource(R.string.teach_answer_label)) },
                    minLines = 3,
                    maxLines = 6,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("teach_answer_input"),
                )
                OutlinedTextField(
                    value = keywords,
                    onValueChange = { keywords = it },
                    label = { Text(stringResource(R.string.teach_keywords_label)) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("teach_keywords_input"),
                )
                Text(
                    text = stringResource(R.string.teach_category_label),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    presetCategories.forEach { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat, style = MaterialTheme.typography.labelSmall) },
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(initial.editingId, question, answer, category, keywords) },
                enabled = canSave,
                modifier = Modifier.testTag("teach_save_button"),
            ) {
                Text(stringResource(R.string.action_save))
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("teach_cancel_button"),
            ) {
                Text(stringResource(R.string.action_cancel))
            }
        },
    )
}
