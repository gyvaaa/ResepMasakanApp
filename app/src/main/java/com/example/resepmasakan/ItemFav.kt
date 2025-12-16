package com.example.resepmasakan

data class Item(
    val title: String,
    val ingredients: String,
    val steps: String,
    val imageRes: Int,
    var isFavorite: Boolean = false
)