package com.tonancio.controlcenterstream.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tonancio.controlcenterstream.data.network.StreamDeckNetworkClient
import com.tonancio.controlcenterstream.data.preferences.UserPreferencesRepository
import com.tonancio.controlcenterstream.models.ButtonCategory
import com.tonancio.controlcenterstream.models.DeckButtonConfig
import com.tonancio.controlcenterstream.models.NowPlayingState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StreamDeckViewModel @Inject constructor(
    private val repository: UserPreferencesRepository,
    private val networkClient: StreamDeckNetworkClient
) : ViewModel() {

    private val _serverIp = MutableStateFlow("192.168.1.10:5000")
    val serverIp: StateFlow<String> = _serverIp.asStateFlow()

    private val _lastAction = MutableStateFlow("Esperando una orden")
    val lastAction: StateFlow<String> = _lastAction.asStateFlow()

    private val _nowPlaying = MutableStateFlow(NowPlayingState())
    val nowPlaying: StateFlow<NowPlayingState> = _nowPlaying.asStateFlow()

    private var pollingJob: Job? = null

    val vlcColor = Color(0xFFFF8800)   // Naranja VLC
    val twitchColor = Color(0xFF9146FF) // Morado Twitch

    val buttons = listOf(
        DeckButtonConfig(1, "⏯️ Play/Pause", "/pause", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(2, "⏭️ Next", "/next", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(3, "⏮️ Previous", "/previous", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(4, "Boton Pendiente", "", ButtonCategory.VLC_SR, twitchColor),
        DeckButtonConfig(5, "Boton Pendiente", "", ButtonCategory.VLC_SR, twitchColor),
        DeckButtonConfig(6, "📡 Ping PC", "/ping", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(7, "Pendiente", "/ping", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(8, "Pendiente", "/ping", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(9, "Pendiente", "/ping", ButtonCategory.VLC_SR, vlcColor),
        DeckButtonConfig(10, "Pendiente", "/ping", ButtonCategory.VLC_SR, vlcColor),
    )

    init {
        viewModelScope.launch {
            repository.serverIp.collect { ip ->
                _serverIp.value = ip
            }
        }
        startNowPlayingPolling()
    }

    fun onIpChanged(newIp: String) {
        _serverIp.value = newIp
        viewModelScope.launch {
            repository.saveServerIp(newIp)
        }
    }

    fun onButtonPressed(button: DeckButtonConfig) {
        viewModelScope.launch {
            _lastAction.value = "Enviando '${button.title}'..."
            val response = networkClient.getRequest(_serverIp.value, button.actionText)
            _lastAction.value = response.message
        }
    }

    fun startNowPlayingPolling() {
        pollingJob?.cancel()
        pollingJob = viewModelScope.launch {
            while (isActive) {
                fetchPlayerState()
                delay(2000)
            }
        }
    }

    fun stopNowPlayingPolling() {
        pollingJob?.cancel()
    }

    suspend fun fetchPlayerState() {
        val response = networkClient.getRequest(_serverIp.value, "/player")
        _nowPlaying.value = NowPlayingState(
            title = if (response.title.isBlank()) "Sin reproducción" else response.title,
            isPlaying = (response.state == "playing"),
            volume = response.volume,
            queueLength = response.queueLength
        )
    }

    fun onVolumeChanged(newVolume: Int) {
        _nowPlaying.value = _nowPlaying.value.copy(volume = newVolume)
        viewModelScope.launch {
            networkClient.getRequest(_serverIp.value, "/volume?level=$newVolume")
        }
    }
}