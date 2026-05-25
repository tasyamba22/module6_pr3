package com.example.module6_pr3

import LoginViewModel
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.module6_pr3.data.local.TokenDataStore
import com.example.module6_pr3.data.remote.AuthApi
import com.example.module6_pr3.data.repository.AuthRepositoryImpl
import com.example.module6_pr3.domain.usecase.GetUserByIdUseCase
import com.example.module6_pr3.domain.usecase.GetUsersUseCase
import com.example.module6_pr3.domain.usecase.LoginUseCase
import com.example.module6_pr3.domain.usecase.LogoutUseCase
import com.example.module6_pr3.presentation.navigation.Screen
import com.example.module6_pr3.presentation.ui.AuthTheme
import com.example.module6_pr3.presentation.ui.UsersListScreen
import com.example.module6_pr3.presentation.viewmodel.UserDetailViewModel
import com.example.module6_pr3.presentation.viewmodel.UsersListViewModel
import com.prac.prac3.presentation.ui.screen.LoginScreen
import com.prac.prac3.presentation.ui.screen.UserDetailScreen
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val httpClient = HttpClient {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
            install(Logging) {
                level = LogLevel.BODY
            }
        }

        val api = AuthApi(httpClient)
        val tokenDataStore = TokenDataStore(applicationContext)
        val repository = AuthRepositoryImpl(api, tokenDataStore)

        val loginUseCase = LoginUseCase(repository)
        val getUsersUseCase = GetUsersUseCase(repository)
        val getUserByIdUseCase = GetUserByIdUseCase(repository)
        val logoutUseCase = LogoutUseCase(repository)

        setContent {
            AuthTheme {
                val currentScreen = remember { mutableStateOf<Screen>(Screen.Login) }
                val currentToken = remember { mutableStateOf<String?>(null) }
                val scope = rememberCoroutineScope()

                val loginViewModel = viewModel { LoginViewModel(loginUseCase) }
                val usersListViewModel = viewModel { UsersListViewModel(getUsersUseCase) }
                val detailViewModel = viewModel { UserDetailViewModel(getUserByIdUseCase) }

                when (val screen = currentScreen.value) {
                    Screen.Login -> {
                        LoginScreen(
                            viewModel = loginViewModel,
                            onLoginSuccess = {
                                scope.launch {
                                    currentToken.value = repository.getToken()
                                    currentToken.value?.let { token ->
                                        usersListViewModel.loadUsers(token)
                                        currentScreen.value = Screen.UsersList
                                    }
                                }
                            }
                        )
                    }
                    Screen.UsersList -> {
                        UsersListScreen(
                            viewModel = usersListViewModel,
                            token = currentToken.value ?: "",
                            onUserClick = { user ->
                                detailViewModel.loadUser(user.id, currentToken.value ?: "")
                                currentScreen.value = Screen.UserDetail(user)
                            }
                        )
                    }
                    is Screen.UserDetail -> {
                        UserDetailScreen(
                            user = screen.user,
                            onBackClick = { currentScreen.value = Screen.UsersList },
                            onLogoutClick = {
                                scope.launch {
                                    logoutUseCase()
                                    currentToken.value = null
                                    currentScreen.value = Screen.Login
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}