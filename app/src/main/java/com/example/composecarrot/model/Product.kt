package com.example.composecarrot.model

data class Product(
    val name: String,
    val imageResource: Int,
    val city: String,
    val createTime: String,
    val price: String,
    val distance: String? = null,
    val chatCount: Int? = null,
    val likeCount: Int? = null,
)
