package com.example.tunisiaheritagequest.ui.screens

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
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tunisiaheritagequest.model.Difficulty
import com.example.tunisiaheritagequest.model.QuizUiState

@Composable
fun DifficultyScreen(
    uiState: QuizUiState,
    onBack: () -> Unit,
    onDifficultySelected: (Difficulty) -> Unit,
    onTimerChanged: (Boolean) -> Unit,
    onSoundChanged: (Boolean) -> Unit,
    onHapticChanged: (Boolean) -> Unit,
    onPlay: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Text(
                    text = "←",
                    fontSize = 24.sp
                )
            }

            Text(
                text = "Select Difficulty",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Difficulty.values().forEach { difficulty ->
            HeritageCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = uiState.selectedDifficulty == difficulty,
                        onClick = {
                            onDifficultySelected(difficulty)
                        }
                    )

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = difficulty.label.uppercase(),
                            fontWeight = FontWeight.Bold
                        )

                        Text(text = difficulty.description)

                        Text(
                            text = "${difficulty.seconds} seconds per question" +
                                    if (!difficulty.hintsEnabled) ", no hints" else ""
                        )
                    }

                    Button(
                        onClick = {
                            onDifficultySelected(difficulty)
                            onPlay()
                        },
                        modifier = Modifier.testTag("play_${difficulty.name}")
                    ) {
                        Text(text = "PLAY")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        HeritageCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Text(
                    text = "Game Options",
                    fontWeight = FontWeight.Bold
                )

                OptionRow(
                    label = "Timer Enabled",
                    checked = uiState.timerEnabled,
                    onChanged = onTimerChanged
                )

                OptionRow(
                    label = "Sound Effects",
                    checked = uiState.soundEnabled,
                    onChanged = onSoundChanged
                )

                OptionRow(
                    label = "Haptic Feedback",
                    checked = uiState.hapticEnabled,
                    onChanged = onHapticChanged
                )
            }
        }
    }
}

@Composable
private fun OptionRow(
    label: String,
    checked: Boolean,
    onChanged: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            modifier = Modifier.weight(1f)
        )

        Checkbox(
            checked = checked,
            onCheckedChange = onChanged
        )
    }
}