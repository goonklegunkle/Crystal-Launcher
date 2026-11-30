package com.example.crystallauncher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import android.content.Context
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val context: Context = this

        val settings = readSettingsFile(context)
        val homeApps = getHomeApps(settings)

        enableEdgeToEdge()
        setContent {
            ComposeHomeScreen(context, homeApps)
        }
    }
}

@Composable
fun Navigation() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "main_screen"){
        composable(route = Screen.HomeScreen.route){
        }
    }
}