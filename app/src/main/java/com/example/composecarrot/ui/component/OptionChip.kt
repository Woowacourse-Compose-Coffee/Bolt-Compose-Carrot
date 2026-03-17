package com.example.composecarrot.ui.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composecarrot.R
import com.example.composecarrot.ui.theme.CarrotTheme

@Composable
fun OptionDropDown(
    text: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(CircleShape)
            .border(
                width = 1.dp,
                color = CarrotTheme.color.gray3,
                shape = CircleShape,
            )
            .padding(horizontal = 11.dp, vertical = 9.dp),
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = text,
            style = CarrotTheme.typography.bodyB14,
            color = CarrotTheme.color.gray8,
        )

        Icon(
            painter = painterResource(R.drawable.ic_direction_down),
            contentDescription = "$text 옵션",
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OptionDropDownPreview() {
    OptionDropDown(
        text = "가격",
        modifier = Modifier.padding(16.dp),
    )
}
