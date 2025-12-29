package ca.csfoy.tp2_rafaeltrapparaujobrum.composable

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ca.csfoy.tp2_rafaeltrapparaujobrum.R
import ca.csfoy.tp2_rafaeltrapparaujobrum.composable.customelements.CustomButton
import ca.csfoy.tp2_rafaeltrapparaujobrum.viewmodels.QuizViewModel

@Composable
fun ResultScreen(
    innerPadding: PaddingValues,
    viewModel: QuizViewModel,
    onNavigate : () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (viewModel.hasInsertedQuiz) {
            Text(
                stringResource(
                    R.string.nb_right_answers_text,
                    viewModel.goodAnswersCount,
                    viewModel.questions.size
                ))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black, RoundedCornerShape(8.dp))
                    .padding(horizontal = 5.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(stringResource(R.string.best_results_text, viewModel.selectedQuizCategory))
                Spacer(modifier =  Modifier.height(20.dp))
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(stringResource(R.string.pseudo_label))
                    Spacer(modifier =  Modifier.width(50.dp))
                    Text(stringResource(R.string.good_answers_ratio_label))
                    Spacer(modifier =  Modifier.width(50.dp))
                    Text(stringResource(R.string.nb_questions_label))
                }

                viewModel.betterResultQuizzes.forEach { result ->
                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(result.pseudo)
                        Spacer(modifier =  Modifier.width(70.dp))
                        Text(((result.goodAnswers.toFloat() / result.numberOfQuestions.toFloat()) * 100).toInt().toString())
                        Spacer(modifier =  Modifier.width(80.dp))
                        Text(result.numberOfQuestions.toString())
                    }
                }
            }

            CustomButton(stringResource(R.string.return_main_page_button_text), onNavigate)
        }
        else {
            CircularProgressIndicator()
        }
    }
}