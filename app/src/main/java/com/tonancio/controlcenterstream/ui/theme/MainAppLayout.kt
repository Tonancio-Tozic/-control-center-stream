package com.tonancio.controlcenterstream.ui.theme

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddBox
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.Audiotrack
import androidx.compose.material.icons.filled.AutoAwesomeMosaic
import androidx.compose.material.icons.filled.AutoDelete
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Speaker
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.tonancio.controlcenterstream.Screen


@Composable
fun MainAppLayout() {
    val navController = rememberNavController()
    ControlCenterStreamTheme {

        Row(modifier = Modifier.fillMaxSize()) {
            NavigationRail(
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                // Botón Escenas
                StreamDeckRailButton(
                    title = "Escenas",
                    icon = Icons.Default.AutoAwesomeMosaic,
                    isSelected = currentRoute == Screen.Deck.name,
                    selectedColor = Color(0xFF6EA7FD), // Color pastel destacado
                    onClick = { navController.navigate(Screen.Deck.name) }
                )
                // Botón Música
                StreamDeckRailButton(
                    title = "Musica",
                    icon = Icons.Default.Audiotrack,
                    isSelected = false,
                    selectedColor = Color(0xFF2DD279),
                    onClick = { /* TODO */ }
                )

                // Botón Twitch
                StreamDeckRailButton(
                    title = "Twitch",
                    icon = Icons.Default.Message,
                    isSelected = false,
                    selectedColor = Color(0xFFC19AFC),
                    onClick = { /* TODO */ }
                )

                // Botón Audio
                StreamDeckRailButton(
                    title = "Audio",
                    icon = Icons.Default.Speaker,
                    isSelected = false,
                    selectedColor = Color(0xFFFDA13A),
                    onClick = { /* TODO */ }
                )
                // Botón Ajustes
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
                    startDestination = Screen.Deck.name
                ) {
                    composable(Screen.Deck.name) {
                        StreamDeckScreen(
                            onSettingsClick = { navController.navigate(Screen.Settings.name) })
                    }
                    composable(Screen.Settings.name) {
                        val viewModel: StreamDeckViewModel = hiltViewModel()
                        val serverIp by viewModel.serverIp.collectAsState()
                        SettingsScreen(
                            serverIp = serverIp,
                            onIpChanged = { newIp -> viewModel.onIpChanged(newIp) },
                            onBackClick = { navController.popBackStack() })
                    }
                }
            }
        }
    }

}