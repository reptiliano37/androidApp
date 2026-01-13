package com.miguelapp.android.presentation.appointment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.miguelapp.android.data.model.Appointment
import com.miguelapp.android.data.repository.AppointmentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AppointmentListUiState(
    val appointments: List<Appointment> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class AppointmentListViewModel(
    private val repository: AppointmentRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(AppointmentListUiState())
    val uiState: StateFlow<AppointmentListUiState> = _uiState.asStateFlow()
    
    init {
        loadAppointments()
    }
    
    fun loadAppointments() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            
            val result = repository.fetchAllAppointments()
            
            result.fold(
                onSuccess = { appointments ->
                    _uiState.value = _uiState.value.copy(
                        appointments = appointments,
                        isLoading = false
                    )
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        errorMessage = error.message ?: "Error al cargar las citas",
                        isLoading = false
                    )
                }
            )
        }
    }
    
    fun deleteAppointment(id: String) {
        viewModelScope.launch {
            val result = repository.deleteAppointment(id)
            
            result.fold(
                onSuccess = {
                    loadAppointments()
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        errorMessage = error.message ?: "Error al eliminar la cita"
                    )
                }
            )
        }
    }
}
