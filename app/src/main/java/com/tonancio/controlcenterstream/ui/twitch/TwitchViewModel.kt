package com.tonancio.controlcenterstream.ui.twitch

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.tonancio.controlcenterstream.data.network.StreamDeckNetworkClient
import com.tonancio.controlcenterstream.data.preferences.UserPreferencesRepository
import com.tonancio.controlcenterstream.models.DeckButtonConfig
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject


@HiltViewModel
class TwitchViewModel @Inject constructor(
    private val repository: UserPreferencesRepository,
    private val networkClient: StreamDeckNetworkClient
): ViewModel() {
    private val _streamTitle = MutableStateFlow("titulo genérico de stream")
    val streamtitle: StateFlow<String> = _streamTitle.asStateFlow()
    private val _activeButtonCategoryId = MutableStateFlow(1)
    val activeButtonCategoryId: StateFlow<Int> = _activeButtonCategoryId.asStateFlow()

    val buttonCategoryColor = Color(0xFFC19AFC)

    val buttonsCategory = listOf(
        DeckButtonConfig(1, "Valorant", "/next", buttonCategoryColor),
        DeckButtonConfig(2, "League of Legends", "/next", buttonCategoryColor),
        DeckButtonConfig(3, "Deadlock", "/next", buttonCategoryColor),
        DeckButtonConfig(4, "Buscar más", "/next", buttonCategoryColor),
    )

    val controls = listOf(
        DeckButtonConfig(1, "Botón pendiente", "/next", Color(0xFF1C1E2A)),
        DeckButtonConfig(2, "Botón pendiente", "/next", Color(0xFF1C1E2A)),
        DeckButtonConfig(3, "Botón pendiente", "/next", Color(0xFF1C1E2A)),
        DeckButtonConfig(4, "Botón pendiente", "/next", Color(0xFF1C1E2A)),
        DeckButtonConfig(5, "Botón pendiente", "/next", Color(0xFF1C1E2A)),
        DeckButtonConfig(6, "Botón pendiente", "/next", Color(0xFF1C1E2A)),
        DeckButtonConfig(7, "Botón pendiente", "/next", Color(0xFF1C1E2A)),
        DeckButtonConfig(8, "Botón pendiente", "/next", Color(0xFF1C1E2A)),
    )


    fun onButtonCategorySelected(button: DeckButtonConfig) {
        _activeButtonCategoryId.value = button.id
        viewModelScope.launch {
            // Se enviará la petición HTTP a la PC
        }
    }

    fun onButtonPressed(button: DeckButtonConfig) {
        viewModelScope.launch {
//            _title.value = "Enviando '${button.title}'..."
//            val response = networkClient.getRequest(:_title.value, button.actionText)
//            _title.value = response.message
        }
    }

    fun onStreamTitleChanged(newTitle: String) {
        _streamTitle.value = newTitle
    }

}