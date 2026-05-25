package com.example.module6_pr3.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_pr3.domain.model.User
import com.example.module6_pr3.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UsersListState {
    object Loading : UsersListState()
    data class Success(val users: List<User>) : UsersListState()
    data class Error(val message: String) : UsersListState()
}

class UsersListViewModel(private val getUsersUseCase: GetUsersUseCase) : ViewModel() {
    private val _state = MutableStateFlow<UsersListState>(UsersListState.Loading)
    val state: StateFlow<UsersListState> = _state

    fun loadUsers(token: String) {
        viewModelScope.launch {
            _state.value = UsersListState.Loading
            try {
                val users = getUsersUseCase(token)
                _state.value = UsersListState.Success(users)
            } catch (e: Exception) {
                _state.value = UsersListState.Error(e.message ?: "Неизвестная ошибка")
            }
        }
    }
}