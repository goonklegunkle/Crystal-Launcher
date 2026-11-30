package com.example.crystallauncher

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import androidx.navigation.NavController
import org.json.JSONArray
import org.json.JSONObject

@Composable
fun ComposeHomeScreen(context: Context, navController: NavController){
    val settings = readSettingsFile(context)
    val homeApps = getHomeApps(settings)

    Column(
        modifier = Modifier
            .fillMaxSize()
            ,
        verticalArrangement = Arrangement.Center
    ){
        for(i in 0 until homeApps.length()){
            val app = homeApps.getJSONObject(i)
            val appDisplayName = app.getString("display-name")
            val appPackage = app.getString("package")

            AppCard(
                appDisplayName,
                Intent(Intent.ACTION_MAIN).also {
                    it.`package` = appPackage
                },
                context
            )
        }
        Text(
            text = "App Drawer",
            Modifier
                .padding(16.dp)
                .clickable(
                    onClick = { navController.navigate(Screen.AppDrawerScreen.route) }
                )
        )
    }
}

@Composable
fun AppCard(appName: String, intent: Intent, context: Context) {
    Text(
        text = appName,
        Modifier
            .padding(16.dp)
            .clickable(
                onClick = { startActivity(context, intent, null) }
            ),
        fontSize = 30.sp
    )
}

fun readSettingsFile(context: Context): String{
    val settingsContent = context.assets
        .open("settings.json")
        .bufferedReader()
        .use { reader -> reader.readText() }

    return settingsContent
}

fun getHomeApps(settings: String): JSONArray {
    val root = JSONObject(settings)
    val home = root.getJSONObject("home")
    val apps = home.getJSONArray("apps")

    return apps
}
