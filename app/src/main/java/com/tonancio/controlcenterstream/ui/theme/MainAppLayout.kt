package com.tonancio.controlcenterstream.ui.theme

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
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
            NavigationRail() {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                NavigationRailItem(
                    selected = currentRoute == Screen.Deck.name,
                    onClick = {
                        navController.navigate(Screen.Deck.name)
                    },
                    icon = { /*TODO*/ },
                    label = { Text("Deck") }
                )
                NavigationRailItem(
                    selected = currentRoute == Screen.Settings.name,
                    onClick = {
                        navController.navigate(Screen.Settings.name)
                    },
                    icon = { /*TODO*/ },
                    label = { Text("Settings") }
                )
                NavigationRailItem(
                    selected = false,
                    onClick = { /*TODO*/ },
                    icon = { /*TODO*/ },
                    label = { /*TODO*/ }
                )
                NavigationRailItem(
                    selected = false,
                    onClick = { /*TODO*/ },
                    icon = { /*TODO*/ },
                    label = { /*TODO*/ }
                )
            }

            Box(modifier = Modifier.weight(1f).fillMaxSize()) {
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