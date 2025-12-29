package ca.csfoy.tp2_rafaeltrapparaujobrum.composable

import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ca.csfoy.tp2_rafaeltrapparaujobrum.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Tp2TopAppBar() {
    TopAppBar(
        title = {
            Text(
                text = stringResource(R.string.top_app_bar_title)
            )
        },
        navigationIcon = {
            Icon(
                painter = painterResource(id = R.drawable.app_logo),
                tint = Color.Unspecified,
                contentDescription = null,
                modifier = Modifier.size(120.dp)
            )
        }
    )
}