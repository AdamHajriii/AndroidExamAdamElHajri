package com.example.tunisiaheritagequest

import com.example.tunisiaheritagequest.model.Category
import com.example.tunisiaheritagequest.model.Difficulty
import com.example.tunisiaheritagequest.viewmodel.QuizViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizViewModelTest {

    @Test
    fun startQuiz_loadsSelectedCategoryAndResetsProgress() {
        val viewModel = QuizViewModel()

        viewModel.selectCategory(Category.Roman)
        viewModel.selectDifficulty(Difficulty.Medium)
        viewModel.startQuiz()

        val state = viewModel.uiState.value

        assertEquals(Category.Roman, state.selectedCategory)
        assertEquals(Difficulty.Medium, state.selectedDifficulty)
        assertEquals(10, state.questions.size)
        assertEquals(0, state.currentIndex)
        assertEquals(0, state.score)
        assertFalse(state.isAnswerChecked)
        assertFalse(state.isQuizFinished)
        assertNotNull(state.currentQuestion)
    }

    @Test
    fun submittingCorrectAnswer_addsTenPointsAndLocksQuestion() {
        val viewModel = QuizViewModel()
        viewModel.selectCategory(Category.Islamic)
        viewModel.startQuiz()

        val correctIndex = viewModel.uiState.value.currentQuestion!!.correctIndex
        viewModel.chooseAnswer(correctIndex)
        viewModel.submitAnswer()

        val state = viewModel.uiState.value

        assertEquals(10, state.score)
        assertTrue(state.isAnswerChecked)
        assertEquals(correctIndex, state.selectedAnswerIndex)
    }

    @Test
    fun nextQuestion_movesForwardAndClearsSelectedAnswer() {
        val viewModel = QuizViewModel()
        viewModel.selectCategory(Category.Roman)
        viewModel.startQuiz()

        val correctIndex = viewModel.uiState.value.currentQuestion!!.correctIndex
        viewModel.chooseAnswer(correctIndex)
        viewModel.submitAnswer()
        viewModel.nextQuestion()

        val state = viewModel.uiState.value

        assertEquals(1, state.currentIndex)
        assertNull(state.selectedAnswerIndex)
        assertFalse(state.isAnswerChecked)
        assertFalse(state.isQuizFinished)
    }

    @Test
    fun gameOptions_canBeEnabledAndDisabled() {
        val viewModel = QuizViewModel()

        viewModel.setTimerEnabled(false)
        viewModel.setSoundEnabled(false)
        viewModel.setHapticEnabled(false)

        val state = viewModel.uiState.value

        assertFalse(state.timerEnabled)
        assertFalse(state.soundEnabled)
        assertFalse(state.hapticEnabled)
    }
}
