package com.example.feature_login.domain.usecase

import com.example.feature_login.domain.repository.AuthRepository
import com.example.feature_login.domain.model.User
import com.example.feature_login.domain.ResultState
import android.util.Patterns

class LoginUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): ResultState<User> {
        if (email.isBlank() || password.isBlank()) {
            return ResultState.Error(Throwable("Email and password must not be empty"))
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return ResultState.Error(Throwable("Invalid email"))
        }
        return repo.login(email.trim(), password)
    }
}
