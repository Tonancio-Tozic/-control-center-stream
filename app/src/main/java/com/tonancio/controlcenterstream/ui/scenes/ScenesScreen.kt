package com.tonancio.controlcenterstream.ui.scenes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tonancio.controlcenterstream.ui.components.StreamDeckButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesomeMosaic
import androidx.compose.material.icons.filled.FiberManualRecord
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.VideocamOff


@Composable
fun ScenesScreen(
    modifier: Modifier = Modifier
) {
    val viewModel: ScenesViewModel = hiltViewModel()
    val scenes = viewModel.scenes
    val controls = viewModel.controls
    val activeSceneId by viewModel.activeSceneId.collectAsState()
    val activeMic by viewModel.activeMic.collectAsState()
    val activeCam by viewModel.activeCam.collectAsState()
    val activeRec by viewModel.activeRec.collectAsState()

    val micColorOn = Color(0xFF37B975)
    val micColorOff = Color(0xFFC6202F)


    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F14))
            .padding(16.dp)
    ) {
        // 1. SECCIÓN SUPERIOR: Ocupa todo el espacio disponible arriba
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Text(
                text = "Escenas",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp),
                color = Color(0xFF6EA7FD)
            )

            LazyHorizontalGrid(
                rows = GridCells.Fixed(1),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(scenes) { sceneConfig ->
                    val isSelected = (sceneConfig.id == activeSceneId)
                    StreamDeckButton(
                        text = sceneConfig.title,
                        backgroundColor = if (isSelected) sceneConfig.color else Color(0xFF1C1C24),
                        icon = sceneConfig.icon,
                        onClick = {
                            viewModel.onSceneSelected(sceneConfig)
                        },
                        aspectRatio = 1f
                    )
                }
            }
        }

        // 2. SECCIÓN INFERIOR: Fila Compacta de 56dp donde los 3 botones dividen el ancho 33% cada uno
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StreamDeckButton(
                text = if (activeMic) "Microfono Abierto" else "Microfono Muteado",
                backgroundColor = Color(0xFF1C1C24),
                accentColor = if (activeMic) micColorOn else micColorOff,
                icon = if (activeMic) Icons.Default.Mic else Icons.Default.MicOff,
                onClick = {
                    viewModel.toggleActiveMic()
                },
                aspectRatio = null,
                modifier = Modifier.weight(1f)

            )

            StreamDeckButton(
                text = if (activeCam) "Camara Encendida" else "Camara Apagada",
                backgroundColor = Color(0xFF1C1C24),
                accentColor = if (activeCam) micColorOn else micColorOff,
                icon = if (activeCam) Icons.Default.Videocam else Icons.Default.VideocamOff,
                onClick = {
                    viewModel.toggleActiveCam()
                },
                aspectRatio = null,
                modifier = Modifier.weight(1f)

            )


            StreamDeckButton(
                text = if (activeRec) "Grabando..." else "Grabar",
                backgroundColor = Color(0xFF1C1C24),
                accentColor = if (activeRec) micColorOn else micColorOff,
                icon = if (activeRec) Icons.Default.FiberManualRecord else Icons.Default.RadioButtonUnchecked,                onClick = {
                    viewModel.toggleActiveRec()
                },
                aspectRatio = null,
                modifier = Modifier.weight(1f)

            )
        }
    }
}