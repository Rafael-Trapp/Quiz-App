package ca.csfoy.tp2_rafaeltrapparaujobrum.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.text.isDigitsOnly
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import ca.csfoy.tp2_rafaeltrapparaujobrum.database.Question
import ca.csfoy.tp2_rafaeltrapparaujobrum.database.Quiz
import ca.csfoy.tp2_rafaeltrapparaujobrum.database.QuizDao
import ca.csfoy.tp2_rafaeltrapparaujobrum.enums.LevelDifficulty
import ca.csfoy.tp2_rafaeltrapparaujobrum.enums.QuizCategories
import ca.csfoy.tp2_rafaeltrapparaujobrum.services.QuizService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(
                    private val quizDao: QuizDao) : ViewModel()
{


    //HOME SCREEN
    var pseudo by mutableStateOf("")
        private set

    var numberOfQuestions by mutableStateOf("0")
        private set

    var selectedQuizCategory by mutableStateOf(QuizCategories.MUSIC.category)
        private set

    var selectedLevelDifficulty by mutableStateOf(LevelDifficulty.EASY.difficulty)
        private set

    val availableCategories: List<String> = QuizCategories.entries.map { it.category }


    //Chat GPT, prompt:  Is there a way to quickly make a list of this Enum? I want the list
    // to contain the String difficulty of the Enum (passé mon enum de catégorie comme exemple

    val availableDifficulties: List<String> = LevelDifficulty.entries.map { it.difficulty }
    ////https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/



    //QUIZ SCREEN
    var isLoading by mutableStateOf(true)
        private set

    var questions by mutableStateOf<List<Question>>(emptyList())
        private set

    var selectedAnswerOption by mutableStateOf("")
        private set

    var currentQuestionIndex by mutableIntStateOf(0)
        private set

    var currentQuestion by mutableStateOf("")
        private set

    var goodAnswersCount by mutableIntStateOf(0)
        private set

    var finishedQuizQuestions by mutableStateOf(false)
        private set


    //RESULT SCREEN
    var betterResultQuizzes by mutableStateOf<List<Quiz>>(emptyList())
        private set

    var hasLoadedQuizzesResult by mutableStateOf(false)
        private set

    var hasInsertedQuiz by mutableStateOf(false)
        private set


    //HOME RELATED FUNCTIONS
    fun onPseudoChange(newPseudo: String) {
        pseudo = newPseudo
    }

    fun onNumberOfQuestionsChange(newValue: String) {
        if (newValue.isDigitsOnly() || newValue == "") {
            numberOfQuestions = newValue
        }
    }

    fun onSelectedQuizCategoryChange(newCategory: String) {
        selectedQuizCategory = newCategory
    }

    fun onLevelDifficultyChange(newDifficulty: String) {
        selectedLevelDifficulty = newDifficulty
    }


    // QUIZ SCREEN RELATED FUNCTIONS
    fun getQuestions() {
        isLoading = true
        viewModelScope.launch(Dispatchers.IO) {
            questions = QuizService.fetchQuestions(
                numberOfQuestions,
                selectedQuizCategory,
                selectedLevelDifficulty
            )

            selectedAnswerOption = questions[0].options[0]
            currentQuestion = questions[0].question
            isLoading = false
        }


    }

    fun onAnswerOptionChange(newAnswer: String) {
        selectedAnswerOption = newAnswer
    }

    fun onAnswerSubmit() {
        if (selectedAnswerOption == questions[currentQuestionIndex].answer) {
            goodAnswersCount++
        }

        if (currentQuestionIndex + 1 < questions.size) {
            currentQuestionIndex++
            selectedAnswerOption = questions[currentQuestionIndex].options[0]
        }

        if (currentQuestionIndex + 1 >= questions.size) {
            finishedQuizQuestions = true
        }
    }

    fun resetQuizParameters () {
        currentQuestionIndex = 0
        goodAnswersCount = 0
        finishedQuizQuestions = false

        hasLoadedQuizzesResult = false
        hasInsertedQuiz = false
    }

    fun registerQuiz() {
        viewModelScope.launch {
            quizDao.insert(
                Quiz(
                    selectedQuizCategory,
                    questions.size,
                    goodAnswersCount,
                    pseudo
                )
            )
            hasInsertedQuiz = true
        }
    }

    // RESULT SCREEN RELATED FUNCTIONS
    fun getBetterResultQuizzes() {
        viewModelScope.launch {
            betterResultQuizzes = quizDao.getBetterResultQuizzes(selectedQuizCategory)
            hasLoadedQuizzesResult = true
        }
    }
}

/*
    val context = LocalContext.current;
        Button(
            onClick = { Toast.makeText(context, "I’m doing something!", Toast.LENGTH_LONG).show() },
            modifier = Modifier.padding(15.dp),
        )
        {
            Text("Do Something!")
        }
*/