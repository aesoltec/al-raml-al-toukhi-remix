package com.example.geomancy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Vérifie la disposition canonique 8 / 4 / 2 / 2 du Takht. */
class TakhtLayoutTest {

  @Test
  fun `rows follow the eight four two two tradition`() {
    assertEquals(
      listOf(
        listOf(8, 7, 6, 5, 4, 3, 2, 1),
        listOf(12, 11, 10, 9),
        listOf(14, 13),
        listOf(15, 16),
      ),
      TakhtLayout.rows,
    )
  }

  @Test
  fun `display order covers every house exactly once`() {
    assertTrue(TakhtLayout.isValid())
    assertEquals((1..16).toList(), TakhtLayout.displayOrder.sorted())
    assertEquals(16, TakhtLayout.displayOrder.toSet().size)
  }
}
