package com.tonancio.controlcenterstream.ui.music

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tonancio.controlcenterstream.data.network.StreamDeckNetworkClient
import com.tonancio.controlcenterstream.data.preferences.UserPreferencesRepository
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
class MusicViewModel @Inject constructor(
    private val repository: UserPreferencesRepository,
    private val networkClient: StreamDeckNetworkClient
): ViewModel() {

    private val _serverIp = MutableStateFlow("192.168.1.10:5000")
    val serverIp: StateFlow<String> = _serverIp.asStateFlow()

    private val _nowPlaying = MutableStateFlow(NowPlayingState())
    val nowPlaying: StateFlow<NowPlayingState> = _nowPlaying.asStateFlow()

    private var pollingJob: Job? = null

    val controlsPlayer = listOf(
        DeckButtonConfig(1,"Siguiente", "/next", Color(0xFF1C1E2A) ),
        DeckButtonConfig(2, "Play/Pause", "/pause", Color(0xFF2DD279), icon = Icons.Default.PlayArrow),
        DeckButtonConfig(3, "Previous", "/previous", Color(0xFF1C1E2A)),

    )


    init {
        viewModelScope.launch {
            repository.serverIp.collect { ip ->
                _serverIp.value = ip
            }
        }
        startNowPlayingPolling()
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
            queueLength = response.queueLength,
            time = response.time,
            length = response.length
        )
    }

    fun onVolumeChanged(newVolume: Int) {
        _nowPlaying.value = _nowPlaying.value.copy(volume = newVolume)
        viewModelScope.launch {
            networkClient.getRequest(_serverIp.value, "/volume?level=$newVolume")
        }
    }

    fun onButtonPressed(button: DeckButtonConfig) {
        viewModelScope.launch {
            val response = networkClient.getRequest(_serverIp.value, button.actionText)
        }
    }

}