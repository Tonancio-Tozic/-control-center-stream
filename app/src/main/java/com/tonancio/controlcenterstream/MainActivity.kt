package com.tonancio.controlcenterstream

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tonancio.controlcenterstream.ui.theme.MainAppLayout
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

            MainAppLayout()
        }
    }
}





