package com.example.csc371_p2.models

enum class QuestionType {
    SINGLE_CHOICE,    // Multiple choice - single answer
    MULTIPLE_CHOICE   // Multiple answers allowed
}

data class Question(
    val id: Int,
    val text: String,
    val type: QuestionType,
    val options: List<String>,
    val correctAnswers: List<Int>, // Indices of correct answers
    val points: Int = 1
)

data class QuizResult(
    val username: String,
    val score: Int,
    val totalQuestions: Int,
    val timestamp: Long,
    val percentage: Int
) {
    fun toStorageString(): String {
        return "$username|$score|$totalQuestions|$timestamp|$percentage"
    }

    companion object {
        fun fromStorageString(str: String): QuizResult? {
            return try {
                val parts = str.split("|")
                if (parts.size == 5) {
                    QuizResult(
                        username = parts[0],
                        score = parts[1].toInt(),
                        totalQuestions = parts[2].toInt(),
                        timestamp = parts[3].toLong(),
                        percentage = parts[4].toInt()
                    )
                } else null
            } catch (e: Exception) {
                null
            }
        }
    }
}

// Sample quiz questions
object QuizData {
    val questions = listOf(
        Question(
            id = 1,
            text = "What is the capital of France?",
            type = QuestionType.SINGLE_CHOICE,
            options = listOf("London", "Paris", "Berlin", "Madrid"),
            correctAnswers = listOf(1),
            points = 1
        ),
        Question(
            id = 2,
            text = "Which of the following are programming languages? (Select all that apply)",
            type = QuestionType.MULTIPLE_CHOICE,
            options = listOf("Python", "HTML", "Java", "CSS", "Kotlin"),
            correctAnswers = listOf(0, 2, 4), // Python, Java, Kotlin
            points = 2
        ),
        Question(
            id = 3,
            text = "What is 2 + 2 × 2?",
            type = QuestionType.SINGLE_CHOICE,
            options = listOf("6", "8", "4", "10"),
            correctAnswers = listOf(0), // 6 (following order of operations)
            points = 1
        ),
        Question(
            id = 4,
            text = "Which of these are primary colors? (Select all that apply)",
            type = QuestionType.MULTIPLE_CHOICE,
            options = listOf("Red", "Green", "Blue", "Yellow", "Purple"),
            correctAnswers = listOf(0, 2, 3), // Red, Blue, Yellow
            points = 2
        ),
        Question(
            id = 5,
            text = "How many continents are there on Earth?",
            type = QuestionType.SINGLE_CHOICE,
            options = listOf("5", "6", "7", "8"),
            correctAnswers = listOf(2), // 7
            points = 1
        )
    )
}
