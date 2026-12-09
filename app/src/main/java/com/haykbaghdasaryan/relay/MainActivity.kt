package com.haykbaghdasaryan.relay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.haykbaghdasaryan.relay.core.designsystem.theme.RelayTheme
import com.haykbaghdasaryan.relay.feature.chatlist.ChatListScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RelayTheme {
                ChatListScreen()
            }
        }
    }
}
