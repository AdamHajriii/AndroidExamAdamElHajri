package com.example.tunisiaheritagequest

import com.example.tunisiaheritagequest.data.QuestionRepository
import com.example.tunisiaheritagequest.model.Category
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestionRepositoryTest {

    @Test
    fun romanAndIslamicCategories_haveTenQuestionsEach() {
        val romanQuestions = QuestionRepository.getQuestions(Category.Roman)
        val islamicQuestions = QuestionRepository.getQuestions(Category.Islamic)

        assertEquals(10, romanQuestions.size)
        assertEquals(10, islamicQuestions.size)
    }

    @Test
    fun everyQuestion_hasFourOptionsAndValidCorrectIndex() {
        val playableQuestions = QuestionRepository.getQuestions(Category.Roman) +
            QuestionRepository.getQuestions(Category.Islamic)

        assertTrue(playableQuestions.isNotEmpty())

        playableQuestions.forEach { question ->
            assertEquals(4, question.options.size)
            assertTrue(question.correctIndex in question.options.indices)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.explanation.isNotBlank())
        }
    }

    @Test
    fun nonPlayableCategories_haveNoQuestionsInThisVersion() {
        assertEquals(0, QuestionRepository.getQuestions(Category.Punic).size)
        assertEquals(0, QuestionRepository.getQuestions(Category.Amazigh).size)
        assertEquals(0, QuestionRepository.getQuestions(Category.Ottoman).size)
        assertEquals(0, QuestionRepository.getQuestions(Category.Modern).size)
    }
}
