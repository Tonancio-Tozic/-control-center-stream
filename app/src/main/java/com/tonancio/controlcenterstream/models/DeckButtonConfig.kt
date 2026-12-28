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

