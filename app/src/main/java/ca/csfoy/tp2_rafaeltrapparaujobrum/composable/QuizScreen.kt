package ca.csfoy.tp2_rafaeltrapparaujobrum.composable

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ca.csfoy.tp2_rafaeltrapparaujobrum.R
import ca.csfoy.tp2_rafaeltrapparaujobrum.composable.customelements.CustomButton
import ca.csfoy.tp2_rafaeltrapparaujobrum.composable.customelements.CustomRadioButton
import ca.csfoy.tp2_rafaeltrapparaujobrum.viewmodels.QuizViewModel

@Composable
fun QuizScreen(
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
        if (viewModel.isLoading) {
            CircularProgressIndicator()
        }
        else {

            LinearProgressIndicator(
                progress = {
                    viewModel.currentQuestionIndex.toFloat() / viewModel.questions.size.toFloat()
                           },
                modifier = Modifier.fillMaxWidth(),
                color = ProgressIndicatorDefaults.linearColor,
                trackColor = ProgressIndicatorDefaults.linearTrackColor,
                strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )

            Text(viewModel.questions[viewModel.currentQuestionIndex].question)

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black, RoundedCornerShape(8.dp)),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(stringResource(R.string.answer_selection_text))

                viewModel.questions[viewModel.currentQuestionIndex].options.forEach { option ->
                    Row(
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        CustomRadioButton(
                            option,
                            viewModel.selectedAnswerOption,
                            viewModel::onAnswerOptionChange
                        )
                    }
                }
            }


            if (viewModel.finishedQuizQuestions) {
                CustomButton(stringResource(R.string.answer_submit_button_text), onNavigate)
            }
            else {
                CustomButton(stringResource(R.string.answer_submit_button_text), viewModel::onAnswerSubmit)
            }

        }
    }
}