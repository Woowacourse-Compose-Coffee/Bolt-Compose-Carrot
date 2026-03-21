package com.example.composecarrot.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composecarrot.R
import com.example.composecarrot.ui.theme.CarrotTheme

@Composable
fun ProductCard(
    name: String,
    imageResource: Int,
    city: String,
    price: String,
    createTime: String,
    modifier: Modifier = Modifier,
    distance: String? = null,
    chatCount: Int? = null,
    likeCount: Int? = null,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 17.dp)
    ) {
        Row {
            Image(
                painter = painterResource(imageResource),
                contentDescription = "$name 사진",
                modifier = Modifier
                    .size(108.dp)
                    .clip(RoundedCornerShape(6.dp))
            )

            Spacer(modifier = Modifier.width(17.dp))

            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                Text(
                    text = name,
                    style = CarrotTheme.typography.bodyMd17,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )

                ProductMeta(
                    city = city,
                    createTime = createTime,
                    distance = distance,
                )

                Text(
                    text = price,
                    style = CarrotTheme.typography.bodySb17_08,
                )
            }

            Spacer(modifier = Modifier.width(11.dp))

            Icon(
                painter = painterResource(R.drawable.ic_menu_kebab_gray),
                contentDescription = "상품 메뉴",
                modifier = Modifier
                    .size(18.dp)
            )
        }

        ProductInteractionBar(
            chatCount = chatCount,
            likeCount = likeCount,
            modifier = Modifier
                .align(Alignment.BottomEnd),
        )
    }
}

@Composable
private fun ProductInteractionBar(
    modifier: Modifier = Modifier,
    chatCount: Int? = null,
    likeCount: Int? = null,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        if (chatCount != null) {
            Icon(
                painter = painterResource(R.drawable.ic_chat),
                contentDescription = "채팅",
                modifier = Modifier
                    .size(18.dp),
            )

            Text(
                text = chatCount.toString(),
                style = CarrotTheme.typography.bodyMd13_013,
                color = CarrotTheme.color.gray6,
            )
        }

        if (likeCount != null) {
            Icon(
                painter = painterResource(R.drawable.ic_like),
                contentDescription = "좋아요",
                modifier = Modifier
                    .size(18.dp),
            )

            Text(
                text = likeCount.toString(),
                style = CarrotTheme.typography.bodyMd13_013,
                color = CarrotTheme.color.gray6,
            )
        }
    }
}

@Composable
private fun ProductMeta(
    city: String,
    createTime: String,
    modifier: Modifier = Modifier,
    distance: String? = null,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (distance != null) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(1.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_location),
                    contentDescription = "거리",
                    tint = CarrotTheme.color.gray5
                )

                Text(
                    text = distance,
                    style = CarrotTheme.typography.bodyMd14,
                    color = CarrotTheme.color.gray6,
                )
            }

            Text(
                text = "·",
                style = CarrotTheme.typography.bodyMd14,
                color = CarrotTheme.color.gray6,
            )
        }

        Text(
            text = city,
            style = CarrotTheme.typography.bodyMd14,
            color = CarrotTheme.color.gray6,
        )

        Text(
            text = "·",
            style = CarrotTheme.typography.bodyMd14,
            color = CarrotTheme.color.gray6,
        )

        Text(
            text = createTime,
            style = CarrotTheme.typography.bodyMd14,
            color = CarrotTheme.color.gray6,
        )
    }
}


@Preview(showBackground = true)
@Composable
private fun ProductCardPreview() {
    ProductCard(
        name = "산산기어 스웻집업(마지막가격)",
        distance = "3.4km",
        imageResource = R.drawable.img_product1,
        city = "위례동",
        createTime = "15분 전",
        price = "70,000원",
        likeCount = 8
    )
}
