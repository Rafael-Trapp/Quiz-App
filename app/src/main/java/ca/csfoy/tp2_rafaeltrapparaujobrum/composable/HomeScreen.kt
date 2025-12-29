package ca.csfoy.tp2_rafaeltrapparaujobrum.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ca.csfoy.tp2_rafaeltrapparaujobrum.R
import ca.csfoy.tp2_rafaeltrapparaujobrum.composable.customelements.CustomButton
import ca.csfoy.tp2_rafaeltrapparaujobrum.composable.customelements.CustomDropdownMenu
import ca.csfoy.tp2_rafaeltrapparaujobrum.composable.customelements.CustomTextField
import ca.csfoy.tp2_rafaeltrapparaujobrum.viewmodels.QuizViewModel

@Composable
fun HomeScreen(
    innerPadding: PaddingValues,
    viewModel: QuizViewModel,
    onNavigate : () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(innerPadding)
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CustomTextField(
            viewModel.pseudo,
            stringResource(R.string.pseudo_textField_label),
            viewModel::onPseudoChange
        )
        CustomTextField(
            viewModel.numberOfQuestions,
            stringResource(R.string.nb_questions_textfield_label),
            viewModel::onNumberOfQuestionsChange
        )
        CustomDropdownMenu(
            viewModel.availableCategories,
            viewModel.selectedQuizCategory,
            stringResource(R.string.select_category_dropdown_label),
            viewModel::onSelectedQuizCategoryChange
        )
        CustomDropdownMenu(
            viewModel.availableDifficulties,
            viewModel.selectedLevelDifficulty,
            stringResource(R.string.select_difficulty_dropdown_label),
            viewModel::onLevelDifficultyChange
        )
        if (!viewModel.pseudo.isEmpty() && (viewModel.numberOfQuestions.toIntOrNull() ?: 0) > 0) {
            CustomButton(
                stringResource(R.string.start_quiz_button_text),
                onNavigate
            )
        }
    }
}