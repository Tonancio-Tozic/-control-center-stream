package com.tonancio.controlcenterstream.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tonancio.controlcenterstream.models.ButtonCategory
import com.tonancio.controlcenterstream.models.DeckButtonConfig
import com.tonancio.controlcenterstream.models.NowPlayingState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

import java.net.HttpURLConnection
import java.net.URL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.tonancio.controlcenterstream.data.preferences.UserPreferencesRepository

class StreamDeckViewModel(application: Application) : AndroidViewModel(application) {
    // Se crea una instancia del repositorio usando el contexto global de la app
    private val repository = UserPreferencesRepository(application.applicationContext)

    //Variables de estado para la IP
    private val _lastAction = MutableStateFlow("Esperando una orden")
    private val _serverIp = MutableStateFlow("192.168.1.10:5000")
    val serverIp : StateFlow<String> = _serverIp.asStateFlow()

    init {
        // Se carga automaticamente la IP guardada en el DataStore
        viewModelScope.launch {
            repository.serverIp.collect { ip ->
                _serverIp.value = ip
            }
        }
        startNowPlayingPolling()
    }

    // A editar la IP, se guarda en el DataStore de forma permanente
    fun onIpChanged(newIp:String) {
        _serverIp.value = newIp
        viewModelScope.launch {
            repository.saveServerIp(newIp)
        }
    }

    // Estado público inmutable (la UI solo puede LEERLO)
    val lastAction: StateFlow<String> = _lastAction.asStateFlow()
    val vlcColor = Color(0xFFFF8800)   // Naranja VLC

    val twitchColor = Color(0xFF9146FF) // Morado Twitch


    // Lista de botones
    val buttons = listOf(
        // Asigna a cada botón una ruta de endpoint real

        DeckButtonConfig(1, "⏯️ Play/Pause", "/pause", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(2, "⏭️ Next", "/next", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(3, "⏮️ Previous", "/previous", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(4, "Pinche boton pendiente", "", ButtonCategory.VLC_SR, twitchColor),
        DeckButtonConfig(5, "Pinche boton pendiente", "", ButtonCategory.VLC_SR, twitchColor),
        DeckButtonConfig(6, "📡 Ping PC", "/ping", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(7, "Pendiente", "/ping", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(8, "Pendiente", "/ping", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(9, "Pendiente", "/ping", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(10, "Pendiente", "/ping", ButtonCategory.VLC_SR, vlcColor),
    )

    // Función que la UI llamará al hacer click
    fun onButtonPressed(button: DeckButtonConfig) {
        viewModelScope.launch {
            _lastAction.value = "Enviando '${button.title}'..."
            val result =
                sendHttpRequest(button.actionText) // 👈 button.actionText es la ruta (/pause, /next, etc.)
            _lastAction.value = result
        }
    }

    private suspend fun sendHttpRequest(endpoint: String): String {
        return withContext(Dispatchers.IO) {
            try {
                val fullUrl = if (_serverIp.value.startsWith("http://")) _serverIp.value else "http://${_serverIp.value}"
                val url = URL("$fullUrl$endpoint") // 👈 Para que agregue 'http://' automáticamente si el usuario escribe solo '192.168.1.10:5000'
                val connection = url.openConnection() as HttpURLConnection
                connection.requestMethod = "GET"
                connection.connectTimeout = 3000
                connection.readTimeout = 3000

                val responseCode = connection.responseCode
                // Si es 200 leemos inputStream, de lo contrario errorStream (para errores 400, 500, 503)
                val inputStream = if (responseCode in 200..299) {
                    connection.inputStream
                } else {
                    connection.errorStream
                }

                val responseText = inputStream.bufferedReader().use { it.readText() }

                // Convertimos la respuesta en JSON y extraemos 'message'
                val json = JSONObject(responseText)
                val message = json.optString("message", "Respuesta recibida")

                message
            } catch (e: Exception) {
                "Error: ${e.localizedMessage ?: "No se pudo conectar a la PC"}"
            }
        }
    }

    // 1. Estado para NowPlaying
    private val _nowPlaying = MutableStateFlow(NowPlayingState())
    val nowPlaying: StateFlow<NowPlayingState> = _nowPlaying.asStateFlow()

    // 2. El init se ejecuta cuando se crea el ViewModel
    init {
        startNowPlayingPolling()
    }

    // 3. Corrutina infinita de Polling cada 2 segundos
    private fun startNowPlayingPolling() {
        viewModelScope.launch {
            while (true) {
                fetchPlayerState()
                delay(2000) // Consulta cada 2 segundos
            }
        }
    }

    // 4. Función de red que consulta /player
    private suspend fun fetchPlayerState() {
        withContext(Dispatchers.IO) {
            try {
                val fullUrl = if (_serverIp.value.startsWith("http://")) _serverIp.value else "http://${_serverIp.value}"
                val url = URL("$fullUrl/player")
                val connection = url.openConnection() as HttpURLConnection
                connection.requestMethod = "GET"
                connection.connectTimeout = 2000
                connection.readTimeout = 2000

                if (connection.responseCode == 200) {
                    val responseText = connection.inputStream.bufferedReader().use { it.readText() }
                    val json = JSONObject(responseText)

                    val title = json.optString("title", "Sin reproducción")
                    val state = json.optString("state", "stopped")
                    val volume = json.optInt("volume", 50)
                    val queueLength = json.optInt("queue_length", 0)

                    _nowPlaying.value = NowPlayingState(
                        title = if (title.isBlank()) "Sin reproducción" else title,
                        isPlaying = (state == "playing"),
                        volume = volume,
                        queueLength = queueLength
                    )
                }
            } catch (e: Exception) {
                // Si no conecta o VLC está cerrado
                _nowPlaying.value = NowPlayingState(title = "VLC no conectado")
            }
        }
    }

    fun onVolumeChanged(newVolume:Int) {
        // 1. Actualización visual inmediata en la UI usando .copy()
        _nowPlaying.value = _nowPlaying.value.copy(volume = newVolume)
        // 2. Enviamos la orden HTTP a la PC (/volume?level=X)
        viewModelScope.launch {
            sendHttpRequest("/volume?level=$newVolume")
        }

    }

}