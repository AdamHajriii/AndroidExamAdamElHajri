package com.example.tunisiaheritagequest

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun userCanNavigateFromSplashToQuiz() {
        composeTestRule.onNodeWithTag("continueButton")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithTag("startQuizButton")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithTag("category_Roman")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithTag("play_Easy")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithTag("answer_0")
            .assertIsDisplayed()
    }

    @Test
    fun userCanSubmitAnswerAndMoveToNextQuestion() {
        composeTestRule.onNodeWithTag("continueButton")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithTag("startQuizButton")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithTag("category_Roman")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithTag("play_Easy")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithTag("answer_0")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithTag("submitAnswerButton")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("feedbackCard")
            .performScrollTo()
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("nextButton")
            .performScrollTo()
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithTag("answer_0")
            .assertIsDisplayed()
    }
}