package com.miguelapp.android.presentation.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.miguelapp.android.core.security.AuthState
import com.miguelapp.android.core.security.KeychainKey
import com.miguelapp.android.core.security.KeychainStorage
import com.miguelapp.android.data.network.AuthClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.regex.Pattern

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val showPassword: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isAuthenticated: Boolean = false
)

class LoginViewModel(
    private val authClient: AuthClient,
    private val keychainStorage: KeychainStorage
) : ViewModel() {
    
    companion object {
        private const val TAG = "LoginViewModel"
    }
    
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()
    
    private val authState = AuthState.getInstance()
    
    private val emailPattern = Pattern.compile(
        "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$",
        Pattern.CASE_INSENSITIVE
    )
    
    fun updateEmail(email: String) {
        _uiState.value = _uiState.value.copy(email = email)
    }
    
    fun updatePassword(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
    }
    
    fun togglePasswordVisibility() {
        _uiState.value = _uiState.value.copy(showPassword = !_uiState.value.showPassword)
    }
    
    fun isEmailValid(): Boolean {
        val normalised = _uiState.value.email.trim().lowercase()
        return emailPattern.matcher(normalised).matches()
    }
    
    fun canSubmit(): Boolean {
        return isEmailValid() && _uiState.value.password.length >= 8 && !_uiState.value.isLoading
    }
    
    fun submit() {
        if (!canSubmit()) return
        
        viewModelScope.launch {
            try {
                Log.d(TAG, "Iniciando login...")
                _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
                
                val normalisedEmail = _uiState.value.email.trim().lowercase()
                Log.d(TAG, "Email normalizado: $normalisedEmail")
                
                val result = authClient.login(normalisedEmail, _uiState.value.password)
                
                result.fold(
                    onSuccess = { auth ->
                        Log.d(TAG, "Login exitoso, guardando tokens...")
                        keychainStorage.save(KeychainKey.ACCESS_TOKEN, auth.accessToken)
                        keychainStorage.save(KeychainKey.REFRESH_TOKEN, auth.refreshToken)
                        keychainStorage.save(KeychainKey.USER_ID, auth.userId)
                        
                        authState.setAuthenticated(
                            userId = auth.userId,
                            accessToken = auth.accessToken,
                            refreshToken = auth.refreshToken
                        )
                        
                        _uiState.value = _uiState.value.copy(
                            isAuthenticated = true,
                            isLoading = false
                        )
                        Log.d(TAG, "Login completado")
                    },
                    onFailure = { error ->
                        Log.e(TAG, "Error en login: ${error.message}", error)
                        _uiState.value = _uiState.value.copy(
                            errorMessage = error.message ?: "Error de inicio de sesión. Inténtalo de nuevo.",
                            isLoading = false
                        )
                    }
                )
            } catch (e: Exception) {
                Log.e(TAG, "Excepción inesperada en submit", e)
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Error inesperado: ${e.message}",
                    isLoading = false
                )
            }
        }
    }
}
