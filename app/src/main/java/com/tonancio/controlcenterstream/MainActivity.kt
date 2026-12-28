package com.tonancio.controlcenterstream

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tonancio.controlcenterstream.ui.theme.ControlCenterStreamTheme
import com.tonancio.controlcenterstream.ui.theme.SettingsScreen


import com.tonancio.controlcenterstream.ui.theme.StreamDeckScreen
import com.tonancio.controlcenterstream.ui.theme.StreamDeckViewModel
import dagger.hilt.android.AndroidEntryPoint


enum class Screen {
    Deck,
    Settings
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ControlCenterStreamTheme {
                val navController = rememberNavController()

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





