import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_pr3.domain.model.User
import com.example.module6_pr3.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.module6_pr3.data.remote.dto.LoginRequest
import kotlinx.coroutines.launch

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val user: User) : LoginState()
    data class Error(val message: String) : LoginState()
    object LoggedOut : LoginState()
}

class LoginViewModel(private val loginUseCase: LoginUseCase) : ViewModel() {
    private val _state = MutableStateFlow<LoginState>(LoginState.Idle)
    val state: StateFlow<LoginState> = _state

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _state.value = LoginState.Loading
            try {
                val user = loginUseCase(username, password)
                _state.value = LoginState.Success(user)
            } catch (e: Exception) {
                _state.value = LoginState.Error(e.message ?: "Неизвестная ошибка")
            }
        }
    }

    fun setLoggedOut() {
        _state.value = LoginState.LoggedOut
    }

    fun resetState() {
        _state.value = LoginState.Idle
    }
}