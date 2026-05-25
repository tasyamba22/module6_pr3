package com.example.module6_pr3.domain.repository

import com.example.module6_pr3.domain.model.User

interface AuthRepository {
    suspend fun login(username: String, password: String): User
    suspend fun getUsers(token: String): List<User>
    suspend fun getUserById(id: Int, token: String): User
    suspend fun logout()
    suspend fun getToken(): String?
}