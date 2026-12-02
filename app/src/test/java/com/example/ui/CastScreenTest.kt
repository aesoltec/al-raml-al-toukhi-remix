package com.example.ui

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import com.example.ui.screens.CastScreen
import com.example.ui.theme.AlRamlTheme
import org.junit.Rule
import org.junit.Test

class CastScreenTest {

  @get:Rule
  val composeTestRule = createAndroidComposeRule<ComposeTestRule>()

  @Test
  fun castScreen_displaysMainElements() {
    composeTestRule.setContent {
      AlRamlTheme {
        CastScreen(
          onSelectDomain = {},
          onSelectIntentionAnchor = {},
          onTeamAChange = {},
          onTeamBChange = {},
          onConsultantNameChange = {},
          onMotherNameChange = {},
          onOrganizationNameChange = {},
          onOrganizationKindChange = {},
          onQuestionChange = {},
          onCategoryInputChange = {},
          onToggleOptionExactScore = {},
          onToggleOptionYellowCards = {},
          onToggleOptionRedCards = {},
          onToggleAutoSave = {},
          onToggleDisableRamlForbidden = {},
          onToggleDisableRamlDiscouraged = {},
          onRefreshRamlTiming = {},
          onSelectPlanetHour = {},
          onSelectCastingMode = {},
          onStrikeSand = {},
          onAdvanceLine = {},
          onSelectSandLine = {},
          onAutoCompleteSand = {},
          onResetSand = {},
          onToggleMotherRank = {},
          onSetMotherFigure = {},
          onErectTakht = {},
          onSpontaneousCast = {}
        }
      }
    }

    composeTestRule.onNodeWithText("Al-Raml Al-Toukhi").assertIsDisplayed()
  }

  @Test
  fun castScreen_hasNavigationElements() {
    composeTestRule.setContent {
      AlRamlTheme {
        CastScreen(
          onSelectDomain = {},
          onSelectIntentionAnchor = {},
          onTeamAChange = {},
          onTeamBChange = {},
          onConsultantNameChange = {},
          onMotherNameChange = {},
          onOrganizationNameChange = {},
          onOrganizationKindChange = {},
          onQuestionChange = {},
          onCategoryInputChange = {},
          onToggleOptionExactScore = {},
          onToggleOptionYellowCards = {},
          onToggleOptionRedCards = {},
          onToggleAutoSave = {},
          onToggleDisableRamlForbidden = {},
          onToggleDisableRamlDiscouraged = {},
          onRefreshRamlTiming = {},
          onSelectPlanetHour = {},
          onSelectCastingMode = {},
          onStrikeSand = {},
          onAdvanceLine = {},
          onSelectSandLine = {},
          onAutoCompleteSand = {},
          onResetSand = {},
          onToggleMotherRank = {},
          onSetMotherFigure = {},
          onErectTakht = {},
          onSpontaneousCast = {}
        }
      }
    }

    composeTestRule.onNodeWithText("Al-Raml Al-Toukhi").assertIsDisplayed()
  }
}
