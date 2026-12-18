package com.tonancio.controlcenterstream.models

import androidx.compose.ui.graphics.Color

enum class ButtonCategory {
    VLC_SR,
    TWITCH
}

data class DeckButtonConfig(
    val id: Int,
    val title: String,
    val actionText: String,
    val category: ButtonCategory,
    val color: Color
)

data class NowPlayingState(
    val title: String = "Sin reproduccion",
    val isPlaying: Boolean = false,
    val volume: Int = 50,
    val queueLength: Int = 0
)