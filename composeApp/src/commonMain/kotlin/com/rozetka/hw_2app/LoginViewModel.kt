
package com.rozetka.hw_2app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rozetka.hw_2app.data.LoginRepository
import com.rozetka.hw_2app.data.RedditPost
import com.rozetka.hw_2app.data.RedditRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch


data class LoginUiState(
    val login: String = "",
    val pass: String = "",
    val isLoginButtonActive: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class LoginUiEvent {
    data object LoginSuccessEvent : LoginUiEvent()
}

class LoginViewModel(
    private val loginRepository: LoginRepository = LoginRepository()
) : ViewModel() {

    private val _state = MutableStateFlow(LoginUiState())
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    private val _events = MutableSharedFlow<LoginUiEvent>()
    val events: SharedFlow<LoginUiEvent> = _events.asSharedFlow()

    fun onUsernameChanged(newLogin: String) {
        _state.update { it.copy(
            login = newLogin,
            error = null,
            isLoginButtonActive = newLogin.isNotBlank() && it.pass.isNotBlank()
        ) }
    }

    fun onPasswordChanged(newPass: String) {
        _state.update { it.copy(
            pass = newPass,
            error = null,
            isLoginButtonActive = it.login.isNotBlank() && newPass.isNotBlank()
        ) }
    }

    fun onLoginClicked() {
        val currentState = state.value
        if (!currentState.isLoginButtonActive) return

        _state.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val result = loginRepository.login(currentState.login, currentState.pass)
            result.onSuccess {
                _state.update { it.copy(isLoading = false) }
                _events.emit(LoginUiEvent.LoginSuccessEvent)
            }.onFailure { exception ->
                _state.update { it.copy(isLoading = false, error = exception.message) }
            }
        }
    }
}


class MainViewModel(
    private val repository: RedditRepository = RedditRepository()
) : ViewModel() {
    private val _items = MutableStateFlow<List<RedditPost>>(emptyList())
    val items: StateFlow<List<RedditPost>> = _items.asStateFlow()

    init {
        _items.value = repository.getFeed()
    }
}