package com.example.com.pdm0126.labo4mvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.com.pdm0126.labo4mvvm.Navigation.AppNavigation
import com.example.com.pdm0126.labo4mvvm.ui.theme.Labo4MVVMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
             Labo4MVVMTheme{
            AppNavigation()
            }
        }
    }
}


