package com.example.csc371_p2

import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.csc371_p2.models.Question
import com.example.csc371_p2.models.QuestionType
import com.example.csc371_p2.models.QuizData
import com.example.csc371_p2.ui.theme.CSC371_P2Theme

@Composable
fun QuizScreen(
    navController: NavController,
    username: String,
    modifier: Modifier = Modifier
) {
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var selectedAnswers by remember { mutableStateOf(setOf<Int>()) }
    var showConfirmDialog by remember { mutableStateOf(false) }
    var showFeedback by remember { mutableStateOf(false) }
    var isCorrect by remember { mutableStateOf(false) }

    val questions = QuizData.questions
    val currentQuestion = questions[currentQuestionIndex]

    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            // Progress indicator
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Question ${currentQuestionIndex + 1}/${questions.size}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Score: $score",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            LinearProgressIndicator(
                progress = (currentQuestionIndex + 1).toFloat() / questions.size,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            )

            // Question Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 300.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    // Question Type Badge
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        Text(
                            text = if (currentQuestion.type == QuestionType.SINGLE_CHOICE)
                                "Single Choice" else "Multiple Choice (Select all that apply)",
                            modifier = Modifier.padding(8.dp),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }

                    // Question Text
                    Text(
                        text = currentQuestion.text,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    // Answer Options
                    if (currentQuestion.type == QuestionType.SINGLE_CHOICE) {
                        // Radio buttons for single choice
                        Column(modifier = Modifier.selectableGroup()) {
                            currentQuestion.options.forEachIndexed { index, option ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .selectable(
                                            selected = selectedAnswers.contains(index),
                                            onClick = {
                                                if (!showFeedback) {
                                                    selectedAnswers = setOf(index)
                                                }
                                            },
                                            role = Role.RadioButton
                                        )
                                        .padding(vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = selectedAnswers.contains(index),
                                        onClick = null,
                                        enabled = !showFeedback
                                    )
                                    Text(
                                        text = option,
                                        style = MaterialTheme.typography.bodyLarge,
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }
                            }
                        }
                    } else {
                        // Checkboxes for multiple choice
                        Column {
                            currentQuestion.options.forEachIndexed { index, option ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .selectable(
                                            selected = selectedAnswers.contains(index),
                                            onClick = {
                                                if (!showFeedback) {
                                                    selectedAnswers = if (selectedAnswers.contains(index)) {
                                                        selectedAnswers - index
                                                    } else {
                                                        selectedAnswers + index
                                                    }
                                                }
                                            },
                                            role = Role.Checkbox
                                        )
                                        .padding(vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = selectedAnswers.contains(index),
                                        onCheckedChange = null,
                                        enabled = !showFeedback
                                    )
                                    Text(
                                        text = option,
                                        style = MaterialTheme.typography.bodyLarge,
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Feedback
                    if (showFeedback) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (isCorrect)
                                    MaterialTheme.colorScheme.primaryContainer
                                else
                                    MaterialTheme.colorScheme.errorContainer
                            )
                        ) {
                            Text(
                                text = if (isCorrect) "Correct! ✓" else "Incorrect ✗",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(16.dp),
                                color = if (isCorrect)
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                else
                                    MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Action Button
            Button(
                onClick = {
                    if (!showFeedback) {
                        // Show confirmation dialog
                        if (selectedAnswers.isNotEmpty()) {
                            showConfirmDialog = true
                        }
                    } else {
                        // Move to next question or finish
                        if (currentQuestionIndex < questions.size - 1) {
                            currentQuestionIndex++
                            selectedAnswers = setOf()
                            showFeedback = false
                        } else {
                            // Navigate to results
                            val totalPoints = questions.sumOf { it.points }
                            navController.navigate("results_screen/$username/$score/$totalPoints")
                        }
                    }
                },
                enabled = selectedAnswers.isNotEmpty() || showFeedback,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(
                    text = when {
                        showFeedback && currentQuestionIndex < questions.size - 1 -> "Next Question"
                        showFeedback -> "View Results"
                        else -> "Submit Answer"
                    }
                )
            }
        }

        // Confirmation Dialog
        if (showConfirmDialog) {
            ConfirmationDialog(
                question = currentQuestion,
                selectedAnswers = selectedAnswers,
                onConfirm = {
                    showConfirmDialog = false
                    // Check if answer is correct
                    isCorrect = selectedAnswers == currentQuestion.correctAnswers.toSet()
                    if (isCorrect) {
                        score += currentQuestion.points
                    }
                    showFeedback = true
                },
                onDismiss = {
                    showConfirmDialog = false
                }
            )
        }
    }
}

@Composable
fun ConfirmationDialog(
    question: Question,
    selectedAnswers: Set<Int>,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Confirm Your Answer")
        },
        text = {
            Column {
                Text(
                    text = "You selected:",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                selectedAnswers.sorted().forEach { index ->
                    Text(
                        text = "• ${question.options[index]}",
                        modifier = Modifier.padding(start = 8.dp, bottom = 4.dp)
                    )
                }
                Text(
                    text = "\nAre you sure you want to submit this answer?",
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        },
        confirmButton = {
            Button(onClick = onConfirm) {
                Text("Confirm")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun QuizScreenPreview() {
    CSC371_P2Theme {
        QuizScreen(navController = rememberNavController(), username = "Student")
    }
}
