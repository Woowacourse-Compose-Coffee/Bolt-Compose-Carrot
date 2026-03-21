package com.example.composecarrot.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composecarrot.R

@Composable
fun TopBarButtonGroup(
    onSearchClick: () -> Unit,
    onMenuClick: () -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_search),
            contentDescription = "검색",
            modifier = Modifier
                .clickable(onClick = onSearchClick)
        )

        Icon(
            painter = painterResource(R.drawable.ic_menu_hamburger),
            contentDescription = "메뉴",
            modifier = Modifier
                .clickable(onClick = onMenuClick)
        )

        Icon(
            painter = painterResource(R.drawable.ic_notification_lg),
            contentDescription = "알림",
            tint = Color.Unspecified,
            modifier = Modifier
                .clickable(onClick = onNotificationClick)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TopBarButtonGroupPreview() {
    TopBarButtonGroup(
        onSearchClick = {},
        onMenuClick = {},
        onNotificationClick = {}
    )
}
