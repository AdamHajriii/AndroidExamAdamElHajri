# AdamElHajri — Tunisia Heritage Quest

## Project Overview

Tunisia Heritage Quest is an Android quiz application built with **Kotlin** and **Jetpack Compose**. The app helps users learn about Tunisian heritage through image-based multiple-choice questions.

The application displays six heritage categories on the category screen, but only two categories are currently playable:

- Roman Heritage
- Islamic Heritage

Each playable category contains **10 questions**. The user selects a category, chooses a difficulty level, configures game options, then answers questions based on monument images. The app calculates the score and displays the final result at the end of the quiz.

Main features include:

- Splash screen with custom app logo
- Modern warm earth-tone theme with Mediterranean blue accents
- Category selection screen with playable and coming-soon categories
- Difficulty selection: Easy, Medium, and Hard
- Optional timer
- Optional sound effects
- Optional haptic feedback
- Quiz scoring system
- Final result screen
- Unit tests
- ViewModel tests
- Navigation tests

## Architecture Explanation

The project follows a simple MVVM-style structure suitable for a small Android application.

```text
app/src/main/java/com/example/tunisiaheritagequest/
├── data/
│   └── QuestionRepository.kt
├── model/
│   └── Models.kt
├── navigation/
│   └── Routes.kt
├── ui/
│   ├── screens/
│   │   ├── SplashScreen.kt
│   │   ├── MainMenuScreen.kt
│   │   ├── CategoryScreen.kt
│   │   ├── DifficultyScreen.kt
│   │   ├── QuizScreen.kt
│   │   ├── ResultScreen.kt
│   │   └── Common.kt
│   └── theme/
│       └── Theme.kt
├── viewmodel/
│   └── QuizViewModel.kt
└── MainActivity.kt
```

### Data Layer

`QuestionRepository.kt` stores the quiz questions. It provides questions based on the selected category.

The playable categories are:

- Roman Heritage
- Islamic Heritage

Other categories are visible in the UI but disabled because they are planned for future expansion.

### Model Layer

`Models.kt` contains the main data structures used by the app, including:

- `Category`
- `Difficulty`
- `Question`
- `QuizUiState`

These models define the app data, the quiz state, the difficulty settings, and the question format.

### ViewModel Layer

`QuizViewModel.kt` manages the quiz logic and UI state. It is responsible for:

- Selecting the category
- Selecting the difficulty
- Starting the quiz
- Selecting an answer
- Checking whether the answer is correct
- Updating the score
- Moving to the next question
- Resetting the game
- Enabling or disabling timer, sound effects, and haptic feedback

The ViewModel keeps the UI logic separate from the screens, making the app easier to test and maintain.

### UI Layer

The UI is built using **Jetpack Compose**. Each screen is separated into its own composable file.

Main screens:

- `SplashScreen.kt`: displays the logo and app introduction
- `MainMenuScreen.kt`: displays the main entry point of the app
- `CategoryScreen.kt`: displays all six categories, with only two enabled
- `DifficultyScreen.kt`: lets the user select difficulty and game options
- `QuizScreen.kt`: displays questions, images, answer options, feedback, timer, sound, and haptic behavior
- `ResultScreen.kt`: displays the final score and result message

### Navigation

Navigation is handled using **Navigation Compose**. Routes are defined in `Routes.kt`, and the navigation graph is created inside `MainActivity.kt`.

The navigation flow is:

```text
Splash Screen → Main Menu → Category Screen → Difficulty Screen → Quiz Screen → Result Screen
```

### Testing

The project includes three types of tests:

```text
app/src/test/java/com/example/tunisiaheritagequest/QuestionRepositoryTest.kt
app/src/test/java/com/example/tunisiaheritagequest/QuizViewModelTest.kt
app/src/androidTest/java/com/example/tunisiaheritagequest/NavigationTest.kt
```

The tests cover:

- Question data validation
- ViewModel quiz behavior
- Navigation between screens

## Known Issues

- Only **Roman Heritage** and **Islamic Heritage** are playable. The other four categories are shown as coming soon.
