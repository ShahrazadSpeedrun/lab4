package com.example.lab3.model

data class Book(
    val id: Int,
    var title: String,
    var author: String,
    var year: Int,
    var rating: Float = 0f
)