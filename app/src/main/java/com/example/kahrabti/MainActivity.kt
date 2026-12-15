package com.example.kahrabti

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.kahrabti.navigation.AppNavigation
import com.example.kahrabti.ui.theme.KahrabtiTheme
import com.example.kahrabti.viewmodel.KahrabtiViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val viewModel = ViewModelProvider(this)[
            KahrabtiViewModel::class.java
        ]

        setContent {
            KahrabtiTheme {
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}