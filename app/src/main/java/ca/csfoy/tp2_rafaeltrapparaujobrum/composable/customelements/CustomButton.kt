package ca.csfoy.tp2_rafaeltrapparaujobrum.composable.customelements

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun CustomButton(
    buttonText: String,
    onButtonClick: () -> Unit
) {
    Button(
        onClick = {onButtonClick()}
    ) {
        Text(buttonText)
    }
}