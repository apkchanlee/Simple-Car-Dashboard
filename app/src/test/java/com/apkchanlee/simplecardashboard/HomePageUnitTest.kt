package com.apkchanlee.simplecardashboard

import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import com.apkchanlee.simplecardashboard.data.VehicleData
import org.junit.Test

import org.junit.Assert.*
import org.junit.Rule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.apkchanlee.simplecardashboard.ui.BottomNavigationBar.MotorOnOffButton
import com.apkchanlee.simplecardashboard.ui.BottomNavigationBar.TextColorKey
import com.apkchanlee.simplecardashboard.ui.LauncherScreen.HomePage
import com.apkchanlee.simplecardashboard.ui.LauncherScreen.Speedometer
import com.apkchanlee.simplecardashboard.ui.theme.green
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */

@RunWith(RobolectricTestRunner::class)
class HomePageUnitTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun displaysPositiveSpeed() {
        val mockData = VehicleData(status = "Driving", speed = -43)

        composeTestRule.setContent {
            Speedometer(mockData.speed)
        }

        if(mockData.speed < 0) {
            composeTestRule.onNodeWithText("0").assertIsDisplayed()
        } else if(mockData.speed < 200) {
            composeTestRule.onNodeWithText(mockData.speed.toString()).assertIsDisplayed()
        } else {
            composeTestRule.onNodeWithText("199").assertIsDisplayed()
        }
    }
}