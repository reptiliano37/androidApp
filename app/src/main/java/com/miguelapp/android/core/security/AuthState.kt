package com.miguelapp.android.core.security

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AuthStateData(
    val isAuthenticated: Boolean = false,
    val userId: String? = null,
    val accessToken: String? = null,
    val refreshToken: String? = null
)

class AuthState private constructor() {
    
    private val _state = MutableStateFlow(AuthStateData())
    val state: StateFlow<AuthStateData> = _state.asStateFlow()
    
    fun setAuthenticated(userId: String, accessToken: String, refreshToken: String) {
        _state.value = AuthStateData(
            isAuthenticated = true,
            userId = userId,
            accessToken = accessToken,
            refreshToken = refreshToken
        )
    }
    
    fun setUnauthenticated() {
        _state.value = AuthStateData(isAuthenticated = false)
    }
    
    companion object {
        @Volatile
        private var instance: AuthState? = null
        
        fun getInstance(): AuthState {
            return instance ?: synchronized(this) {
                instance ?: AuthState().also { instance = it }
            }
        }
    }
}
