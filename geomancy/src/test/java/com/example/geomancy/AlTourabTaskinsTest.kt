package com.example.geomancy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Vérifie les grilles de taskīn relevées dans « Al-Fulk al-Mashḥūn ».
 * Chaque grille [A] doit être une permutation des 16 figures (1..16).
 */
class AlTourabTaskinsTest {

  private val confirmed = listOf(
    TaskinType.ABDAAH,
    TaskinType.ALURUF,
    TaskinType.ABJAD,
    TaskinType.BAZDAA,
    TaskinType.TABIIA,
    TaskinType.MIZAJ,
    TaskinType.SUKNA,
    TaskinType.DAIRA,
    TaskinType.ADHDAD,
  )

  @Test
  fun `confirmed taskin grids contain all sixteen figures exactly once`() {
    confirmed.forEach { taskin ->
      val grid = AlTourabTaskins.allFiguresFor(taskin)
      assertEquals("Grille $taskin : 16 maisons", 16, grid.size)
      assertEquals("Grille $taskin : permutation de 1..16", (1..16).toList(), grid.sorted())
      assertEquals('A', AlTourabTaskins.references.getValue(taskin).reliability)
    }
  }

  @Test
  fun `all taskin types have a sixteen house grid and a reference`() {
    TaskinType.entries.forEach { taskin ->
      assertEquals("Grille $taskin", 16, AlTourabTaskins.allFiguresFor(taskin).size)
      assertTrue("Référence $taskin absente", AlTourabTaskins.references.containsKey(taskin))
    }
  }

  @Test
  fun `abjad grid matches the manuscript mnemonic order`() {
    assertEquals(
      listOf(1, 8, 9, 7, 15, 5, 14, 13, 12, 16, 10, 3, 6, 2, 11, 4),
      AlTourabTaskins.allFiguresFor(TaskinType.ABJAD),
    )
  }

  @Test
  fun `abda grid is shared with khalaf al barbari alias`() {
    assertEquals(
      AlTourabTaskins.allFiguresFor(TaskinType.ABDAAH),
      AlTourabTaskins.allFiguresFor(TaskinType.KHALAFBARBAR),
    )
  }

  @Test
  fun `rest theme exposes the sixteen figures in their rest houses`() {
    confirmed.forEach { taskin ->
      val theme = AlTourabTaskins.restTheme(taskin)
      assertEquals("Thème au repos $taskin : 16 maisons", 16, theme.size)
      theme.forEachIndexed { index, rest ->
        assertEquals(index + 1, rest.houseNumber)
        assertEquals(AlTourabTaskins.figureFor(index + 1, taskin), rest.figure.id)
      }
      assertEquals(
        "Le thème au repos contient toutes les figures",
        (1..16).toList(),
        theme.map { it.figure.id }.sorted(),
      )
    }
  }

  @Test
  fun `rest element of each house matches the resting figure element`() {
    confirmed.forEach { taskin ->
      for (house in 1..16) {
        assertEquals(
          AlTourabFigures.findById(AlTourabTaskins.figureFor(house, taskin)).dominantElement,
          AlTourabTaskins.restElementFor(house, taskin),
        )
      }
    }
  }

  @Test
  fun `rest house and figure at rest stay consistent across every taskin`() {
    TaskinType.entries.filterNot { it == TaskinType.AYQAGH }.forEach { taskin ->
      for (house in 1..16) {
        val figure = AlTourabTaskins.figureFor(house, taskin)
        assertEquals(house, AlTourabTaskins.restHouseFor(figure, taskin))
        assertTrue(AlTourabTaskins.isFigureAtRest(figure, house, taskin))
      }
    }
  }

  @Test
  fun `ayqagh invalid manuscript grid is documented and not selectable`() {
    val reference = AlTourabTaskins.references.getValue(TaskinType.AYQAGH)
    assertEquals('C', reference.reliability)
    assertTrue(reference.note.contains("النقي الخد"))
    assertTrue(reference.note.contains("Grille invalide"))
    assertTrue(TaskinType.AYQAGH !in AlTourabHouses.allTaskinTypes)
  }

  @Test
  fun `unconfirmed taskin grids tusi shushtari habashi fifth are documented as C with neutral grid`() {
    val unconfirmed = listOf(TaskinType.TUSI, TaskinType.SHUSHTARI, TaskinType.HABASHI, TaskinType.FIFTH)
    unconfirmed.forEach { taskin ->
      val reference = AlTourabTaskins.references.getValue(taskin)
      assertEquals("$taskin doit etre marque [C]", 'C', reference.reliability)
      assertEquals(
        "Grille $taskin doit etre neutre (1..16)",
        (1..16).toList(),
        AlTourabTaskins.allFiguresFor(taskin),
      )
      assertTrue(
        "$taskin doit mentionner l'absence de source manuscrite",
        reference.note.contains("non disponible") || reference.note.contains("absente"),
      )
      assertTrue("$taskin doit rester disponible avec un avertissement", taskin in AlTourabHouses.allTaskinTypes)
      assertTrue("$taskin ne doit pas etre une grille confirmee", taskin !in AlTourabTaskins.confirmedTypes)
    }
  }
}
