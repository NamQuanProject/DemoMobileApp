package com.cerebro.demomobile

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.assertTextEquals
import org.junit.Rule
import org.junit.Test

class MainActivityTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testIncrementButtonIncreasesCount() {
        // Check initial state
        composeTestRule.onNodeWithTag("counterText").assertTextEquals("Count: 0")

        // Click increment button
        composeTestRule.onNodeWithTag("incrementButton").performClick()

        // Check updated state
        composeTestRule.onNodeWithTag("counterText").assertTextEquals("Count: 1")
    }
}