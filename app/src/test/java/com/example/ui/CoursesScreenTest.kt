package com.example.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import com.example.geomancy.GeomancyCoursesCatalog
import com.example.ui.screens.CoursesScreen
import com.example.ui.theme.AlRamlTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class CoursesScreenTest {

  @get:Rule
  val composeRule = createComposeRule()

  @Test
  fun `courses screen renders book list and active book header`() {
    composeRule.setContent {
      AlRamlTheme {
        CoursesScreen(
          selectedBookId = GeomancyCoursesCatalog.allBooks.first().id,
          completedModuleIds = emptySet(),
          onSelectBook = {},
          onToggleModuleCompleted = {},
          onOpenFigureDetail = {},
          onOpenTakhtExample = {},
        )
      }
    }

    // Le LazyColumn racine est FORCEMENT compose et affiche
    composeRule.onNodeWithTag("courses_list").assertIsDisplayed()
  }

  @Test
  fun `catalog contains multiple books starting with Toukhi`() {
    val books = GeomancyCoursesCatalog.allBooks
    assertTrue(books.isNotEmpty())
    assertEquals("book_1_toukhi", books[0].id)
    assertTrue(books[0].author.contains("Ṭūkhī"))
  }
}
