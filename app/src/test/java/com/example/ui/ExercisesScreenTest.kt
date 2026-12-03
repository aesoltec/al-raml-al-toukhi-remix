package com.example.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performScrollToNode
import com.example.ui.screens.ExercisesScreen
import com.example.ui.theme.AlRamlTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExercisesScreenTest {

  @get:Rule
  val composeRule = createComposeRule()

  @Test
  fun `theme examples render sixteen houses in the canonical layout`() {
    composeRule.setContent {
      AlRamlTheme {
        ExercisesScreen()
      }
    }

    val id = "theme_1_sante"
    composeRule.onNodeWithTag("exercises_screen_list")
      .performScrollToNode(hasTestTag("theme_example_$id"))
    composeRule.onNodeWithTag("theme_example_$id").assertIsDisplayed()
    composeRule.onNodeWithTag("theme_example_${id}_house_1").assertExists()
    composeRule.onNodeWithTag("theme_example_${id}_house_16").assertExists()
  }
}
