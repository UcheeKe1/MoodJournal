package com.example.moodjournal

sealed class BottomNavItem(val route: String, val label: String, val emoji: String) {
    object Log : BottomNavItem("log", "Log Mood", "😊")
    object History : BottomNavItem("history", "History", "📜")
    object MyMoods : BottomNavItem("mymoods", "My Moods", "📊")
}
