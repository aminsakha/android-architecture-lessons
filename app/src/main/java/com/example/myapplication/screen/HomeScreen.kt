package com.example.myapplication.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onOpenSimpleScreenClicked: () -> Unit,
    onOpenGreetingScreenClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = onOpenSimpleScreenClicked,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Open Screen (No Param)")
        }

        Button(
            onClick = onOpenGreetingScreenClicked,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Open Screen (With Param)")
        }
    }
}
