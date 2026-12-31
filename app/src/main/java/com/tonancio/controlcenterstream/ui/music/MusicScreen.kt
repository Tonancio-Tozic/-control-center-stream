package com.tonancio.controlcenterstream.ui.music

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tonancio.controlcenterstream.ui.components.SongCard
import com.tonancio.controlcenterstream.ui.components.StreamDeckButton

fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return String.format("%d:%02d", mins, secs)
}

@Composable
fun MusicScreen(
    modifier: Modifier = Modifier
) {
    val viewModel: MusicViewModel = hiltViewModel()
    val nowPlaying by viewModel.nowPlaying.collectAsState()
    val controles = viewModel.controlsPlayer

    val timeStr = formatTime(nowPlaying.time)
    val lengthStr = formatTime(nowPlaying.length)
    val progressFraction = if (nowPlaying.length > 0) nowPlaying.time.toFloat() / nowPlaying.length.toFloat() else 0f

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Reproductor de Música",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp),
            color = Color(0xFF2DD279)
        )

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // PANEL IZQUIERDO: Carátula del Álbum
            Card(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF153A29))
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Album,
                        contentDescription = "Carátula",
                        modifier = Modifier.size(130.dp),
                        tint = Color(0xFF2DD279)
                    )
                }
            }

            // PANEL CENTRAL: Reproductor (Info + Progreso + 3 Botones Altos + Slider)
            Column(
                modifier = Modifier
                    .weight(1.5f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Título y Tiempos
                Column {
                    Text(
                        text = nowPlaying.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color.White
                    )
                    Text(
                        text = "$timeStr / $lengthStr",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = Color(0xFF2DD279),
                        trackColor = Color(0xFF1C1C24)
                    )
                }

                // 3 Botones Altos de Control (Anterior, Play/Pausa, Siguiente)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    controles.forEach { control ->
                        StreamDeckButton(
                            text = control.title,
                            backgroundColor = control.color,
                            icon = control.icon,
                            onClick = {
                                viewModel.onButtonPressed(control)
                            },
                            aspectRatio = null,
                            modifier = Modifier
                                .fillMaxHeight() //
                                .weight(1f)
                        )
                    }
                }

                // Slider de Volumen abajo
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.VolumeUp,
                        contentDescription = "Icono Volumen",
                        tint = Color.White,
                    )

                    Text(
                        text = "${nowPlaying.volume}%",
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Slider(
                        value = nowPlaying.volume.toFloat(),
                        onValueChange = { newValue ->
                            viewModel.onVolumeChanged(newValue.toInt())
                        },
                        valueRange = 0f..100f,
                        modifier = Modifier.weight(1f),
                        colors = SliderDefaults.colors(
                            thumbColor = Color(0xFF2DD279),
                            activeTrackColor = Color(0xFF2DD279),
                            inactiveTrackColor = Color(0xFF1C1C24)
                        )
                    )
                }
            }

            // 👈 3. PANEL DERECHO: Cola de Reproducción SR (weight 1f)
            Column(
                modifier = Modifier
                    .weight(1.3f)
                    .fillMaxHeight()
            ) {
                Text(
                    text = "Cola SR (${nowPlaying.queueLength})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(nowPlaying.queueLength) { index ->
                        SongCard(
                            title = "Pedido #${index + 1}",
                            artist = "Twitch User",
                            duration = "3:30"
                        )
                    }
                }
            }
        }
    }
}