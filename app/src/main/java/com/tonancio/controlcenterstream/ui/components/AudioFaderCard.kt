package com.tonancio.controlcenterstream.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tonancio.controlcenterstream.models.AudioSourceState

@Composable
fun AudioFaderCard(
    source: AudioSourceState,
    onVolumeChanged: (Int) -> Unit,
    onMuteToggled: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(95.dp)
            .fillMaxHeight(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C24))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // 1. Nombre del canal y porcentaje
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = source.name,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "${source.volume}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (source.isMuted) Color(0xFFC6202F) else source.accentColor
                )
            }

            // En la sección 2 de AudioFaderCard:
            VerticalVolumePill(
                volume = source.volume,
                onVolumeChanged = onVolumeChanged,
                activeColor = if (source.isMuted) Color(0xFFC6202F) else source.accentColor,
                modifier = Modifier
                    .padding(vertical = 12.dp)
                    .weight(1f)
            )

            // 3. Botón de Mute directo abajo
            StreamDeckButton(
                text = if (source.isMuted) "Muted" else "Mute",
                backgroundColor = Color(0xFF0F0F14),
                accentColor = if (source.isMuted) Color(0xFFC6202F) else Color(0xFF37B975),
                icon = if (source.isMuted) Icons.Default.VolumeOff else Icons.Default.VolumeUp,
                onClick = onMuteToggled,
                aspectRatio = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
            )
        }
    }
}