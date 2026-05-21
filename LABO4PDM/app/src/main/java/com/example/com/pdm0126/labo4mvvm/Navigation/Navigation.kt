package com.example.com.pdm0126.labo4mvvm.Navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.com.pdm0126.labo4mvvm.ViewModel.GeneralViewModel
import com.example.com.pdm0126.labo4mvvm.view.TaskScreen
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val viewModel: GeneralViewModel = viewModel()

    NavHost(navController = navController, startDestination = "task_screen") {
        composable("task_screen") {
            TaskScreen(ViewModel = viewModel())
        }
    }
}