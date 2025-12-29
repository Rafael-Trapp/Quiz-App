package ca.csfoy.tp2_rafaeltrapparaujobrum.composable.customelements

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CustomTextField(textValue: String, fieldName: String, onTextFieldChange: (String) -> Unit) {
    OutlinedTextField(
        value = textValue,
        onValueChange = { onTextFieldChange(it)},
        label = { Text(fieldName,) },
        modifier = Modifier.fillMaxWidth(),
    )
}