package com.example.moodjournal

import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val items = listOf(BottomNavItem.Log, BottomNavItem.History, BottomNavItem.MyMoods)

    Scaffold(
        bottomBar = {
            BottomNavigation {
                items.forEach {
                    BottomNavigationItem(
                        icon = { Text(it.emoji) },
                        label = { Text(it.label) },
                        selected = false,
                        onClick = {
                            navController.navigate(it.route)
                        }
                    )
                }
            }
        }
    ) {
        NavigationGraph(navController)
    }
}
