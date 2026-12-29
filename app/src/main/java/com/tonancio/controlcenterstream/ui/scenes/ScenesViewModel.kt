package com.tonancio.controlcenterstream.ui.scenes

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
    private val _activeMic = MutableStateFlow(false)
    val activeSceneId: StateFlow<Int> = _activeSceneId.asStateFlow()
    val activeMic: StateFlow<Boolean> = _activeMic.asStateFlow()

    val sceneColor = Color(0xFF6EA7FD)
    val micColorOn = Color(0xFF37B975)
    val micColorOff = Color(0xFFC6202F)

    val scenes = listOf(
        DeckButtonConfig(1, "Comenzando", "/scene/start", sceneColor),
        DeckButtonConfig(2, "Juego", "/scene/game", sceneColor),
        DeckButtonConfig(3, "Ya vuelvo", "/scene/brb", sceneColor),
        DeckButtonConfig(4, "Cámara", "/scene/cam", sceneColor),
        DeckButtonConfig(5, "Finalizando", "/scene/end", sceneColor)
    )

    val controls = listOf(
        DeckButtonConfig(1, "Mute", "/pause", sceneColor),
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
}