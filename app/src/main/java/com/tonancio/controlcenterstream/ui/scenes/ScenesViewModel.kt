package com.tonancio.controlcenterstream.ui.scenes

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PauseCircle
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.StopCircle
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tonancio.controlcenterstream.data.network.StreamDeckNetworkClient
import com.tonancio.controlcenterstream.models.DeckButtonConfig
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ScenesViewModel @Inject constructor(
    private val networkClient: StreamDeckNetworkClient
) : ViewModel() {
    private val _activeSceneId = MutableStateFlow(1)
    val activeSceneId: StateFlow<Int> = _activeSceneId.asStateFlow()
    private val _activeMic = MutableStateFlow(false)
    val activeMic: StateFlow<Boolean> = _activeMic.asStateFlow()

    private val _activeCam = MutableStateFlow(false)
    val activeCam: StateFlow<Boolean> = _activeCam.asStateFlow()

    private val _activeRec = MutableStateFlow(false)
    val activeRec: StateFlow<Boolean> = _activeRec.asStateFlow()


    val sceneColor = Color(0xFF6EA7FD)


    val scenes = listOf(
        DeckButtonConfig(1, "Comenzando", "/scene/start", sceneColor, icon = Icons.Default.PlayCircle),
        DeckButtonConfig(2, "Juego", "/scene/game", sceneColor, icon = Icons.Default.SportsEsports),
        DeckButtonConfig(3, "Ya vuelvo", "/scene/brb", sceneColor, icon = Icons.Default.PauseCircle),
        DeckButtonConfig(4, "Cámara", "/scene/cam", sceneColor, icon = Icons.Default.Videocam),
        DeckButtonConfig(5, "Finalizando", "/scene/end", sceneColor, icon = Icons.Default.StopCircle)
    )

    val controls = listOf(
        DeckButtonConfig(1, "Mute", "/pause", sceneColor, icon =Icons.Default.Mic),
        DeckButtonConfig(2, "Cam", "/next", sceneColor),
        DeckButtonConfig(3, "Grabar", "/previous", sceneColor),
    )

    fun onSceneSelected(button: DeckButtonConfig) {
        _activeSceneId.value = button.id
        viewModelScope.launch {
            // Se enviará la petición HTTP a la PC
        }
    }

    fun onControlPressed(button: DeckButtonConfig){
        viewModelScope.launch {

        }
    }

    fun toggleActiveRec(){
        _activeRec.value = !_activeRec.value
    }

    fun toggleActiveMic(){
        _activeMic.value = !_activeMic.value
        viewModelScope.launch{

        }
    }

    fun toggleActiveCam(){
        _activeCam.value = !_activeCam.value
        viewModelScope.launch{

        }
    }
}