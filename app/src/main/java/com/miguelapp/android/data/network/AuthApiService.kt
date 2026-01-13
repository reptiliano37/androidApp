package com.miguelapp.android.data.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
}
