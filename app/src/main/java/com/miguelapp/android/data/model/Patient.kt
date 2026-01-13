package com.miguelapp.android.data.model

import java.util.UUID

data class Patient(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val age: Int,
    val dni: String,
    val address: String
) {
    companion object {
        val example = Patient(
            id = UUID.randomUUID().toString(),
            name = "Ejemplo",
            age = 30,
            dni = "12345678A",
            address = "Calle Falsa 123"
        )
    }
}
