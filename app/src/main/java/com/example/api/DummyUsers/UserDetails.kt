package com.example.api.DummyUsers

data class UserDetails(
    val limit: Int,
    val skip: Int,
    val total: Int,
    val users: List<User>
)