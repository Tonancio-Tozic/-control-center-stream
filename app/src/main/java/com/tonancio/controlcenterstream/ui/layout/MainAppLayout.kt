package com.tonancio.controlcenterstream.ui.layout

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Audiotrack
import androidx.compose.material.icons.filled.AutoAwesomeMosaic
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Speaker
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.tonancio.controlcenterstream.Screen
import com.tonancio.controlcenterstream.ui.audio.AudioScreen
import com.tonancio.controlcenterstream.ui.components.StreamDeckRailButton
import com.tonancio.controlcenterstream.ui.deck.StreamDeckScreen
import com.tonancio.controlcenterstream.ui.deck.StreamDeckViewModel
import com.tonancio.controlcenterstream.ui.music.MusicScreen
import com.tonancio.controlcenterstream.ui.scenes.ScenesScreen
import com.tonancio.controlcenterstream.ui.settings.SettingsScreen
import com.tonancio.controlcenterstream.ui.theme.ControlCenterStreamTheme
import com.tonancio.controlcenterstream.ui.twitch.TwitchScreen

@Composable
fun MainAppLayout() {
    val navController = rememberNavController()
    ControlCenterStreamTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF0F0F14) // Color oscuro espacial continuo
        ) {

            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    modifier = Modifier.verticalScroll(rememberScrollState())
                ) {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route

                    StreamDeckRailButton(
                        title = "Escenas",
                        icon = Icons.Default.AutoAwesomeMosaic,
                        isSelected = currentRoute == Screen.Scenes.name,
                        selectedColor = Color(0xFF6EA7FD),
                        onClick = { navController.navigate(Screen.Scenes.name) }
                    )
                    StreamDeckRailButton(
                        title = "Musica",
                        icon = Icons.Default.Audiotrack,
                        isSelected = currentRoute == Screen.Music.name,
                        selectedColor = Color(0xFF2DD279),
                        onClick = { navController.navigate(Screen.Music.name) }
                    )
                    StreamDeckRailButton(
                        title = "Twitch",
                        icon = Icons.Default.Message,
                        isSelected = currentRoute == Screen.Twitch.name,
                        selectedColor = Color(0xFFC19AFC),
                        onClick = { navController.navigate(Screen.Twitch.name) }
                    )
                    StreamDeckRailButton(
                        title = "Audio",
                        icon = Icons.Default.Speaker,
                        isSelected = currentRoute == Screen.Audio.name,
                        selectedColor = Color(0xFFFDA13A),
                        onClick = { navController.navigate(Screen.Audio.name) }
                    )
                    StreamDeckRailButton(
                        title = "Ajustes",
                        icon = Icons.Default.Settings,
                        isSelected = currentRoute == Screen.Settings.name,
                        selectedColor = Color(0xFFA5A8B7),
                        onClick = { navController.navigate(Screen.Settings.name) }
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Scenes.name
                    ) {
                        composable(Screen.Deck.name) {
                            StreamDeckScreen(
                                onSettingsClick = { navController.navigate(Screen.Settings.name) }
                            )
                        }
                        composable(Screen.Settings.name) {
                            val viewModel: StreamDeckViewModel = hiltViewModel()
                            val serverIp by viewModel.serverIp.collectAsState()
                            SettingsScreen(
                                serverIp = serverIp,
                                onIpChanged = { newIp -> viewModel.onIpChanged(newIp) },
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                        composable(Screen.Scenes.name) {
                            ScenesScreen(
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        composable(Screen.Music.name) {
                            MusicScreen(
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        composable(Screen.Twitch.name) {
                            TwitchScreen(
                                modifier = Modifier.fillMaxSize(),
//                                onIpChanged = { newIp -> viewModel.onIpChanged(newIp) }
                            )
                        }
                        composable(Screen.Audio.name) {
                            AudioScreen(
                                modifier = Modifier.fillMaxSize(),
                            )
                        }
                    }
                }
            }
        }
    }
}