package com.example.hello_world

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.hello_world.ui.theme.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ThemeInstrumentedTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun activityUsesThemeColors() {
        composeRule.setContent {
            Hello_worldTheme {
                // The activity's content will be displayed
            }
        }
        // Assert that the background color of the root matches the primary color
        composeRule.onRoot()
            .assert(hasBackgroundColor(PrimaryNavy))
    }
}
