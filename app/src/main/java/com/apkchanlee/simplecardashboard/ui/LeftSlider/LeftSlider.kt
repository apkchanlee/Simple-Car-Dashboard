package com.apkchanlee.simplecardashboard.ui.LeftSlider

import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.apkchanlee.simplecardashboard.ui.theme.SimpleCarDashboardTheme

import com.apkchanlee.simplecardashboard.viewmodel.LauncherViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LeftSlider(
    modifier: Modifier = Modifier,
    viewModel: LauncherViewModel = viewModel()
) {
    Text(
        text = "Left Slider",
        modifier = modifier.background(MaterialTheme.colorScheme.background),
        color = MaterialTheme.colorScheme.onBackground
    )
}

@Preview(device = "spec:parent=pixel_5,orientation=landscape", showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun LeftSliderPreview() {
    SimpleCarDashboardTheme {
        LeftSlider()
    }
}
