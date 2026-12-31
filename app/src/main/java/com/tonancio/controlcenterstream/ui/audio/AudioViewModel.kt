package com.tonancio.controlcenterstream.ui.audio

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Headset
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Speaker
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tonancio.controlcenterstream.data.network.StreamDeckNetworkClient
import com.tonancio.controlcenterstream.data.preferences.UserPreferencesRepository
import com.tonancio.controlcenterstream.models.AudioSourceState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AudioViewModel @Inject constructor(
    private val repository: UserPreferencesRepository,
    private val networkClient: StreamDeckNetworkClient
) : ViewModel() {

    private val _serverIp = MutableStateFlow("192.168.1.10:5000")

    // 1. Lista reactiva de Canales de Audio independientes
    private val _audioSources = MutableStateFlow(
        listOf(
            AudioSourceState("mic", "Micrófono", 100, false, Color(0xFF37B975), icon = Icons.Default.Mic),
            AudioSourceState("desktop", "Audio PC", 80, false, Color(0xFF6EA7FD), icon = Icons.Default.Speaker),
            AudioSourceState("discord", "Discord", 70, false, Color(0xFFC19AFC), icon = Icons.Default.Headset),
            AudioSourceState("music", "Música SR", 50, false, Color(0xFF2DD279), icon = Icons.Default.MusicNote)
        )
    )
    val audioSources: StateFlow<List<AudioSourceState>> = _audioSources.asStateFlow()

    init {
        viewModelScope.launch {
            repository.serverIp.collect { ip -> _serverIp.value = ip }
        }
    }

    // 2. Cambia el volumen ÚNICAMENTE del canal seleccionado por su índice
    fun onVolumeChanged(index: Int, newVolume: Int) {
        _audioSources.value = _audioSources.value.mapIndexed { i, source ->
            if (i == index) source.copy(volume = newVolume) else source
        }

        val updatedSource = _audioSources.value[index]
        viewModelScope.launch {
            networkClient.getRequest(_serverIp.value, "/audio/${updatedSource.id}/volume?level=$newVolume")
        }
    }

    // 3. Alterna el Mute ÚNICAMENTE del canal seleccionado
    fun onMuteToggled(index: Int) {
        _audioSources.value = _audioSources.value.mapIndexed { i, source ->
            if (i == index) source.copy(isMuted = !source.isMuted) else source
        }

        val updatedSource = _audioSources.value[index]
        viewModelScope.launch {
            networkClient.getRequest(_serverIp.value, "/audio/${updatedSource.id}/mute")
        }
    }
}