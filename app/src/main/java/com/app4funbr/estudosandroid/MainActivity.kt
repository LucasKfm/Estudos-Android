package com.app4funbr.estudosandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.app4funbr.estudosandroid.core.ui.theme.EstudosTheme
import com.app4funbr.estudosandroid.navigation.AppNavHost

/** Única Activity do app. Toda a navegação entre exemplos é feita em Compose. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EstudosTheme { AppNavHost() }
        }
    }
}
