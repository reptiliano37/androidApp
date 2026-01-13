package com.miguelapp.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.miguelapp.android.core.security.AuthState
import com.miguelapp.android.core.security.KeychainStorage
import com.miguelapp.android.data.network.AppointmentAPI
import com.miguelapp.android.data.network.AuthClient
import com.miguelapp.android.data.network.RetrofitClient
import com.miguelapp.android.data.repository.AppointmentRepositoryImpl
import com.miguelapp.android.presentation.MainScreen
import com.miguelapp.android.presentation.auth.LoginScreen
import com.miguelapp.android.presentation.auth.LoginViewModel
import com.miguelapp.android.ui.theme.MiguelAppTheme

class MainActivity : ComponentActivity() {
    private lateinit var keychainStorage: KeychainStorage
    private lateinit var authClient: AuthClient
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize dependencies
        keychainStorage = KeychainStorage(this)
        authClient = AuthClient.getInstance(RetrofitClient.authApiService)
        
        setContent {
            MiguelAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
    
    @Composable
    fun AppNavigation() {
        val authState = AuthState.getInstance()
        val authStateData by authState.state.collectAsState()
        var isAuthenticated by remember { mutableStateOf(authStateData.isAuthenticated) }
        
        LaunchedEffect(authStateData) {
            isAuthenticated = authStateData.isAuthenticated
        }
        
        if (isAuthenticated) {
            MainScreen()
        } else {
            val loginViewModel = LoginViewModel(authClient, keychainStorage)
            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess = { isAuthenticated = true }
            )
        }
    }
}
