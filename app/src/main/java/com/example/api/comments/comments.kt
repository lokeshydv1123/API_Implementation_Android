package com.example.api.comments

data class comments(
    val comments: List<Comment>,
    val limit: Int,
    val skip: Int,
    val total: Int
)