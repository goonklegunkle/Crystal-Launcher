package com.example.crystallauncher

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ComposeAppDrawerScreen() {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier= Modifier.fillMaxSize()
    ){

        Text(
            text="Settings",
            modifier = Modifier.
            clickable(
                onClick = {

                }
            )
        )
    }
}