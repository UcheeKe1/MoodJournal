package com.example.moodjournal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moodjournal.data.MoodDatabase
import com.example.moodjournal.data.MoodEntry
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import androidx.compose.ui.platform.LocalContext

@Composable
fun HistoryScreen() {
    val context = LocalContext.current
    val dao = MoodDatabase.getDatabase(context).moodDao()
    val scope = rememberCoroutineScope()

    var moods by remember { mutableStateOf(listOf<MoodEntry>()) }

    LaunchedEffect(true) {
        dao.getAllMoods().collect { moods = it }
    }

    Column(Modifier.padding(16.dp)) {
        Text("Mood History", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(12.dp))

        LazyColumn {
            items(moods.size) { i ->
                val mood = moods[i]
                Card(Modifier.padding(4.dp)) {
                    Column(Modifier.padding(8.dp)) {
                        Text("Mood: ${mood.mood}")
                        Text("Note: ${mood.note ?: "No note"}")
                    }
                }
            }
        }
    }
}
