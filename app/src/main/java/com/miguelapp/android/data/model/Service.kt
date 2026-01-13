package com.miguelapp.android.data.model

import java.util.UUID

data class Service(
    val id: String = UUID.randomUUID().toString(),
    val type: String,
    val price: Double,
    val coupleDiscount: Double? = null
) {
    companion object {
        val example = Service(
            id = UUID.randomUUID().toString(),
            type = "Consulta",
            price = 50.0,
            coupleDiscount = 10.0
        )
    }
}
