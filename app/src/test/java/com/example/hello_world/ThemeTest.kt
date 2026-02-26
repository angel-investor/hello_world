package com.example.hello_world

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.hello_world.ui.theme.*
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class ThemeTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun testLightThemeColors() {
        composeRule.setContent {
            Hello_worldTheme(useDarkTheme = false) {
                // Content not needed for color check
            }
        }
        // Verify that the primary color is the light variant
        assertEquals(PrimaryNavy, MaterialTheme.colorScheme.primary)
    }

    @Test
    fun testDarkThemeColors() {
        composeRule.setContent {
            Hello_worldTheme(useDarkTheme = true) {
                // Content not needed for color check
            }
        }
        assertEquals(PrimaryNavyDark, MaterialTheme.colorScheme.primary)
    }
}
