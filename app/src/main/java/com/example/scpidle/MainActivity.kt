package com.example.scpidle

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.scpidle.ui.ScpIdleApp
import com.example.scpidle.ui.theme.SCPIdleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // La app se dibuja también detrás de las barras del sistema
        enableEdgeToEdge(
            // Las barras se ponen en modo oscuro porque el tema de la app es oscuro
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            // el theme se aplica a toda la app
            SCPIdleTheme {
                ScpIdleApp()
            }
        }
    }
}