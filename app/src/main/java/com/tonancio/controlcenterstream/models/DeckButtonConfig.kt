package com.tonancio.controlcenterstream.models

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class ButtonCategory {
    VLC_SR,
    TWITCH
}

data class DeckButtonConfig(
    val id: Int,
    val title: String,
    val actionText: String,
    val color: Color,
    val icon: ImageVector? = null
)

