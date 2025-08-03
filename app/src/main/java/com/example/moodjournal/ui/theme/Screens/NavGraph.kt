package com.example.moodjournal

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.moodjournal.screens.HistoryScreen
import com.example.moodjournal.screens.LogMoodScreen
//import com.example.moodjournal.screens.MyMoodsScreen
import com.example.moodjournal.ui.theme.Screens.MyMoodsScreen

@Composable
fun NavigationGraph(navController: NavHostController) {
    NavHost(navController, startDestination = "log") {
        composable("log") { LogMoodScreen() }
        composable("history") { HistoryScreen() }
        composable("mymoods") { MyMoodsScreen() }
    }
}
