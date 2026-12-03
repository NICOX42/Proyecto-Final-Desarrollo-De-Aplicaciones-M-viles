package com.example.mototaller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import com.example.mototaller.navigation.MotoTallerNavigation

private val esquemaRojo = lightColorScheme(
    primary = Color(0xFFA52228),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDADB),
    onPrimaryContainer = Color(0xFF410007),
    inversePrimary = Color(0xFFFFB3B4),
    secondary = Color(0xFF90474B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFDADB),
    onSecondaryContainer = Color(0xFF410007),
    tertiary = Color(0xFF894D30),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFDBC9),
    onTertiaryContainer = Color(0xFF331204),
    surfaceTint = Color(0xFFA52228)
)

class MotoTallerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = esquemaRojo) { MotoTallerNavigation() }
        }
    }
}
