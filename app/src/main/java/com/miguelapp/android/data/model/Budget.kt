package com.miguelapp.android.data.model

import java.util.Date
import java.util.UUID

data class Budget(
    val id: String = UUID.randomUUID().toString(),
    val clientName: String,
    val service: String,
    val amount: Double,
    val date: Date,
    val notes: String? = null
)
