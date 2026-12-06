package com.apkchanlee.simplecardashboard.ui.BottomNavigationBar

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.SemanticsPropertyKey
import androidx.compose.ui.semantics.SemanticsPropertyReceiver
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.apkchanlee.simplecardashboard.R
import com.apkchanlee.simplecardashboard.ui.theme.SimpleCarDashboardTheme
import com.apkchanlee.simplecardashboard.ui.theme.blue

import com.apkchanlee.simplecardashboard.viewmodel.LauncherViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.apkchanlee.simplecardashboard.ui.theme.green
import com.apkchanlee.simplecardashboard.ui.theme.light_gray
import com.apkchanlee.simplecardashboard.ui.theme.white

@Composable
fun BottomNavigationBar(
    modifier: Modifier = Modifier,
    viewModel: LauncherViewModel = viewModel()
) {

    val vehicleData by viewModel.vehicleData.collectAsState()

    Row(modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically) {

        Spacer(modifier = Modifier.width(15.dp))


        Image(painter = painterResource(R.drawable.ic_apps),
            contentDescription = null,
            colorFilter = ColorFilter.tint(white))

        Spacer(modifier = Modifier.width(15.dp))


        Image(painter = painterResource(R.drawable.ic_navigation),
            contentDescription = null,
            colorFilter = ColorFilter.tint(white))

        Spacer(modifier = Modifier.width(15.dp))


        Image(painter = painterResource(R.drawable.ic_music),
            contentDescription = null,
            colorFilter = ColorFilter.tint(white))

        Spacer(modifier = Modifier
            .fillMaxWidth()
            .weight(1f))

        Image(modifier = Modifier.rotate(90F),
            painter = painterResource(R.drawable.ic_battery),
            contentDescription = null,
            colorFilter = ColorFilter.tint(green))

        Spacer(modifier = Modifier.width(5.dp))

        Text(text = "100%", color = green, fontSize = 16.sp)

        Spacer(modifier = Modifier.width(15.dp))

        MotorOnOffButton(vehicleData.motorOn)

        Spacer(modifier = Modifier.width(15.dp))
    }
}


val TextColorKey = SemanticsPropertyKey<Color>("TextColor")
var SemanticsPropertyReceiver.textColor by TextColorKey

@Composable
fun MotorOnOffButton(motorOn : Boolean) {

    val textColor = if (motorOn) green else light_gray

    Button(
        shape = RoundedCornerShape(20.dp),
        onClick = { }
    ) {

        Image(painter = painterResource(R.drawable.ic_engine),
            contentDescription = null,
            colorFilter = ColorFilter.tint(textColor))

        Spacer(modifier = Modifier.width(5.dp))

        Text(text = if (motorOn) "ON" else "OFF",
            color = textColor,
            fontSize = 16.sp,
            modifier = Modifier.semantics {
                this.textColor = textColor
            })
    }
}

@Preview(device = "spec:parent=pixel_5,orientation=landscape", showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun BottomNavigationBarPreview() {
    SimpleCarDashboardTheme {
        BottomNavigationBar()
    }
}
