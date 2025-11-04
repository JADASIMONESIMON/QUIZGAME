package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.Prefs

@Composable
fun HistoryScreen(nav: NavController) {
    val history = Prefs.getHistory()

    Column(
        Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text("Play History", fontSize = 24.sp)
        Spacer(Modifier.height(10.dp))

        if (history.isEmpty()) {
            Text("No games played yet.")
        } else {
            history.forEachIndexed { index, score ->
                Text("Game ${index + 1}: Score = $score")
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(onClick = { nav.navigate("welcome") }) {
            Text("Back")
        }
    }
}
