package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.Prefs

@Composable
fun ResultScreen(nav: NavController) {
    val score = Prefs.getLastScore()

    Column(
        Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Final Score: $score", fontSize = 32.sp)
        Spacer(Modifier.height(20.dp))
        Button(onClick = { nav.navigate("history") }) {
            Text("View History")
        }
    }
}
