package com.miguelapp.android.data.network

import com.miguelapp.android.data.model.Appointment
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AppointmentApiService {
    @POST("/appointments")
    suspend fun createAppointment(@Body appointment: Appointment): Response<Unit>
    
    @GET("/appointments")
    suspend fun fetchAllAppointments(): Response<List<Appointment>>
}
