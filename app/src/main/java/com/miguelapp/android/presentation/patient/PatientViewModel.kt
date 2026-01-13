package com.miguelapp.android.presentation.patient

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.miguelapp.android.data.model.Patient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

data class PatientUiState(
    val patients: List<Patient> = emptyList(),
    val selectedPatient: Patient? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class PatientViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow(PatientUiState())
    val uiState: StateFlow<PatientUiState> = _uiState.asStateFlow()
    
    init {
        loadPatients()
    }
    
    fun loadPatients() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            // TODO: Implementar carga desde API o base de datos local
            // Por ahora, usamos datos de ejemplo
            val examplePatients = listOf(
                Patient.example,
                Patient(
                    id = UUID.randomUUID().toString(),
                    name = "María García",
                    age = 25,
                    dni = "87654321B",
                    address = "Avenida Principal 456"
                )
            )
            _uiState.value = _uiState.value.copy(
                patients = examplePatients,
                isLoading = false
            )
        }
    }
    
    fun selectPatient(patient: Patient) {
        _uiState.value = _uiState.value.copy(selectedPatient = patient)
    }
    
    fun addPatient(patient: Patient) {
        viewModelScope.launch {
            val updatedPatients = _uiState.value.patients + patient
            _uiState.value = _uiState.value.copy(patients = updatedPatients)
        }
    }
}
