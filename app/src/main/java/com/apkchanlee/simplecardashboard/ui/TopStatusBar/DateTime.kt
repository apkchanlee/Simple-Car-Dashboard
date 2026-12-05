package com.apkchanlee.simplecardashboard.ui.TopStatusBar

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun DateTime() {

    var currentDateTime by remember { mutableStateOf(LocalDateTime.now()) }

    LaunchedEffect(Unit) {
        while (true) {
            currentDateTime = LocalDateTime.now()
            delay(1000L) // Updates every second
        }
    }

    val formatter = remember {
        DateTimeFormatter.ofPattern("EEE dd MMM  hh mm a")
    }

    Text(text = currentDateTime.format(formatter),
        fontSize = 16.sp)
}