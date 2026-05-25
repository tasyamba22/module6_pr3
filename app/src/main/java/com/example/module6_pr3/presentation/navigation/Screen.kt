package com.example.module6_pr3.presentation.navigation

import com.example.module6_pr3.domain.model.User

sealed class Screen {
    object Login : Screen()
    object UsersList : Screen()
    data class UserDetail(val user: User) : Screen()
}