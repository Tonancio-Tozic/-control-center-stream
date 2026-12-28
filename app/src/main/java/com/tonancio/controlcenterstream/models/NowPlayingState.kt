package com.tonancio.controlcenterstream.models

data class NowPlayingState(
    val title: String = "Sin reproduccion",
    val isPlaying: Boolean = false,
    val volume: Int = 50,
    val queueLength: Int = 0
)