package com.example.feature_login.login

import com.example.feature_login.domain.model.User

data class LoginState(
    val email: String = "",
    val password: String = "",
    val loading: Boolean = false,
    val user: User? = null,
    val error: String? = null
)
