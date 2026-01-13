package com.miguelapp.android.data.repository

import com.miguelapp.android.data.model.Appointment

interface AppointmentRepository {
    suspend fun createAppointment(appointment: Appointment): Result<Unit>
    suspend fun fetchAllAppointments(): Result<List<Appointment>>
    suspend fun deleteAppointment(id: String): Result<Unit>
}
