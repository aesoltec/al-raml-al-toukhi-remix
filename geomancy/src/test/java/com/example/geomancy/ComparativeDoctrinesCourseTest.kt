package com.example.geomancy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Vérifie que le cours comparatif expose fidèlement toutes les doctrines du corpus. */
class ComparativeDoctrinesCourseTest {

  private val book: CourseBook
    get() = GeomancyCoursesCatalog.findBook("book_9_doctrines_comparees")!!

  @Test
  fun `comparative book is registered with six source based modules`() {
    assertNotNull(book)
    assertEquals(6, book.modules.size)
    assertTrue(book.modules.all { it.detailedLessons.isNotEmpty() })
    assertTrue(book.modules.all { it.classicalRules.isNotEmpty() })
    assertTrue(book.modules.all { it.featuredFigures.isNotEmpty() })
  }

  @Test
  fun `fulk module contains the nine confirmed grids and both calculations`() {
    val lessons = book.modules.first { it.id == "m9_1_al_fulk_taskins" }.detailedLessons
    val grids = lessons.first { it.lessonRef == "9.1.1" }.keyFormulaOrTable
    listOf("BAZDAA", "ABDAAH", "TABIIA", "MIZAJ", "ABJAD", "ALURUF", "SUKNA", "DAIRA", "ADHDAD")
      .forEach { taskin -> assertTrue("Grille $taskin absente", "$taskin :" in grids) }
    val calc = lessons.first { it.lessonRef == "9.1.2" }.keyFormulaOrTable
    assertEquals(16, calc.lines().size)
    assertTrue("2 + 7 + 8" in calc)
    assertTrue("1 + 2 + 4 + 8" in calc)
  }

  @Test
  fun `qawl and contradictions modules list the divergent figures`() {
    val motions = book.modules.first { it.id == "m9_2_al_qawl_motions" }
    val table = motions.detailedLessons.first { it.lessonRef == "9.2.1" }.keyFormulaOrTable
    FigureMotion.entries.forEach { assertTrue(table.contains(it.label)) }
    val divergence = motions.detailedLessons.first { it.lessonRef == "9.2.2" }.keyFormulaOrTable
    assertTrue("1222" in divergence)
    assertTrue("Encyclopédie" in divergence)
  }

  @Test
  fun `fixed figures module keeps both attestations`() {
    val fixed = book.modules.first { it.id == "m9_3_figures_fixes" }
    val table = fixed.detailedLessons.first().keyFormulaOrTable
    listOf("2222", "1221", "2112", "1111").forEach { code -> assertTrue("$code absent", code in table) }
    assertTrue(fixed.classicalRules.any { "Al-Qawl" in it })
  }

  @Test
  fun `element module exposes the three side by side doctrines`() {
    val table = book.modules.first { it.id == "m9_4_elements_doctrines" }
      .detailedLessons.first().keyFormulaOrTable
    assertEquals(16, table.lines().size)
    assertTrue("rangs1+2" in table)
    assertTrue("extrémités" in table)
    assertTrue("encyclopédie" in table)
  }
}
