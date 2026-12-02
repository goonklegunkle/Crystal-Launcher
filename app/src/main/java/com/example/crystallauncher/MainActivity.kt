package com.example.crystallauncher

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val context: Context = this
        setContent {
            Navigation(context)
        }
    }
}

@Composable
fun Navigation(context: Context) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "home_screen"){
        composable(route = Screen.HomeScreen.route){
            ComposeHomeScreen(navController, context)
        }
        composable(route = Screen.AppDrawerScreen.route){
            ComposeAppDrawerScreen(context)
        }
    }
}