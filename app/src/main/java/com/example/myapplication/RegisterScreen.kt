package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.Prefs

@Composable
fun RegisterScreen(nav: NavController) {

    var first by remember { mutableStateOf("") }
    var last by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    // Validation flags
    val validFirst = first.matches(Regex("^[A-Za-z]{3,30}$"))
    val validLast = last.matches(Regex("^[A-Za-z]{3,30}$"))
    val validDob = dob.matches(Regex("^\\d{2}/\\d{2}/\\d{4}$")) // MM/DD/YYYY
    val validEmail = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    val validPass = pass.matches(Regex("^(?=.*[A-Za-z])(?=.*\\d).{6,}$"))

    val allValid = validFirst && validLast && validDob && validEmail && validPass

    Column(
        Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {

        // FIRST NAME
        OutlinedTextField(
            value = first,
            onValueChange = { first = it },
            label = { Text("First Name") },
            isError = !validFirst && first.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        )
        if (!validFirst && first.isNotEmpty()) {
            Text("3–30 letters only", color = Color.Red, fontSize = MaterialTheme.typography.labelSmall.fontSize)
        }

        Spacer(Modifier.height(12.dp))

        // LAST NAME
        OutlinedTextField(
            value = last,
            onValueChange = { last = it },
            label = { Text("Family Name") },
            isError = !validLast && last.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        )
        if (!validLast && last.isNotEmpty()) {
            Text("3–30 letters only", color = Color.Red, fontSize = MaterialTheme.typography.labelSmall.fontSize)
        }

        Spacer(Modifier.height(12.dp))

        // DOB
        OutlinedTextField(
            value = dob,
            onValueChange = { dob = it },
            label = { Text("Date of Birth (MM/DD/YYYY)") },
            isError = !validDob && dob.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        )
        if (!validDob && dob.isNotEmpty()) {
            Text("Format required: MM/DD/YYYY", color = Color.Red, fontSize = MaterialTheme.typography.labelSmall.fontSize)
        }

        Spacer(Modifier.height(12.dp))

        // EMAIL
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            isError = !validEmail && email.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        )
        if (!validEmail && email.isNotEmpty()) {
            Text("Invalid email format", color = Color.Red, fontSize = MaterialTheme.typography.labelSmall.fontSize)
        }

        Spacer(Modifier.height(12.dp))

        // PASSWORD
        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Password") },
            isError = !validPass && pass.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        )
        if (!validPass && pass.isNotEmpty()) {
            Text("Min 6 chars, must contain a letter and number", color = Color.Red, fontSize = MaterialTheme.typography.labelSmall.fontSize)
        }

        Spacer(Modifier.height(24.dp))

        // REGISTER BUTTON
        Button(
            onClick = {
                Prefs.saveUser(email, pass)
                nav.popBackStack()
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = allValid
        ) {
            Text("Register")
        }
    }
}
