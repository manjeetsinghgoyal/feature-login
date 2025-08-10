package com.example.feature_login.data.repository

import com.example.feature_login.data.network.ApiService
import com.example.feature_login.data.network.dto.LoginRequestDto
import com.example.feature_login.domain.ResultState
import com.example.feature_login.domain.model.User
import com.example.feature_login.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: ApiService
) : AuthRepository {

    override suspend fun login(email: String, password: String): ResultState<User> {
        return try {
            val resp = api.login(LoginRequestDto(email, password))
            ResultState.Success(User(resp.id, resp.name, resp.email))
        } catch (t: Throwable) {
            ResultState.Error(t)
        }
    }
}
