package com.miguelapp.android.data.model

import java.util.Date

data class Invoice(
    val id: String,
    val clientName: String,
    val amount: Double,
    val date: Date,
    val status: InvoiceStatus,
    val pdfURL: String?
)

enum class InvoiceStatus(val displayName: String) {
    PENDIENTE("Pendiente"),
    PAGADA("Pagada"),
    VENCIDA("Vencida");

    companion object {
        fun fromString(value: String): InvoiceStatus {
            return when (value.lowercase()) {
                "pendiente" -> PENDIENTE
                "pagada" -> PAGADA
                "vencida" -> VENCIDA
                else -> PENDIENTE
            }
        }
    }
}
