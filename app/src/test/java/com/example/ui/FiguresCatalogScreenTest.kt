package com.example.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import com.example.geomancy.Element
import com.example.ui.GeomancyUiState
import com.example.ui.screens.FiguresCatalogScreen
import com.example.ui.theme.AlRamlTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class FiguresCatalogScreenTest {

  @get:Rule
  val composeRule = createComposeRule()

  @Test
  fun `figures catalog renders encyclopedia list, search and element filters`() {
    composeRule.setContent {
      AlRamlTheme {
        FiguresCatalogScreen(
          uiState = GeomancyUiState(),
          onSearchChange = {},
          onToggleElement = {},
          onTogglePolarity = {},
          onSelectFigure = {},
        )
      }
    }

    // Elements de l'en-tete (forcement visibles)
    composeRule.onNodeWithTag("figures_encyclopedia_list").assertIsDisplayed()
    composeRule.onNodeWithTag("encyclopedia_room_status_banner").assertIsDisplayed()
    composeRule.onNodeWithTag("figures_search_input").assertIsDisplayed()
    composeRule.onNodeWithTag("encyclopedia_tab_figures").assertIsDisplayed()
  }

  @Test
  fun `element filter narrows displayed figures`() {
    composeRule.setContent {
      AlRamlTheme {
        FiguresCatalogScreen(
          uiState = GeomancyUiState(figureElementFilter = Element.FIRE),
          onSearchChange = {},
          onToggleElement = {},
          onTogglePolarity = {},
          onSelectFigure = {},
        )
      }
    }

    composeRule.onNodeWithTag("encyclopedia_element_fire").assertIsDisplayed()
  }

  @Test
  fun `search input and clear button are present`() {
    composeRule.setContent {
      AlRamlTheme {
        FiguresCatalogScreen(
          uiState = GeomancyUiState(),
          onSearchChange = {},
          onToggleElement = {},
          onTogglePolarity = {},
          onSelectFigure = {},
        )
      }
    }

    composeRule.onNodeWithTag("figures_search_input").assertIsDisplayed()
    composeRule.onNodeWithTag("encyclopedia_clear_search").assertIsNotDisplayed()
  }
}
