package com.kazanamazim.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.kazanamazim.pro.ui.KazaDarkColorScheme
import com.kazanamazim.pro.ui.KazaLightColorScheme
import com.kazanamazim.pro.ui.KazaViewModel
import com.kazanamazim.pro.ui.MainScreen

class MainActivity : ComponentActivity() {
    private val viewModel: KazaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            val isDark by viewModel.isDarkTheme.collectAsState()
            val colorScheme = if (isDark) KazaDarkColorScheme else KazaLightColorScheme

            MaterialTheme(colorScheme = colorScheme) {
                MainScreen(viewModel)
            }
        }
    }
}
