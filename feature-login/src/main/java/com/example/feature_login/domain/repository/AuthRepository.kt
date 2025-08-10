package com.example.feature_login.domain.repository

import com.example.feature_login.domain.model.User
import com.example.feature_login.domain.ResultState

interface AuthRepository {
    suspend fun login(email: String, password: String): ResultState<User>
}
