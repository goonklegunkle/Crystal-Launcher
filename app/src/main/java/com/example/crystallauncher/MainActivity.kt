package com.example.crystallauncher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import android.content.Intent
import androidx.core.content.ContextCompat.startActivity
import kotlin.also
import android.content.Context
import android.util.Log
import org.json.JSONObject
import org.json.JSONArray



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val context: Context = this

        val settings = readSettingsFile(context)
        val homeApps = getHomeApps(settings)

        enableEdgeToEdge()
        setContent {
            ComposeApp(context, homeApps)
        }
    }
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

@Composable
fun ComposeApp(context: Context, homeApps: JSONArray){
    Column(
        modifier = Modifier
            .fillMaxSize(),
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
    }
}

@Composable
fun AppCard(appName: String, intent: Intent, context: Context){
    Settings()
    Text(
        text = appName,
        Modifier
            .padding(16.dp)
            .clickable(onClick = {
                startActivity(context, intent, null)
            }),
        fontSize = 30.sp
    )
}