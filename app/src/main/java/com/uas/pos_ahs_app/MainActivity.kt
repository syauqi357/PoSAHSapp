package com.uas.pos_ahs_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.uas.pos_ahs_app.ui.screen.PosScreen
import com.uas.pos_ahs_app.ui.theme.PosAhsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PosAhsTheme {
                PosScreen()
            }
        }
    }
}
