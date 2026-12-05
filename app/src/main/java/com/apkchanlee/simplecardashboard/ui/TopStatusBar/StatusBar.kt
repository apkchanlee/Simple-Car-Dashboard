package com.apkchanlee.simplecardashboard.ui.TopStatusBar

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.apkchanlee.simplecardashboard.R
import com.apkchanlee.simplecardashboard.ui.theme.SimpleCarDashboardTheme
import com.apkchanlee.simplecardashboard.ui.theme.blue
import com.apkchanlee.simplecardashboard.ui.theme.light_gray
import com.apkchanlee.simplecardashboard.ui.theme.white

import com.apkchanlee.simplecardashboard.viewmodel.LauncherViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun StatusBar(
    modifier: Modifier = Modifier,
    viewModel: LauncherViewModel = viewModel()
) {
    Row(modifier = modifier.fillMaxWidth()) {

        Spacer(modifier = Modifier.width(15.dp))


        Image(painter = painterResource(R.drawable.ic_bluetooth),
            contentDescription = null,
            colorFilter = ColorFilter.tint(blue))

        Text(text = "iPhone 17 Pro (18%)",
            color = light_gray,
            fontSize = 16.sp)

        Spacer(modifier = Modifier.width(15.dp))

        Image(painter = painterResource(R.drawable.ic_incognito),
            contentDescription = null,
            colorFilter = ColorFilter.tint(white))

        Spacer(modifier = Modifier.width(15.dp))

        Image(painter = painterResource(R.drawable.ic_dnd),
            contentDescription = null,
            colorFilter = ColorFilter.tint(white))


        Spacer(modifier = Modifier.fillMaxWidth().weight(1f))

        DateTime()

        Spacer(modifier = Modifier.width(15.dp))

        Image(painter = painterResource(R.drawable.ic_lte),
            contentDescription = null,
            colorFilter = ColorFilter.tint(white))

        Spacer(modifier = Modifier.width(15.dp))

        Image(painter = painterResource(R.drawable.ic_signal),
            contentDescription = null,
            colorFilter = ColorFilter.tint(white))

        Spacer(modifier = Modifier.width(15.dp))
    }
}

@Preview(device = "spec:parent=pixel_5,orientation=landscape", showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun StatusBarPreview() {
    SimpleCarDashboardTheme {
        StatusBar()
    }
}
