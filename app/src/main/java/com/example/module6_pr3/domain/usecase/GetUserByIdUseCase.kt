package com.example.module6_pr3.domain.usecase

import com.example.module6_pr3.domain.model.User
import com.example.module6_pr3.domain.repository.AuthRepository

class GetUserByIdUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(id: Int, token: String): User {
        return repository.getUserById(id, token)
    }
}