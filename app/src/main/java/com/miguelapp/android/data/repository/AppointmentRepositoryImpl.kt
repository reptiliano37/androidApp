package com.miguelapp.android.data.repository

import com.miguelapp.android.data.model.Appointment
import com.miguelapp.android.data.network.AppointmentAPI

class AppointmentRepositoryImpl(
    private val appointmentAPI: AppointmentAPI
) : AppointmentRepository {
    
    override suspend fun createAppointment(appointment: Appointment): Result<Unit> {
        return appointmentAPI.create(appointment)
    }
    
    override suspend fun fetchAllAppointments(): Result<List<Appointment>> {
        return appointmentAPI.fetchAll()
    }
    
    override suspend fun deleteAppointment(id: String): Result<Unit> {
        // TODO: Implementar endpoint de eliminación en el backend
        return Result.success(Unit)
    }
}
