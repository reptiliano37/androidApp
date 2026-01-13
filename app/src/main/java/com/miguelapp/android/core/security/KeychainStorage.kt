package com.miguelapp.android.core.security

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

enum class KeychainKey {
    ACCESS_TOKEN,
    REFRESH_TOKEN,
    USER_ID
}

class KeychainStorage(context: Context) {
    
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()
    
    private val sharedPreferences: SharedPreferences = EncryptedSharedPreferences.create(
        context,
        "secure_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )
    
    fun save(key: KeychainKey, value: String) {
        sharedPreferences.edit().putString(key.name, value).apply()
    }
    
    fun get(key: KeychainKey): String? {
        return sharedPreferences.getString(key.name, null)
    }
    
    fun delete(key: KeychainKey) {
        sharedPreferences.edit().remove(key.name).apply()
    }
    
    fun clear() {
        sharedPreferences.edit().clear().apply()
    }
}
