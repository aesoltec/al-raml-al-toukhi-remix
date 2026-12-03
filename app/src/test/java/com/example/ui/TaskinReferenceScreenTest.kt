package com.example.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performScrollToNode
import com.example.ui.screens.TaskinReferenceScreen
import com.example.ui.theme.AlRamlTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class TaskinReferenceScreenTest {

  @get:Rule
  val composeRule = createComposeRule()

  @Test
  fun `reference screen lists confirmed and unconfirmed grids with their houses`() {
    composeRule.setContent {
      AlRamlTheme {
        TaskinReferenceScreen(onOpenFigureDetail = {})
      }
    }

    composeRule.onNodeWithTag("taskin_reference_list").assertIsDisplayed()

    listOf("ABJAD", "ABDAAH", "TUSI", "HADBAA").forEach { name ->
      composeRule.onNodeWithTag("taskin_reference_list")
        .performScrollToNode(hasTestTag("taskin_reference_card_$name"))
      composeRule.onNodeWithTag("taskin_reference_card_$name").assertIsDisplayed()
      composeRule.onNodeWithTag("taskin_ref_${name}_house_1").assertExists()
      composeRule.onNodeWithTag("taskin_ref_${name}_house_16").assertExists()
    }

    // Même non sélectionnable, AYQAGH reste documenté avec sa grille invalide.
    composeRule.onNodeWithTag("taskin_reference_list")
      .performScrollToNode(hasTestTag("taskin_reference_card_AYQAGH"))
    composeRule.onNodeWithTag("taskin_reference_card_AYQAGH").assertIsDisplayed()
  }
}
