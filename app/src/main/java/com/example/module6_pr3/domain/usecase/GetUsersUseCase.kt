package com.example.module6_pr3.domain.usecase

import com.example.module6_pr3.domain.model.User
import com.example.module6_pr3.domain.repository.AuthRepository

class GetUsersUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(token: String): List<User> {
        return repository.getUsers(token)
    }
}