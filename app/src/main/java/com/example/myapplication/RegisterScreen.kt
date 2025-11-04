package com.example.myapplication.screens

import android.util.Patterns
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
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

    Column(Modifier.padding(20.dp)) {
        OutlinedTextField(first, { first = it }, label = { Text("First Name") })
        OutlinedTextField(last, { last = it }, label = { Text("Family Name") })
        OutlinedTextField(dob, { dob = it }, label = { Text("Date of Birth") })
        OutlinedTextField(email, { email = it }, label = { Text("Email") })
        OutlinedTextField(pass, { pass = it }, label = { Text("Password") })

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                if (first.length in 3..30 && Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Prefs.saveUser(email)
                    nav.popBackStack()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Register") }
    }
}
