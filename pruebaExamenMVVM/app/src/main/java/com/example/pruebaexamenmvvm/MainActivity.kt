package com.example.pruebaexamenmvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.pruebaexamenmvvm.ui.screen.producteScreen
import com.example.pruebaexamenmvvm.ui.theme.PruebaExamenMVVMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebaExamenMVVMTheme {
                producteScreen()
            }
        }
    }
}