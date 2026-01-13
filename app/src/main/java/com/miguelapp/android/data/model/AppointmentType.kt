package com.miguelapp.android.data.model

enum class AppointmentType(val displayName: String, val iconName: String) {
    PRIMERA("Primera Sesión", "star_circle"),
    CONTROL("Sesión de control semanal", "calendar_circle"),
    ULTIMA("Última Sesión", "flag_circle");

    companion object {
        fun fromString(value: String): AppointmentType {
            return when (value.lowercase()) {
                "primera" -> PRIMERA
                "control" -> CONTROL
                "ultima" -> ULTIMA
                else -> PRIMERA
            }
        }
    }
}
