package com.example.moodjournal.ui.theme.Screens

import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.example.moodjournal.data.MoodDatabase
import kotlinx.coroutines.flow.collect
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MyMoodsScreen() {
    val context = LocalContext.current
    val dao = MoodDatabase.getDatabase(context).moodDao()
    var moodCount by remember { mutableStateOf<Map<String, Int>>(emptyMap()) }

    LaunchedEffect(true) {
        dao.getAllMoods().collect { moods ->
            moodCount = moods.groupingBy { it.mood }.eachCount()
        }
    }

    Column(Modifier.padding(16.dp)) {
        Text("Mood Summary", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(12.dp))
        moodCount.forEach { (mood, count) ->
            Text("$mood: $count times")
        }
    }
}
