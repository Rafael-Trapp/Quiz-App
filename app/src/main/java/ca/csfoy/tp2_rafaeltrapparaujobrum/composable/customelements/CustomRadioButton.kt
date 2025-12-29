package ca.csfoy.tp2_rafaeltrapparaujobrum.composable.customelements

import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun CustomRadioButton(answerOption: String, answerSelected: String, onAnswerSelect: (String) -> Unit) {
    RadioButton(
        selected = (answerOption == answerSelected),
        onClick = {onAnswerSelect(answerOption)}
    )
    Text(
        text = answerOption
    )
}