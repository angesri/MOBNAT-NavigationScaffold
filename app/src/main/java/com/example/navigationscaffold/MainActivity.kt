package com.example.navigationscaffold

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.navigationscaffold.ui.screens.ScaffoldApp
import com.example.navigationscaffold.ui.theme.NavigationScaffoldTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            NavigationScaffoldTheme {
                ScaffoldApp()
            }
        }
    }
}
