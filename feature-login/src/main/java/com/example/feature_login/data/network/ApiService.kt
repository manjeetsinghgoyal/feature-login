package com.example.feature_login.data.network

import com.example.feature_login.data.network.dto.LoginRequestDto
import com.example.feature_login.data.network.dto.LoginResponseDto
import retrofit2.http.Body
import retrofit2.http.POST


interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): LoginResponseDto
}
