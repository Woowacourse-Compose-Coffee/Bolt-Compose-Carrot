package com.example.composecarrot.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composecarrot.ui.theme.CarrotTheme

@Composable
fun WriteButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .clip(CircleShape),
        colors = ButtonDefaults.buttonColors(
            containerColor = CarrotTheme.color.orange1,
            contentColor = CarrotTheme.color.white,
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 15.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "글쓰기",
            tint = CarrotTheme.color.white,
        )

        Spacer(modifier = Modifier.width(1.dp))

        Text(
            text = text,
            style = CarrotTheme.typography.bodyB17
        )
    }
}

@Preview
@Composable
private fun WriteButtonPreview() {
    WriteButton(
        text = "글쓰기",
        onClick = {},
    )
}
