package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun RulesScreen(nav: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Quiz Rules:\n• Confirm answers\n• Score saved\n• Minimum 5 questions", fontSize = 18.sp)
        Spacer(Modifier.height(20.dp))
        Button(onClick = { nav.navigate("quiz") }) {
            Text("Start Quiz")
        }
    }
}
