package com.example.tunisiaheritagequest.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tunisiaheritagequest.model.QuizUiState

@Composable
fun ResultScreen(uiState: QuizUiState, onPlayAgain: () -> Unit) {
    val message = when {
        uiState.percentage >= 80 -> "Excellent heritage master!"
        uiState.percentage >= 50 -> "Good work. Keep exploring Tunisia!"
        else -> "Try again and learn the monuments."
    }
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("Final Score", fontSize = 32.sp, fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.primary)
        Text("${uiState.score}/${uiState.questions.size * 10}", fontSize = 42.sp, fontWeight = FontWeight.Black, modifier = Modifier.testTag("finalScoreText"))
        Text("${uiState.percentage}%", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text(message, textAlign = TextAlign.Center)
        Button(onClick = onPlayAgain, modifier = Modifier.fillMaxWidth().padding(top = 24.dp)) { Text("PLAY AGAIN") }
    }
}
