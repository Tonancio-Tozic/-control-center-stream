package com.tonancio.controlcenterstream.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

@Composable
fun VerticalVolumePill(
    volume: Int, // 0..100
    onVolumeChanged: (Int) -> Unit,
    activeColor: Color,
    trackColor: Color = Color(0xFF282836),
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .width(44.dp)
            .fillMaxHeight()
            .clip(RoundedCornerShape(22.dp))
            .background(trackColor)
            .pointerInput(Unit) { // Unit evita reiniciar la detección durante el gesto
                detectTapGestures { offset ->
                    // Al tocar cualquier punto, la barra salta directo a la yema del dedo
                    val fraction = (1f - (offset.y / size.height.toFloat())).coerceIn(0f, 1f)
                    onVolumeChanged((fraction * 100f).toInt())
                }
            }
            .pointerInput(Unit) {
                detectVerticalDragGestures { change, _ ->
                    change.consume()
                    // Sigue la posición del dedo en tiempo real mientras deslizas
                    val fraction = (1f - (change.position.y / size.height.toFloat())).coerceIn(0f, 1f)
                    onVolumeChanged((fraction * 100f).toInt())
                }
            },
        contentAlignment = Alignment.BottomCenter
    ) {
        // Relleno activo de volumen que sigue la yema del dedo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(fraction = (volume.toFloat() / 100f).coerceIn(0f, 1f))
                .background(activeColor)
        )
    }
}