package com.miguelapp.android.presentation.appointment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.miguelapp.android.data.model.Appointment
import com.miguelapp.android.data.model.AppointmentType
import com.miguelapp.android.data.model.Patient
import com.miguelapp.android.data.repository.AppointmentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Date
import java.util.UUID

data class AddAppointmentUiState(
    val date: Date = Date(),
    val durationMinutes: Int = 60,
    val appointmentType: AppointmentType = AppointmentType.PRIMERA,
    val patients: List<Patient> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSaved: Boolean = false
)

class AddAppointmentViewModel(
    private val repository: AppointmentRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(AddAppointmentUiState())
    val uiState: StateFlow<AddAppointmentUiState> = _uiState.asStateFlow()
    
    fun updateDate(date: Date) {
        _uiState.value = _uiState.value.copy(date = date)
    }
    
    fun updateDuration(minutes: Int) {
        _uiState.value = _uiState.value.copy(durationMinutes = minutes)
    }
    
    fun updateAppointmentType(type: AppointmentType) {
        _uiState.value = _uiState.value.copy(appointmentType = type)
    }
    
    fun addPatient(patient: Patient) {
        val updatedPatients = _uiState.value.patients + patient
        _uiState.value = _uiState.value.copy(patients = updatedPatients)
    }
    
    fun removePatient(patient: Patient) {
        val updatedPatients = _uiState.value.patients - patient
        _uiState.value = _uiState.value.copy(patients = updatedPatients)
    }
    
    fun saveAppointment() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            
            val appointment = Appointment(
                id = UUID.randomUUID().toString(),
                date = _uiState.value.date,
                durationMinutes = _uiState.value.durationMinutes,
                appointmentType = _uiState.value.appointmentType,
                patients = _uiState.value.patients
            )
            
            val result = repository.createAppointment(appointment)
            
            result.fold(
                onSuccess = {
                    _uiState.value = _uiState.value.copy(
                        isSaved = true,
                        isLoading = false
                    )
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        errorMessage = error.message ?: "Error al guardar la cita",
                        isLoading = false
                    )
                }
            )
        }
    }
}
