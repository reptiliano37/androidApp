package com.miguelapp.android.data.network

import android.util.Log

sealed class AuthError : Exception() {
    object InvalidResponse : AuthError()
    data class HttpStatus(val code: Int, override val message: String) : AuthError()
    data class NetworkError(override val message: String) : AuthError()
    object Decoding : AuthError()
    
    override val message: String
        get() = when (this) {
            is InvalidResponse -> "Respuesta inválida del servidor."
            is HttpStatus -> "Error del servidor ($code): $message"
            is NetworkError -> "Error de conexión: $message"
            is Decoding -> "No se pudo interpretar la respuesta."
        }
}

class AuthClient(private val apiService: AuthApiService) {
    
    companion object {
        private const val TAG = "AuthClient"
        
        @Volatile
        private var instance: AuthClient? = null
        
        fun getInstance(apiService: AuthApiService): AuthClient {
            return instance ?: synchronized(this) {
                instance ?: AuthClient(apiService).also { instance = it }
            }
        }
    }
    
    suspend fun login(email: String, password: String): Result<AuthResponse> {
        return try {
            Log.d(TAG, "Intentando login para: $email")
            val response = apiService.login(LoginRequest(email, password))
            
            if (response.isSuccessful) {
                response.body()?.let { authResponse ->
                    Log.d(TAG, "Login exitoso")
                    Result.success(authResponse)
                } ?: run {
                    Log.e(TAG, "Respuesta exitosa pero body es null")
                    Result.failure(AuthError.InvalidResponse)
                }
            } else {
                val errorMsg = response.errorBody()?.string() ?: "Error desconocido"
                Log.e(TAG, "Error HTTP ${response.code()}: $errorMsg")
                Result.failure(AuthError.HttpStatus(response.code(), errorMsg))
            }
        } catch (e: java.net.UnknownHostException) {
            Log.e(TAG, "Error de red - UnknownHost", e)
            Result.failure(AuthError.NetworkError("No se puede conectar al servidor. Verifica tu conexión."))
        } catch (e: java.net.SocketTimeoutException) {
            Log.e(TAG, "Error de red - Timeout", e)
            Result.failure(AuthError.NetworkError("Tiempo de espera agotado. Intenta nuevamente."))
        } catch (e: java.io.IOException) {
            Log.e(TAG, "Error de red - IOException", e)
            Result.failure(AuthError.NetworkError("Error de conexión: ${e.message}"))
        } catch (e: Exception) {
            Log.e(TAG, "Error inesperado", e)
            Result.failure(AuthError.NetworkError("Error inesperado: ${e.message}"))
        }
    }
}
