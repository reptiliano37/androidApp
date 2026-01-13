package com.miguelapp.android.data.model

import com.google.gson.annotations.SerializedName
import java.util.Date

data class Appointment(
    val id: String,
    val date: Date,
    @SerializedName("durationMinutes")
    val durationMinutes: Int,
    @SerializedName("appointmentType")
    val appointmentType: AppointmentType,
    val patients: List<Patient> = emptyList()
)
