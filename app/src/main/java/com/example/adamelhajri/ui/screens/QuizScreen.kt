package com.example.tunisiaheritagequest.ui.screens

import android.media.MediaPlayer
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.tunisiaheritagequest.model.QuizUiState
import kotlinx.coroutines.delay
import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.ui.platform.LocalContext
import com.example.tunisiaheritagequest.R

@Composable
fun QuizScreen(
    uiState: QuizUiState,
    onAnswerSelected: (Int) -> Unit,
    onSubmit: () -> Unit,
    onNext: () -> Unit
) {
    val question = uiState.currentQuestion

    if (question == null) {
        Text(text = "No questions found")
        return
    }

    val selectedIndex = uiState.selectedAnswerIndex
    val isAnswerSubmitted = uiState.isAnswerChecked
    val isUserCorrect = selectedIndex == question.correctIndex
    val context = LocalContext.current

    val timeLeft = remember(question.id, uiState.selectedDifficulty, uiState.timerEnabled) {
        mutableIntStateOf(uiState.selectedDifficulty.seconds)
    }

    LaunchedEffect(question.id, uiState.timerEnabled, uiState.isAnswerChecked) {
        timeLeft.intValue = uiState.selectedDifficulty.seconds

        if (uiState.timerEnabled) {
            while (timeLeft.intValue > 0 && !uiState.isAnswerChecked) {
                delay(1000)
                timeLeft.intValue--
            }

            if (timeLeft.intValue == 0 && !uiState.isAnswerChecked) {
                val wrongIndex = question.options.indices.firstOrNull {
                    it != question.correctIndex
                } ?: 0

                onAnswerSelected(wrongIndex)
                onSubmit()
            }
        }
    }

    LaunchedEffect(uiState.isAnswerChecked, uiState.currentIndex) {
        if (uiState.isAnswerChecked) {
            if (uiState.soundEnabled) {
                playAnswerSound(
                    context = context,
                    isCorrect = isUserCorrect
                )
            }

            if (uiState.hapticEnabled) {
                vibrateDevice(context)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = uiState.selectedCategory?.title.orEmpty(),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "Score: ${uiState.score}",
                fontWeight = FontWeight.Bold
            )
        }

        LinearProgressIndicator(
            progress = {
                if (uiState.questions.isEmpty()) {
                    0f
                } else {
                    (uiState.currentIndex + 1).toFloat() / uiState.questions.size
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Text(text = "Question ${uiState.progressText}")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (uiState.timerEnabled) {
                AssistChip(
                    onClick = {},
                    label = { Text(text = "⏱ ${timeLeft.intValue}s") }
                )
            }

            if (uiState.soundEnabled) {
                AssistChip(
                    onClick = {},
                    label = { Text(text = "🔊 Sound") }
                )
            }

            if (uiState.hapticEnabled) {
                AssistChip(
                    onClick = {},
                    label = { Text(text = "📳 Haptic") }
                )
            }
        }

        MonumentImage(question.imageName)

        Text(
            text = question.prompt,
            fontWeight = FontWeight.Bold
        )

        question.options.forEachIndexed { index, option ->
            val isSelected = selectedIndex == index
            val isCorrectOption = question.correctIndex == index

            val backgroundColor = when {
                isAnswerSubmitted && isCorrectOption -> Color(0xFFE4F8E7)
                isAnswerSubmitted && isSelected && !isCorrectOption -> Color(0xFFFFE4E4)
                else -> Color.White
            }

            val borderColor = when {
                isAnswerSubmitted && isCorrectOption -> Color(0xFF257A32)
                isAnswerSubmitted && isSelected && !isCorrectOption -> Color(0xFFB00020)
                isSelected -> MaterialTheme.colorScheme.primary
                else -> Color.LightGray
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = !isAnswerSubmitted) {
                        onAnswerSelected(index)
                    }
                    .testTag("answer_$index"),
                colors = CardDefaults.cardColors(containerColor = backgroundColor),
                border = BorderStroke(
                    width = if (isSelected || isCorrectOption && isAnswerSubmitted) 2.dp else 1.dp,
                    color = borderColor
                )
            ) {
                Text(
                    text = "${'A' + index}   $option",
                    modifier = Modifier.padding(14.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        if (!isAnswerSubmitted) {
            Button(
                onClick = onSubmit,
                enabled = selectedIndex != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("submitAnswerButton")
            ) {
                Text(text = "SUBMIT ANSWER")
            }
        }

        if (isAnswerSubmitted) {
            FeedbackCard(
                correct = isUserCorrect,
                explanation = question.explanation
            )

            Button(
                onClick = onNext,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("nextButton")
            ) {
                Text(
                    text = if (uiState.currentIndex == uiState.questions.lastIndex) {
                        "SEE FINAL SCORE"
                    } else {
                        "NEXT QUESTION"
                    }
                )
            }
        }
    }
}

@Composable
private fun FeedbackCard(
    correct: Boolean,
    explanation: String
) {
    HeritageCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("feedbackCard")
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = if (correct) "✓ Correct! +10 points" else "✕ Incorrect!",
                fontWeight = FontWeight.Bold,
                color = if (correct) Color(0xFF257A32) else Color(0xFFB00020)
            )

            Text(text = explanation)
        }
    }
}

private fun playAnswerSound(context: Context, isCorrect: Boolean) {
    val soundRes = if (isCorrect) {
        R.raw.correct_fun_chime
    } else {
        R.raw.wrong_fun_boop
    }

    MediaPlayer.create(context, soundRes)?.apply {
        setOnCompletionListener { player ->
            player.release()
        }
        start()
    }
}

private fun vibrateDevice(context: Context) {
    val vibrator: Vibrator? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val vibratorManager =
            context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
        vibratorManager.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        vibrator?.vibrate(
            VibrationEffect.createOneShot(
                120,
                VibrationEffect.DEFAULT_AMPLITUDE
            )
        )
    } else {
        @Suppress("DEPRECATION")
        vibrator?.vibrate(120)
    }
}