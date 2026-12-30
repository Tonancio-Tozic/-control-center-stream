package com.tonancio.controlcenterstream.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse(
    val ok: Boolean = false,
    val message: String = "Respuesta vacía",
    val state: String = "stopped",
    val volume: Int = 50,
    val title: String = "Sin reproducción",
    val time: Int = 0,
    val length: Int = 0,
    @SerialName("queue_length") val queueLength: Int = 0 // 👈 Mapea 'queue_length' de JSON a 'queueLength' de Kotlin
)