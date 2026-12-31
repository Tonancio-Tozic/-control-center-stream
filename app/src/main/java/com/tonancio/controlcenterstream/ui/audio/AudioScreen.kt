package com.tonancio.controlcenterstream.ui.audio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tonancio.controlcenterstream.ui.components.AudioFaderCard

@Composable
fun AudioScreen(
    modifier: Modifier = Modifier
) {
    val viewModel: AudioViewModel = hiltViewModel()
    val audioSources by viewModel.audioSources.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Mezclador de Audio",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFDA13A),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Consola de Deslizadores Verticals Deslizables en Horizontal
        LazyRow(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(audioSources) { index, source ->
                AudioFaderCard(
                    source = source,
                    onVolumeChanged = { newVol -> viewModel.onVolumeChanged(index, newVol) },
                    onMuteToggled = { viewModel.onMuteToggled(index) }
                )
            }
        }
    }
}