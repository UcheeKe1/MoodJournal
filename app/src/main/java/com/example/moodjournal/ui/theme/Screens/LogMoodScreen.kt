package com.example.moodjournal.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.moodjournal.data.MoodDatabase
import com.example.moodjournal.data.MoodEntry
import kotlinx.coroutines.launch

@Composable
fun LogMoodScreen() {
    val context = LocalContext.current
    val db = MoodDatabase.getDatabase(context)
    val scope = rememberCoroutineScope()

    var selectedMood by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Text("How are you feeling?", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(8.dp))
        Text("Select Your Mood:")

        Row {
            listOf("😄", "😊", "😐", "😞", "😡").forEach { emoji ->
                Text(
                    emoji,
                    modifier = Modifier
                        .padding(8.dp)
                        .clickable { selectedMood = emoji }
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = { Text("Add a note (optional)") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (selectedMood.isNotEmpty()) {
                    val entry = MoodEntry(mood = selectedMood, note = note, timestamp = System.currentTimeMillis())
                    scope.launch {
                        db.moodDao().insertMood(entry)
                        Toast.makeText(context, "Mood Saved!", Toast.LENGTH_SHORT).show()
                        note = ""
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text("Save Mood")
        }
    }
}
