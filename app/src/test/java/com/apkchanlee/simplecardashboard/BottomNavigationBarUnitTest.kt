package com.apkchanlee.simplecardashboard

import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.apkchanlee.simplecardashboard.data.VehicleData
import com.apkchanlee.simplecardashboard.ui.BottomNavigationBar.MotorOnOffButton
import com.apkchanlee.simplecardashboard.ui.BottomNavigationBar.TextColorKey
import com.apkchanlee.simplecardashboard.ui.theme.green
import org.junit.Test

import org.junit.Assert.*
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */

@RunWith(RobolectricTestRunner::class)
class BottomNavigationBarUnitTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun textColorChangeTest() {

        val mockData = VehicleData(motorOn = true)

        composeTestRule.setContent {
            MotorOnOffButton(mockData.motorOn)
        }

        composeTestRule.onNodeWithText("ON", useUnmergedTree = true).assertIsDisplayed()
            .assert(SemanticsMatcher.expectValue(TextColorKey, green))
    }
}