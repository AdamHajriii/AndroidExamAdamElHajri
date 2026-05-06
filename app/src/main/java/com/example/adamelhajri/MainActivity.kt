package com.example.tunisiaheritagequest

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tunisiaheritagequest.navigation.Routes
import com.example.tunisiaheritagequest.ui.screens.CategoryScreen
import com.example.tunisiaheritagequest.ui.screens.DifficultyScreen
import com.example.tunisiaheritagequest.ui.screens.MainMenuScreen
import com.example.tunisiaheritagequest.ui.screens.QuizScreen
import com.example.tunisiaheritagequest.ui.screens.ResultScreen
import com.example.tunisiaheritagequest.ui.screens.SplashScreen
import com.example.tunisiaheritagequest.ui.theme.TunisiaHeritageQuestTheme
import com.example.tunisiaheritagequest.viewmodel.QuizViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("ActivityLifecycle", "onCreate")
        setContent {
            TunisiaHeritageQuestTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val uiState by viewModel.uiState.collectAsState()

                    NavHost(navController = navController, startDestination = Routes.Splash) {
                        composable(Routes.Splash) { SplashScreen(onContinue = { navController.navigate(Routes.MainMenu) }) }
                        composable(Routes.MainMenu) { MainMenuScreen(onStartQuiz = { navController.navigate(Routes.Category) }) }
                        composable(Routes.Category) { CategoryScreen(onBack = { navController.popBackStack() }, onCategorySelected = { viewModel.selectCategory(it); navController.navigate(Routes.Difficulty) }) }
                        composable(Routes.Difficulty) { DifficultyScreen(uiState = uiState, onBack = { navController.popBackStack() }, onDifficultySelected = { viewModel.selectDifficulty(it) }, onTimerChanged = viewModel::setTimerEnabled, onSoundChanged = viewModel::setSoundEnabled, onHapticChanged = viewModel::setHapticEnabled, onPlay = { viewModel.startQuiz(); navController.navigate(Routes.Quiz) }) }
                        composable(Routes.Quiz) { QuizScreen(uiState = uiState, onAnswerSelected = viewModel::chooseAnswer, onSubmit = viewModel::submitAnswer, onNext = { if (uiState.currentIndex >= uiState.questions.lastIndex) { viewModel.nextQuestion(); navController.navigate(Routes.Result) } else viewModel.nextQuestion() }) }
                        composable(Routes.Result) { ResultScreen(uiState = uiState, onPlayAgain = { viewModel.resetGame(); navController.navigate(Routes.MainMenu) { popUpTo(Routes.Splash) { inclusive = true } } }) }
                    }
                }
            }
        }
    }

    override fun onStart() { super.onStart(); Log.d("ActivityLifecycle", "onStart") }
    override fun onResume() { super.onResume(); Log.d("ActivityLifecycle", "onResume") }
    override fun onPause() { Log.d("ActivityLifecycle", "onPause"); super.onPause() }
    override fun onStop() { Log.d("ActivityLifecycle", "onStop"); super.onStop() }
    override fun onDestroy() { Log.d("ActivityLifecycle", "onDestroy"); super.onDestroy() }
}
