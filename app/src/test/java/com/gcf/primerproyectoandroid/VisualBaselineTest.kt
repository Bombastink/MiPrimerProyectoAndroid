package com.gcf.primerproyectoandroid

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.gcf.primerproyectoandroid.ui.MainScreen
import com.gcf.primerproyectoandroid.ui.theme.PrimerProyectoAndroidTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34])
class VisualBaselineTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testMainScreenDisplaysWelcomeAndButton() {
        var clicked = false
        composeTestRule.setContent {
            PrimerProyectoAndroidTheme {
                MainScreen(
                    onEntrarClick = { clicked = true }
                )
            }
        }

        composeTestRule.onNodeWithText("Bienvenido").assertExists()
        composeTestRule.onNodeWithText("Entrar").assertExists().performClick()
        assert(clicked)
    }
}
