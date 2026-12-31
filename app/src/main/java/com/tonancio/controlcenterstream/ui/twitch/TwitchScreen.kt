package com.tonancio.controlcenterstream.ui.twitch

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tonancio.controlcenterstream.ui.components.StreamDeckButton

@Composable
fun TwitchScreen(
    modifier: Modifier = Modifier
) {
    val viewModel: TwitchViewModel = hiltViewModel()
    val controls = viewModel.controls
    val buttonsCategory = viewModel.buttonsCategory
    val activeCategoryId by viewModel.activeButtonCategoryId.collectAsState()
    val streamTitle by viewModel.streamtitle.collectAsState()

    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 👈 PANEL IZQUIERDO: Configuración de Stream
        Column(
            modifier = Modifier
                .weight(1.5f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Encabezado
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Twitch",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFC19AFC)
                )

                // Badge de "EN VIVO"
                Box(
                    modifier = Modifier
                        .background(Color(0xFFE53935), RoundedCornerShape(12.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "● EN VIVO",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Input de Título del Stream
            Column {
                Text(
                    text = "Título del stream",
                    color = Color(0xFFA3A6AF),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                OutlinedTextField(
                    value = streamTitle,
                    onValueChange = { newTitle -> viewModel.onStreamTitleChanged(newTitle) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }

// Grilla de Categorías Simétrica (4 botones repartidos al 25%)
            Column {
                Text(
                    text = "Categoría",
                    color = Color(0xFFA3A6AF),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp), // 👈 Altura elegante para las 4 tarjetas
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    buttonsCategory.forEach { buttonConfig ->
                        val isSelected = (buttonConfig.id == activeCategoryId)
                        StreamDeckButton(
                            text = buttonConfig.title,
                            backgroundColor = if (isSelected) buttonConfig.color else Color(0xFF1C1C24),
                            icon = buttonConfig.icon,
                            onClick = {
                                viewModel.onButtonCategorySelected(buttonConfig)
                            },
                            aspectRatio = null,
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(1f) // 👈 Le otorga el 25% de ancho exacto a cada uno
                        )
                    }
                }
            }

            // Botón Morado de "Actualizar en Twitch"
            Button(
                onClick = { /* TODO */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF9046FD),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Actualizar en Twitch",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }

        // PANEL DERECHO: Controles directos de Twitch
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(controls) { buttonConfig ->
                    StreamDeckButton(
                        text = buttonConfig.title,
                        backgroundColor = Color(0xFF1C1C24),
                        accentColor = buttonConfig.color,
                        icon = buttonConfig.icon,
                        onClick = {
                            viewModel.onButtonPressed(buttonConfig)
                        }
                    )
                }
            }
        }
    }
}