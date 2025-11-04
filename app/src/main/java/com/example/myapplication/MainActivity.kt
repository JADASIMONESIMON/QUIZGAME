package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.screens.*
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize SharedPreferences
        Prefs.init(this)

        setContent {
            MyApplicationTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "splash") {

        composable("splash") {
            SplashScreen { nav.navigate("welcome") }
        }

        composable("welcome") {
            WelcomeScreen(nav)
        }

        composable("register") {
            RegisterScreen(nav)
        }

        composable("login") {
            LoginScreen(nav)
        }

        composable("rules") {
            RulesScreen(nav)
        }

        composable("quiz") {
            QuizScreen(nav)
        }

        composable("result") {
            ResultScreen(nav)
        }

        composable("history") {
            HistoryScreen(nav)
        }
    }
}
