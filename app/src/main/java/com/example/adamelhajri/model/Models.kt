package com.example.tunisiaheritagequest.model

enum class Category(val title: String, val emoji: String) {
    Roman("Roman Heritage", "🏛️"),
    Islamic("Islamic Heritage", "🕌"),
    Punic("Punic Heritage", "⚓"),
    Amazigh("Amazigh Heritage", "ⵣ"),
    Ottoman("Ottoman Heritage", "🌙"),
    Modern("Modern Heritage", "🏙️")
}

enum class Difficulty(
    val label: String,
    val description: String,
    val seconds: Int,
    val hintsEnabled: Boolean
) {
    Easy("Easy", "Famous landmarks", 15, true),
    Medium("Medium", "Historical sites", 20, true),
    Hard("Hard", "Archaeological details", 15, false)
}

data class Question(
    val id: Int,
    val category: Category,
    val imageName: String,
    val source: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class QuizUiState(
    val selectedCategory: Category? = null,
    val selectedDifficulty: Difficulty = Difficulty.Easy,
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val score: Int = 0,
    val isAnswerChecked: Boolean = false,
    val isQuizFinished: Boolean = false,
    val timerEnabled: Boolean = true,
    val soundEnabled: Boolean = true,
    val hapticEnabled: Boolean = true
) {
    val currentQuestion: Question?
        get() = questions.getOrNull(currentIndex)

    val progressText: String
        get() = if (questions.isEmpty()) "0/0" else "${currentIndex + 1}/${questions.size}"

    val percentage: Int
        get() = if (questions.isEmpty()) {
            0
        } else {
            ((score.toFloat() / (questions.size * 10)) * 100).toInt()
        }
}