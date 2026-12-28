package com.tonancio.controlcenterstream.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tonancio.controlcenterstream.ui.theme.components.StreamDeckButton
import androidx.compose.material3.Slider
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun StreamDeckScreen(
    onSettingsClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {

    val viewModel: StreamDeckViewModel = hiltViewModel()
    val lastAction by viewModel.lastAction.collectAsState()
    val buttons = viewModel.buttons
    val nowPlaying by viewModel.nowPlaying.collectAsState()
    val serverIp by viewModel.serverIp.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Control Center Stream") },
                actions = {
                    IconButton(onClick = onSettingsClick) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Ajustes"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
                item(span = { GridItemSpan(2) }) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = if (nowPlaying.isPlaying) "▶️ Sonando ahora:" else "⏸️ En pausa:",
                                style = MaterialTheme.typography.labelMedium
                            )
                            Text(
                                text = nowPlaying.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Cola SR: ${nowPlaying.queueLength} canciones | Vol: ${nowPlaying.volume}%",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }

                item(span = { GridItemSpan(2) }) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Vol: ${nowPlaying.volume}%",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        Slider(
                            value = nowPlaying.volume.toFloat(),
                            onValueChange = { newValue ->
                                viewModel.onVolumeChanged(newValue.toInt())
                            },
                            valueRange = 0f..100f,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                item(span = { GridItemSpan(2) }) { Text(text = "Last Action: $lastAction") }

                items(buttons) { buttonConfig ->
                    StreamDeckButton(
                        text = buttonConfig.title,
                        backgroundColor = buttonConfig.color,
                        onClick = {
                            viewModel.onButtonPressed(buttonConfig)
                        }
                    )
                }
            }
        }

    }


