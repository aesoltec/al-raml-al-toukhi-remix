package com.example.geomancy

import org.junit.Assert.assertEquals
import org.junit.Test

/** Vérifie que les thèmes d'application sont complets (16 maisons). */
class ThemeExamplesTest {

  @Test
  fun `every theme example exposes sixteen resolved figures`() {
    ThemeExamplesData.getAllExamples().forEach { example ->
      val figures = ThemeExamplesData.figuresFor(example)
      assertEquals("${example.id} : 16 figures", 16, figures.size)
      assertEquals(example.judge, figures[14].code)
      assertEquals(example.sentence, figures[15].code)
    }
  }
}
