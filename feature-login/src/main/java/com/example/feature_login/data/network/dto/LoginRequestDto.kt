package com.example.feature_login.data.network.dto

data class LoginRequestDto(val email: String, val password: String)
data class LoginResponseDto(val id: String, val name: String, val email: String)
