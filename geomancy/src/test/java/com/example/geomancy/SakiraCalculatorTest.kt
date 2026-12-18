package com.example.geomancy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Vérifie la sakira : dix maisons éligibles, trois groupes canoniques et déterminisme. */
class SakiraCalculatorTest {

  private fun reading(): TakhtReading =
    AlTourabGeomancyEngine.castFromDotCounts(
      sixteenCounts = listOf(1, 2, 2, 2, 2, 1, 2, 1, 2, 2, 1, 1, 1, 1, 1, 1),
    )

  @Test
  fun `sakira keeps the ten eligible houses and the three canonical groups`() {
    assertEquals(listOf(1, 3, 7, 8, 9, 10, 11, 12, 14, 15), SakiraCalculator.SAKIRA_HOUSES)
    assertEquals(listOf(11, 15, 3, 7), SakiraCalculator.GROUP_1)
    assertEquals(listOf(1, 12, 8, 9), SakiraCalculator.GROUP_2)
    assertEquals(listOf(8, 10, 12, 14), SakiraCalculator.GROUP_3)
    assertEquals(3, SakiraCalculator.ALL_GROUPS.size)
  }

  @Test
  fun `calculation yields a speaking sign, a foroba group and two secret groups`() {
    val calc = SakiraCalculator.calculate(reading())
    assertNotNull(calc.speakingSign)
    assertNotNull(calc.dominantElement)
    assertNotNull(calc.forobaResult)
    assertEquals(listOf(11, 15, 3, 7), calc.forobaResult?.houses)
    assertEquals(2, calc.secretResults.size)
    assertTrue(calc.secretResults.all { it.isSecret })
    assertEquals(SakiraCalculator.SakiraType.FOROBA, calc.forobaResult?.sakiraType)
    assertTrue(calc.secretResults.all { it.sakiraType == SakiraCalculator.SakiraType.SECRETE })
    assertEquals(3, calc.mediumResults.size)
  }

  @Test
  fun `speaking sign is deterministic for the same reading`() {
    val first = SakiraCalculator.calculate(reading())
    val second = SakiraCalculator.calculate(reading())
    assertEquals(first.speakingSign?.id, second.speakingSign?.id)
    assertEquals(first.dominantElement, second.dominantElement)
  }

  @Test
  fun `interpretation prints houses separated by a middle dot`() {
    val calc = SakiraCalculator.calculate(reading())
    val text = SakiraCalculator.interpret(requireNotNull(calc.forobaResult))
    assertTrue(text, text.contains("M11 · M15 · M3 · M7"))
    assertTrue(text, text.contains("signe qui parle"))
  }
}
