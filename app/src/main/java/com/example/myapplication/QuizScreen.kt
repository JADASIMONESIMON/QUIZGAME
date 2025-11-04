package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.Prefs

data class Question(val text: String, val opts: List<String>, val correct: List<Int>)

@Composable
fun QuizScreen(nav: NavController) {
    var qIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var selected by remember { mutableStateOf(mutableListOf<Int>()) }
    var showConfirm by remember { mutableStateOf(false) }

    val questions = listOf(
        Question("2 + 2 = ?", listOf("3","4","5"), listOf(1)),
        Question("Select fruits:", listOf("Apple","Car","Banana"), listOf(0,2)),
        Question("Capital of France?", listOf("Rome","Paris","London"), listOf(1)),
        Question("Select mammals:", listOf("Whale","Shark","Bear"), listOf(0,2)),
        Question("Android uses?", listOf("Kotlin","Python","Swift"), listOf(0))
    )

    Column(
        Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(questions[qIndex].text)

        Spacer(Modifier.height(16.dp))

        questions[qIndex].opts.forEachIndexed { i, opt ->
            Row {
                Checkbox(
                    checked = selected.contains(i),
                    onCheckedChange = {
                        if (selected.contains(i)) selected.remove(i)
                        else selected.add(i)
                    }
                )
                Text(opt)
            }
        }

        Spacer(Modifier.height(20.dp))

        Button(onClick = { showConfirm = true }) {
            Text("Confirm answer")
        }

        if (showConfirm) {
            AlertDialog(
                onDismissRequest = { showConfirm = false },
                title = { Text("Confirm answer?") },
                confirmButton = {
                    TextButton(onClick = {
                        if (selected.sorted() == questions[qIndex].correct.sorted()) {
                            score++
                        }
                        selected.clear()
                        showConfirm = false
                        if (qIndex == questions.size - 1) {
                            Prefs.saveScore(score)
                            nav.navigate("result")
                        } else {
                            qIndex++
                        }
                    }) { Text("OK") }
                },
                dismissButton = {
                    TextButton(onClick = { showConfirm = false }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}
