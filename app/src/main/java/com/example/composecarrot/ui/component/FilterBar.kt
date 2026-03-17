package com.example.composecarrot.ui.component

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composecarrot.R
import com.example.composecarrot.ui.theme.CarrotTheme

@Composable
fun FilterBar(
    onResetClick: () -> Unit,
    options: List<String>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .clip(CircleShape)
                .border(
                    width = 1.dp,
                    color = CarrotTheme.color.gray3,
                    shape = CircleShape,
                )
                .clickable(onClick = onResetClick)
                .padding(8.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_reset),
                contentDescription = "필터 리셋",
                tint = Color.Unspecified,
            )
        }

        options.forEach {
            OptionDropDown(
                text = it,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FilterBarPreview() {
    FilterBar(
        onResetClick = {},
        options = listOf("가락동 59", "가격", "카테고리", "정확도순")
    )
}
