package com.example.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import com.example.ui.GeomancyUiState
import com.example.ui.screens.CastScreen
import com.example.ui.theme.AlRamlTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class CastScreenTest {

  @get:Rule
  val composeRule = createComposeRule()

  @Test
  fun castScreen_displaysMainElements() {
    composeRule.setContent {
      AlRamlTheme {
        CastScreen(
          uiState = GeomancyUiState(),
          onSelectDomain = {},
          onQuestionChange = {},
          onSelectPlanetHour = {},
          onSelectCastingMode = {},
          onStrikeSand = { _, _ -> },
          onAdvanceLine = {},
          onSelectSandLine = {},
          onAutoCompleteSand = {},
          onResetSand = {},
          onToggleMotherRank = { _, _ -> },
          onSetMotherFigure = { _, _ -> },
          onErectTakht = {},
          onSpontaneousCast = {},
        )
      }
    }

    composeRule.onNodeWithTag("cast_screen_list").assertIsDisplayed()
    composeRule.onNodeWithTag("cast_screen_list")
      .performScrollToNode(hasTestTag("question_input"))
    composeRule.onNodeWithTag("question_input").assertIsDisplayed()
  }

  @Test
  fun castScreen_hasNavigationElements() {
    composeRule.setContent {
      AlRamlTheme {
        CastScreen(
          uiState = GeomancyUiState(),
          onSelectDomain = {},
          onQuestionChange = {},
          onSelectPlanetHour = {},
          onSelectCastingMode = {},
          onStrikeSand = { _, _ -> },
          onAdvanceLine = {},
          onSelectSandLine = {},
          onAutoCompleteSand = {},
          onResetSand = {},
          onToggleMotherRank = { _, _ -> },
          onSetMotherFigure = { _, _ -> },
          onErectTakht = {},
          onSpontaneousCast = {},
        )
      }
    }

    fun scrollToTag(tag: String) {
      composeRule.onNodeWithTag("cast_screen_list")
        .performScrollToNode(androidx.compose.ui.test.hasTestTag(tag))
      composeRule.onNodeWithTag(tag).performScrollTo().assertIsDisplayed()
    }

    scrollToTag("domain_chip_general")
    scrollToTag("planet_chip_sun")
    scrollToTag("mode_strike_sand_btn")
    scrollToTag("mode_direct_mothers_btn")
    scrollToTag("spontaneous_cast_button")
    scrollToTag("erect_takht_button")
  }
}
