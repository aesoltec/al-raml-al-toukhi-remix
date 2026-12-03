package com.example.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.hasTestTag
import com.example.ui.screens.InteractiveLessonsScreen
import com.example.ui.theme.AlRamlTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class InteractiveLessonsScreenTest {

  @get:Rule
  val composeRule = createComposeRule()

  @Test
  fun `expanded lesson renders examples and exercises with their text`() {
    composeRule.setContent {
      AlRamlTheme {
        InteractiveLessonsScreen()
      }
    }

    val card = "interactive_lesson_lesson_1_fondements"
    composeRule.onNodeWithTag("interactive_lessons_list")
      .performScrollToNode(hasTestTag(card))
    composeRule.onNodeWithTag(card).performClick()
    composeRule.waitForIdle()

    composeRule.onNodeWithText("Exemple : la figure Djanfa Almamy", substring = true)
      .assertIsDisplayed()
    composeRule.onNodeWithText("Trace à la main les 4 lignes", substring = true)
      .assertIsDisplayed()
    composeRule.onNodeWithText("géomancie (Ilm al-Raml)", substring = true)
      .assertIsDisplayed()
  }
}
