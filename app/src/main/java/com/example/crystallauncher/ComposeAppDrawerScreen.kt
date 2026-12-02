package com.example.crystallauncher

import android.content.Context
import android.content.Intent
import android.content.pm.LauncherApps
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.os.Process
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity

@Composable
fun ComposeAppDrawerScreen(context: Context) {

    val launcherApps = remember {
        context.getSystemService(Context.LAUNCHER_APPS_SERVICE) as LauncherApps
    }

    val activities = remember {
        launcherApps.getActivityList(null, Process.myUserHandle())
    }

    LazyColumn(
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
    ) {
        activities.forEach { activity ->
            val intent = Intent(Intent.ACTION_MAIN).also {
                it.`package` = activity.applicationInfo.packageName
            }
            item {
                Text(
                    text = activity.label.toString(),
                    modifier = Modifier
                        .padding(16.dp)
                        .clickable(
                            onClick = {
                                startActivity(context, intent, null)
                            }
                        ),
                    fontSize = 30.sp,
                    color = Color.White
                )
            }
        }
    }
}