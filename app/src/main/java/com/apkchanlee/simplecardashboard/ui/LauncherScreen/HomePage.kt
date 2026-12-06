package com.apkchanlee.simplecardashboard.ui.LauncherScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.apkchanlee.simplecardashboard.ui.theme.SimpleCarDashboardTheme
import com.apkchanlee.simplecardashboard.ui.theme.white
import com.apkchanlee.simplecardashboard.viewmodel.LauncherViewModel

@Composable
fun HomePage(
    modifier: Modifier = Modifier,
    viewModel: LauncherViewModel = viewModel()
) {

    val vehicleData by viewModel.vehicleData.collectAsState()

    Box(modifier = modifier.fillMaxSize()
        .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.CenterStart
    ) {

        Text(modifier = Modifier.size(200.dp)
            .rotate(90F),
            text = vehicleData.status, color = white,
            textAlign = TextAlign.Center)

        Box(modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Speedometer(vehicleData.speed)
        }
    }

}

@Composable
fun Speedometer(speed: Int) {
    Text(text = if(speed < 0) "0" else if(speed < 200) speed.toString() else "199",
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center,
        fontSize = 50.sp
    )
}

@Preview(device = "spec:parent=pixel_5,orientation=landscape", showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun HomePagePreview() {
    SimpleCarDashboardTheme {
        HomePage()
    }
}
