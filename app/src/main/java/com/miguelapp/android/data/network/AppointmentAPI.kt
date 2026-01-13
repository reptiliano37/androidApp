package com.miguelapp.android.data.network

import com.miguelapp.android.data.model.Appointment

class AppointmentAPI(private val apiService: AppointmentApiService) {
    
    suspend fun create(appointment: Appointment): Result<Unit> {
        return try {
            val response = apiService.createAppointment(appointment)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error al crear la cita: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun fetchAll(): Result<List<Appointment>> {
        return try {
            val response = apiService.fetchAllAppointments()
            if (response.isSuccessful) {
                response.body()?.let { appointments ->
                    Result.success(appointments)
                } ?: Result.failure(Exception("Respuesta vacía"))
            } else {
                Result.failure(Exception("Error al obtener citas: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
