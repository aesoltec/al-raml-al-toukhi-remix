package com.example.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.geomancy.GeomanticFigureEncyclopedia
import com.example.ui.screens.EncyclopediaScreen
import com.example.ui.theme.AlRamlTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class EncyclopediaScreenTest {

  @get:Rule
  val composeRule = createComposeRule()

  @Test
  fun `encyclopedia screen renders header and first figure entries`() {
    composeRule.setContent {
      AlRamlTheme {
        EncyclopediaScreen()
      }
    }

    // Elements de l'en-tete (forcement visibles)
    composeRule.onNodeWithText("Encyclopedie Geomantique", substring = true).assertIsDisplayed()
    composeRule.onNodeWithText("Rechercher par nom, code, element...", substring = true).assertIsDisplayed()

    // La premiere figure (Adama) est dans le viewport initial
    val first = GeomanticFigureEncyclopedia.entries.first()
    composeRule.onNodeWithText(first.code, substring = true).assertIsDisplayed()
    composeRule.onNodeWithText(first.transliteration, substring = true).assertIsDisplayed()
    composeRule.onNodeWithText(first.simpleExplanation, substring = true).assertIsDisplayed()
    composeRule.onNodeWithText(first.visualRepresentation, substring = true).assertIsDisplayed()
  }

  @Test
  fun `encyclopedia contains 16 figures`() {
    assertEquals(16, GeomanticFigureEncyclopedia.entries.size)
  }
}
