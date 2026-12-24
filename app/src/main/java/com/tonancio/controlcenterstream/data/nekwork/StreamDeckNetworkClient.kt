package com.tonancio.controlcenterstream.data.network

import com.tonancio.controlcenterstream.models.ApiResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Inject

class StreamDeckNetworkClient @Inject constructor(
    private val client: HttpClient
) {
    suspend fun getRequest(baseUrl: String, endpoint: String): ApiResponse {
        val fullUrl = if (baseUrl.startsWith("http://") || baseUrl.startsWith("https://")) baseUrl else "http://$baseUrl"
        return try {
            client.get("$fullUrl$endpoint").body() // 👈 Ktor convierte el JSON automáticamente a ApiResponse
        } catch (e: Exception) {
            ApiResponse(
                ok = false,
                message = "Error de conexión: ${e.localizedMessage ?: "No se pudo conectar a la PC"}"
            )
        }
    }
}