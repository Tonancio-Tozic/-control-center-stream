package com.tonancio.controlcenterstream.models
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class AudioSourceState (
    val id: String,
    val name: String,
    val volume: Int = 100,
    val isMuted: Boolean = false,
    val accentColor: Color = Color(0xFFFDA13A),
    val icon: ImageVector? = null
)