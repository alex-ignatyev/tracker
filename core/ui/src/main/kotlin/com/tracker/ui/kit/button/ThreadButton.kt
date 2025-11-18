package com.tracker.ui.kit.button

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tracker.ui.theme.ThreadTheme

@Composable
fun ThreadButton(
    modifier: Modifier = Modifier,
    textModifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit
) {
    Button(
        modifier = modifier.then(
            Modifier.background(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(14.dp)
            )
        ),
        onClick = onClick,
        contentPadding = PaddingValues(vertical = 18.dp, horizontal = 68.dp)
    ) {
        Text(
            modifier = textModifier,
            text = text,
            style = MaterialTheme.typography.displayMedium
        )
    }
}

@Preview
@Composable
private fun ThreadButtonPreview() {
    ThreadTheme {
        ThreadButton(
            text = "Далее",
            onClick = {}
        )
    }
}
