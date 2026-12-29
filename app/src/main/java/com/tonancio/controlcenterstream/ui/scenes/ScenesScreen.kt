package com.tonancio.controlcenterstream.ui.scenes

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


@Composable
fun ScenesScreen(
    modifier: Modifier = Modifier
) {
    val viewModel: ScenesViewModel = hiltViewModel()
    val scenes = viewModel.scenes
    val controls = viewModel.controls
    val activeSceneId by viewModel.activeSceneId.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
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
                modifier = Modifier.padding(bottom = 8.dp)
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
            controls.forEach { control ->
                StreamDeckButton(
                    text = control.title,
                    backgroundColor = control.color,
                    onClick = {
                        viewModel.onControlPressed(control)
                    },
                    aspectRatio = null,
                    modifier = Modifier.border(width = 1.dp, color = Color.Black).weight(1f),
                    icon = Icons.Default.AutoAwesomeMosaic
                )
            }
        }
    }
}