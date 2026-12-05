package com.apkchanlee.simplecardashboard

import android.app.Activity
import android.content.pm.ActivityInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.apkchanlee.simplecardashboard.ui.LauncherScreen.LauncherTemplateScreen
import com.apkchanlee.simplecardashboard.ui.theme.SimpleCarDashboardTheme
import com.apkchanlee.simplecardashboard.viewmodel.LauncherViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        enableEdgeToEdge()

        setContent {
            val viewModel: LauncherViewModel = viewModel()
            SimpleCarDashboardTheme {

                FullScreen()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background
                ) { innerPadding ->
                    MainLauncher(
                        activity = this,
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Composable
fun MainLauncher(
    activity: Activity?,
    modifier: Modifier = Modifier,
    viewModel: LauncherViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
    }
    LauncherTemplateScreen(modifier = modifier.fillMaxSize(), viewModel = viewModel)
}

@Composable
fun FullScreen() {

    val context = LocalContext.current
    val window = (context as? Activity)?.window

    DisposableEffect(window) {
        val controller = window?.let {
            WindowCompat.getInsetsController(it, it.decorView)
        }
        controller?.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        controller?.hide(WindowInsetsCompat.Type.statusBars())

        onDispose {
            controller?.show(WindowInsetsCompat.Type.statusBars())
        }
    }
}

@Preview(device = "spec:parent=pixel_5,orientation=landscape", showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun MainLauncherPreview() {
    SimpleCarDashboardTheme {
        LauncherTemplateScreen()
    }
}
