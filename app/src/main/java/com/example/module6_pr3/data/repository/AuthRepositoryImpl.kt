package com.example.module6_pr3.data.repository

import com.example.module6_pr3.data.local.TokenDataStore
import com.example.module6_pr3.data.remote.AuthApi
import com.example.module6_pr3.data.remote.dto.LoginRequest
import com.example.module6_pr3.domain.model.User
import com.example.module6_pr3.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val api: AuthApi,
    private val tokenDataStore: TokenDataStore
) : AuthRepository {

    override suspend fun login(username: String, password: String): User {
        val response = api.login(username, password)
        tokenDataStore.saveToken(response.accessToken)

        return User(
            id = response.id,
            firstName = response.firstName,
            lastName = response.lastName,
            username = response.username,
            email = response.email,
            image = response.image ?: ""
        )
    }

    override suspend fun getUsers(token: String): List<User> {
        val response = api.getUsers(token)  // Теперь получаем UsersResponse
        return response.users.map { dto ->
            User(
                id = dto.id,
                firstName = dto.firstName,
                lastName = dto.lastName,
                username = dto.username,
                email = dto.email,
                image = dto.image ?: ""
            )
        }
    }

    override suspend fun getUserById(id: Int, token: String): User {
        val dto = api.getUserById(token, id)
        return User(
            id = dto.id,
            firstName = dto.firstName,
            lastName = dto.lastName,
            username = dto.username,
            email = dto.email,
            image = dto.image
        )
    }

    override suspend fun logout() {
        tokenDataStore.clearToken()
    }

    override suspend fun getToken(): String? {
        return tokenDataStore.getToken()  // ← исправлено: возвращаем токен из DataStore
    }
}