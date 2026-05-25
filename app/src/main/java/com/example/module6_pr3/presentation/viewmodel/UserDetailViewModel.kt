package com.example.module6_pr3.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_pr3.domain.model.User
import com.example.module6_pr3.domain.usecase.GetUserByIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class UserDetailViewModel @Inject constructor(
    private val getUserByIdUseCase: GetUserByIdUseCase
) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user

    fun loadUser(id: Int, token: String) {
        viewModelScope.launch {
            try {
                val loadedUser = getUserByIdUseCase(id, token)
                _user.value = loadedUser
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}