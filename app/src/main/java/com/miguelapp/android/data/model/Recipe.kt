package com.miguelapp.android.data.model

import java.util.Date
import java.util.UUID

data class Recipe(
    val id: String = UUID.randomUUID().toString(),
    val patientId: String,
    val patientName: String,
    val date: Date,
    val content: String,
    val notes: String? = null
)
