package com.example.feature_login.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feature_login.domain.usecase.LoginUseCase
import com.example.feature_login.domain.ResultState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state

    fun onEmailChange(email: String) = _state.update { it.copy(email = email, error = null) }
    fun onPasswordChange(password: String) = _state.update { it.copy(password = password, error = null) }

    fun login() {
        val s = _state.value
        viewModelScope.launch {
            _state.update { it.copy(loading = true, error = null) }
            when (val res = loginUseCase(s.email, s.password)) {
                is ResultState.Success -> _state.update { it.copy(loading = false, user = res.value) }
                is ResultState.Error -> _state.update { it.copy(loading = false, error = res.throwable.message) }
                else -> _state.update { it.copy(loading = false, error = "Unknown result") }
            }
        }
    }
}
