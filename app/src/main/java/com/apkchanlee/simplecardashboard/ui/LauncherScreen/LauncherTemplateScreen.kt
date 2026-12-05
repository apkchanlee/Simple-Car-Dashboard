package com.apkchanlee.simplecardashboard.ui.LauncherScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.apkchanlee.simplecardashboard.ui.BottomNavigationBar.BottomNavigationBar
import com.apkchanlee.simplecardashboard.ui.TopStatusBar.StatusBar
import com.apkchanlee.simplecardashboard.ui.theme.SimpleCarDashboardTheme
import com.apkchanlee.simplecardashboard.viewmodel.LauncherViewModel

@Composable
fun LauncherTemplateScreen(
    modifier: Modifier = Modifier,
    viewModel: LauncherViewModel = viewModel()
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        StatusBar(viewModel = viewModel)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) {
            HomePage(viewModel = viewModel)
        }
        BottomNavigationBar(viewModel = viewModel)
    }
}

@Preview(device = "spec:parent=pixel_5,orientation=landscape", showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun LauncherTemplateScreenPreview() {
    SimpleCarDashboardTheme {
        LauncherTemplateScreen()
    }
}
