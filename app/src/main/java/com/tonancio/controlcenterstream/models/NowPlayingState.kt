package com.tonancio.controlcenterstream.models

import android.health.connect.datatypes.units.Length

data class NowPlayingState(
    val title: String = "Sin reproduccion",
    val isPlaying: Boolean = false,
    val volume: Int = 50,
    val queueLength: Int = 0,
    val time: Int = 0,
    val length: Int = 0
)