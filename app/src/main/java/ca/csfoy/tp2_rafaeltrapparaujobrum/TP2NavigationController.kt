package ca.csfoy.tp2_rafaeltrapparaujobrum

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ca.csfoy.tp2_rafaeltrapparaujobrum.composable.HomeScreen
import ca.csfoy.tp2_rafaeltrapparaujobrum.composable.QuizScreen
import ca.csfoy.tp2_rafaeltrapparaujobrum.composable.ResultScreen
import ca.csfoy.tp2_rafaeltrapparaujobrum.composable.Tp2TopAppBar
import ca.csfoy.tp2_rafaeltrapparaujobrum.enums.Route
import ca.csfoy.tp2_rafaeltrapparaujobrum.viewmodels.QuizViewModel

@Composable
fun TP2NavigationController(navigationController: NavHostController) {
    val viewModel: QuizViewModel = hiltViewModel()

    Scaffold(modifier = Modifier.fillMaxSize(), topBar = { Tp2TopAppBar() }) { innerPadding ->
        NavHost(
            navController = navigationController,
            startDestination = Route.HOME_SCREEN.description
        ) {
            composable (route = Route.HOME_SCREEN.description) {
                HomeScreen(
                    innerPadding,
                    viewModel,
                    onNavigate = {
                        viewModel.getQuestions()
                        navigationController.navigate(route = Route.QUIZ_SCREEN.description) {
                            popUpTo(0) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
            composable(route = Route.QUIZ_SCREEN.description) {
                QuizScreen(
                    innerPadding,
                    viewModel,
                    onNavigate =  {
                        viewModel.registerQuiz()
                        viewModel.getBetterResultQuizzes()
                        navigationController.navigate(route = Route.RESULT_SCREEN.description) {
                            popUpTo(0) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
            composable(route = Route.RESULT_SCREEN.description) {
                ResultScreen(
                    innerPadding,
                    viewModel,
                    onNavigate = {
                        viewModel.resetQuizParameters()
                        navigationController.navigate(route = Route.HOME_SCREEN.description) {
                            popUpTo(0) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }
    }
}