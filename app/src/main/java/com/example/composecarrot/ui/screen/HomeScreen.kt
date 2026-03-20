package com.example.composecarrot.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composecarrot.R
import com.example.composecarrot.model.Product
import com.example.composecarrot.ui.component.FilterBar
import com.example.composecarrot.ui.component.HomeTopBar
import com.example.composecarrot.ui.component.ProductCard
import com.example.composecarrot.ui.component.WriteButton

@Composable
fun HomeScreen() {
    val products = listOf(
        Product(
            name = "산산기어 스웨트집업(마지막가격)",
            distance = "3.4km",
            imageResource = R.drawable.img_product1,
            city = "위례동",
            createTime = "15분 전",
            price = "70,000원",
            likeCount = 8
        ),
        Product(
            name = "산산기어 스웨트집업(마지막가격)",
            distance = "3.4km",
            imageResource = R.drawable.img_product1,
            city = "위례동",
            createTime = "15분 전",
            price = "70,000원",
            likeCount = 8
        ),
        Product(
            name = "산산기어 스웨트집업(마지막가격)",
            distance = "3.4km",
            imageResource = R.drawable.img_product1,
            city = "위례동",
            createTime = "15분 전",
            price = "70,000원",
            likeCount = 8
        ),
        Product(
            name = "산산기어 스웨트집업(마지막가격)",
            distance = "3.4km",
            imageResource = R.drawable.img_product1,
            city = "위례동",
            createTime = "15분 전",
            price = "70,000원",
            likeCount = 8
        ),
        Product(
            name = "산산기어 스웨트집업(마지막가격)",
            distance = "3.4km",
            imageResource = R.drawable.img_product1,
            city = "위례동",
            createTime = "15분 전",
            price = "70,000원",
            likeCount = 8
        ),
        Product(
            name = "산산기어 스웨트집업(마지막가격)",
            distance = "3.4km",
            imageResource = R.drawable.img_product1,
            city = "위례동",
            createTime = "15분 전",
            price = "70,000원",
            likeCount = 8
        ),
        Product(
            name = "산산기어 스웨트집업(마지막가격)",
            distance = "3.4km",
            imageResource = R.drawable.img_product1,
            city = "위례동",
            createTime = "15분 전",
            price = "70,000원",
            likeCount = 8
        ),
        Product(
            name = "산산기어 스웨트집업(마지막가격)",
            distance = "3.4km",
            imageResource = R.drawable.img_product1,
            city = "위례동",
            createTime = "15분 전",
            price = "70,000원",
            likeCount = 8
        ),
        Product(
            name = "산산기어 스웨트집업(마지막가격)",
            distance = "3.4km",
            imageResource = R.drawable.img_product1,
            city = "위례동",
            createTime = "15분 전",
            price = "70,000원",
            likeCount = 8
        ),
        Product(
            name = "산산기어 스웨트집업(마지막가격)",
            distance = "3.4km",
            imageResource = R.drawable.img_product1,
            city = "위례동",
            createTime = "15분 전",
            price = "70,000원",
            likeCount = 8
        ),
    )

    Scaffold(
        topBar = {
            HomeTopBar(
                city = "가락2동",
                onSearchClick = { },
                onMenuClick = { },
                onNotificationClick = { },
                modifier = Modifier
                    .padding(vertical = 27.dp)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
        ) {
            LazyColumn {
                item {
                    FilterBar(
                        onResetClick = { },
                        options = listOf("가락2동 외 59", "가격", "카테고리", "정확도순"),
                        modifier = Modifier
                            .padding(horizontal = 14.dp)
                    )
                }

                items(products) { product ->
                    ProductCard(
                        name = product.name,
                        distance = product.distance,
                        imageResource = product.imageResource,
                        city = product.city,
                        createTime = product.createTime,
                        price = product.price,
                        likeCount = product.likeCount,
                        chatCount = product.chatCount
                    )

                    HorizontalDivider(
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .padding(bottom = 30.dp, end = 16.dp)
                    .align(Alignment.BottomEnd)
            ) {
                WriteButton(
                    text = "글쓰기",
                    onClick = { },
                )
            }
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    HomeScreen()
}