package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.Prefs

@Composable
fun LoginScreen(nav: NavController) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var showRegisterButton by remember { mutableStateOf(false) }

    val savedEmail = Prefs.getUserEmail()
    val savedPass = Prefs.getUserPassword()

    Column(
        Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        if (error.isNotBlank()) {
            Text(error, color = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(8.dp))
        }

        if (showRegisterButton) {
            Button(
                onClick = { nav.navigate("register") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Register New Account")
            }
            Spacer(Modifier.height(16.dp))
        }

        Button(
            onClick = {
                when {
                    email.isBlank() || pass.isBlank() -> {
                        error = "Please enter email & password"
                        showRegisterButton = false
                    }

                    savedEmail == null || savedPass == null -> {
                        error = "No account found. Register first!"
                        showRegisterButton = true
                    }

                    email != savedEmail || pass != savedPass -> {
                        error = "Incorrect email or password"
                        showRegisterButton = true
                    }

                    else -> {
                        error = ""
                        showRegisterButton = false
                        nav.navigate("rules")
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }
    }
}
