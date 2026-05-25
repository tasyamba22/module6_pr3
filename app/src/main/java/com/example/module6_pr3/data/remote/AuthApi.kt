package com.example.module6_pr3.data.remote

import com.example.module6_pr3.data.remote.dto.LoginRequest
import com.example.module6_pr3.data.remote.dto.LoginResponse
import com.example.module6_pr3.data.remote.dto.UserDto
import com.example.module6_pr3.data.remote.dto.UsersResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthApi(
    private val client: HttpClient
) {
    private val baseUrl = "https://dummyjson.com"

    suspend fun login(username: String, password: String): LoginResponse {
        return client.post {
            url("$baseUrl/auth/login")
            contentType(ContentType.Application.Json)
            setBody(LoginRequest(username, password))
        }.body()
    }

    suspend fun getUsers(token: String): UsersResponse {
        return client.get {
            url("$baseUrl/users")
            header("Authorization", "Bearer $token")
        }.body()
    }

    suspend fun getUserById(token: String, id: Int): UserDto {
        return client.get {
            url("$baseUrl/users/$id")
            header("Authorization", "Bearer $token")
        }.body()
    }
}