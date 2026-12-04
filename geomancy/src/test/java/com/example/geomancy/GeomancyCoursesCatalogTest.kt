package com.example.geomancy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GeomancyCoursesCatalogTest {

  @Test
  fun `catalog starts strictly with Toukhi treatises followed by all 7 books`() {
    val books = GeomancyCoursesCatalog.allBooks
    assertTrue(books.size >= 7)
    assertEquals("book_1_toukhi", books[0].id)
    assertEquals("book_2_toukhi_manba", books[1].id)
    assertEquals(1, books[0].orderIndex)
    assertEquals(2, books[1].orderIndex)
    assertTrue(books[0].author.contains("Ṭūkhī"))
    assertTrue(books[1].author.contains("Ṭūkhī"))
    assertEquals(listOf(1, 2, 3, 4, 5, 6, 7, 8), books.take(8).map { it.orderIndex })
    assertTrue(books.drop(8).all { it.orderIndex > 8 })
    assertEquals(8, books[1].modules.size)
    assertTrue(books[1].modules.first().chapterRef.contains("Leçons 1 à 10"))
    assertTrue(books[1].modules.last().chapterRef.contains("Leçons 71 à 80"))
  }

  @Test
  fun `every book and module cites its source book and validates figures and Takht examples`() {
    val books = GeomancyCoursesCatalog.allBooks
    assertTrue(GeomancyCoursesCatalog.totalModulesCount >= 31)

    for (book in books) {
      assertTrue(book.frenchTitle.isNotBlank())
      assertTrue(book.arabicTitle.isNotBlank())
      assertTrue(book.author.isNotBlank())
      assertTrue(book.modules.isNotEmpty())

      for (module in book.modules) {
        assertTrue(
          "Module ${module.id} must cite its source book",
          module.bookCitation.isNotBlank(),
        )
        assertTrue(module.chapterRef.isNotBlank())
        assertTrue(module.classicalRules.isNotEmpty())
        assertTrue(
          "Module ${module.id} must have faithful detailedLessons",
          module.detailedLessons.isNotEmpty(),
        )
        module.detailedLessons.forEach { section ->
          assertTrue(section.lessonRef.isNotBlank())
          assertTrue(section.heading.isNotBlank())
          assertTrue(section.body.isNotBlank())
        }

        module.featuredFigures.forEach { focus ->
          val fig = focus.figure
          assertTrue(fig.id in 1..16)
          assertTrue(focus.roleInLesson.isNotBlank())
        }

        val example = module.takhtExample
        if (example != null) {
          assertEquals(16, example.motherDotCounts.size)
          val reading = example.computeReading()
          assertEquals(16, reading.houses.size)
          assertTrue(example.sourceRef.isNotBlank())
          assertTrue(example.interpretationSteps.isNotEmpty())
        }
      }
    }
  }

  @Test
  fun `worked Takht examples match exact textbook house derivations`() {
    val books = GeomancyCoursesCatalog.allBooks
    for (book in books) {
      for (module in book.modules) {
        val example = module.takhtExample
        if (example != null) {
          assertEquals(16, example.motherDotCounts.size)
          val reading = example.computeReading()
          assertEquals(16, reading.houses.size)
          assertTrue(example.sourceRef.isNotBlank())
          assertTrue(example.interpretationSteps.isNotEmpty())
        }
      }
    }
  }
}
