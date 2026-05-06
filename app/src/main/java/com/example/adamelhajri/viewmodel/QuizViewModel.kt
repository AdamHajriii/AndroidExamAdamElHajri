package com.example.tunisiaheritagequest.viewmodel

import androidx.lifecycle.ViewModel
import com.example.tunisiaheritagequest.data.QuestionRepository
import com.example.tunisiaheritagequest.model.Category
import com.example.tunisiaheritagequest.model.Difficulty
import com.example.tunisiaheritagequest.model.QuizUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class QuizViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun selectCategory(category: Category) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun selectDifficulty(difficulty: Difficulty) {
        _uiState.update { it.copy(selectedDifficulty = difficulty) }
    }

    fun setTimerEnabled(enabled: Boolean) = _uiState.update { it.copy(timerEnabled = enabled) }
    fun setSoundEnabled(enabled: Boolean) = _uiState.update { it.copy(soundEnabled = enabled) }
    fun setHapticEnabled(enabled: Boolean) = _uiState.update { it.copy(hapticEnabled = enabled) }

    fun startQuiz() {
        val category = _uiState.value.selectedCategory ?: Category.Roman
        _uiState.update {
            it.copy(
                selectedCategory = category,
                questions = QuestionRepository.getQuestions(category),
                currentIndex = 0,
                selectedAnswerIndex = null,
                score = 0,
                isAnswerChecked = false,
                isQuizFinished = false
            )
        }
    }

    fun chooseAnswer(index: Int) {
        if (!_uiState.value.isAnswerChecked) {
            _uiState.update { it.copy(selectedAnswerIndex = index) }
        }
    }

    fun submitAnswer() {
        val state = _uiState.value
        val selected = state.selectedAnswerIndex ?: return
        val question = state.currentQuestion ?: return
        val gained = if (selected == question.correctIndex) 10 else 0
        _uiState.update { it.copy(score = it.score + gained, isAnswerChecked = true) }
    }

    fun nextQuestion() {
        val state = _uiState.value
        if (state.currentIndex >= state.questions.lastIndex) {
            _uiState.update { it.copy(isQuizFinished = true) }
        } else {
            _uiState.update { it.copy(currentIndex = it.currentIndex + 1, selectedAnswerIndex = null, isAnswerChecked = false) }
        }
    }

    fun resetGame() {
        _uiState.value = QuizUiState()
    }
}
