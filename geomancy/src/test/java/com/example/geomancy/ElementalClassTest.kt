package com.example.geomancy

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Classement des figures par les deux premiers rangs :
 * 11 = Feu, 12 = Air, 21 = Eau, 22 = Terre (taskīn al-Ṭabīʿa / Sakzaj).
 */
class ElementalClassTest {

  @Test
  fun `elemental class is derived from the first two ranks`() {
    AlTourabFigures.all.forEach { figure ->
      val expected =
        when (figure.code.take(2)) {
          "11" -> Element.FIRE
          "12" -> Element.AIR
          "21" -> Element.WATER
          "22" -> Element.EARTH
          else -> error("Code de figure inattendu : ${figure.code}")
        }
      assertEquals("${figure.code} (${figure.westAfricanName})", expected, figure.elementalClass)
    }
  }

  @Test
  fun `bazdah grid cycles fire air water earth four times`() {
    val expected = (1..4).flatMap {
      listOf(Element.FIRE, Element.AIR, Element.WATER, Element.EARTH)
    }
    val actual = (1..16).map { AlTourabTaskins.restElementalClassFor(it, TaskinType.BAZDAA) }
    assertEquals(expected, actual)
  }

  @Test
  fun `rest elemental class matches the resting figure of each house`() {
    listOf(
      TaskinType.ABJAD,
      TaskinType.ABDAAH,
      TaskinType.TABIIA,
      TaskinType.SUKNA,
      TaskinType.BAZDAA,
    ).forEach { taskin ->
      for (house in 1..16) {
        val figure = AlTourabFigures.findById(AlTourabTaskins.figureFor(house, taskin))
        assertEquals(
          "$taskin M$house",
          figure.elementalClass,
          AlTourabTaskins.restElementalClassFor(house, taskin),
        )
      }
    }
  }
}
