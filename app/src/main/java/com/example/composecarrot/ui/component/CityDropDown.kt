package com.example.composecarrot.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composecarrot.R
import com.example.composecarrot.ui.theme.CarrotTheme

@Composable
fun CityDropDown(
    city: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = city,
            style = CarrotTheme.typography.titleExtb24,
        )

        Icon(
            painter = painterResource(R.drawable.ic_direction_down),
            contentDescription = "지역 드롭다운",
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CityDropDownPreview() {
    CityDropDown(
        city = "가락2동",
    )
}
