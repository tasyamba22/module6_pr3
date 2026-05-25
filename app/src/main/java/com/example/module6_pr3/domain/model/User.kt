package com.example.module6_pr3.domain.model

data class User(
    val id: Int,
    val username: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val image: String? = null,
    val phone: String? = null,
    val address: String? = null
)