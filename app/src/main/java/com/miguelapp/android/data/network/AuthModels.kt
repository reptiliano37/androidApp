package com.miguelapp.android.data.network

data class AuthResponse(
    val accessToken: String,
    val refreshToken: String,
    val userId: String
)

data class LoginRequest(
    val email: String,
    val password: String
)
