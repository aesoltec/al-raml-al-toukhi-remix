package com.example.geomancy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Vérifie les deux calculs numériques et le tableau comparatif (poids 1-2-4-8 / 2-7-4-8). */
class TaskinWeightingTest {

  @Test
  fun `abda table matches the exact manding reference`() {
    val expectedCodes = listOf(
      "1222", "2122", "1122", "2212", "1212", "2112", "1112", "2221",
      "1221", "2121", "1121", "2211", "1211", "2111", "1111", "2222",
    )
    assertEquals(expectedCodes, TaskinWeighting.abdaTable().map { it.code })
    assertEquals(
      expectedCodes,
      AlTourabTaskins.allFiguresFor(TaskinType.ABDAAH).map { AlTourabFigures.findById(it).code },
    )
  }

  @Test
  fun `bazda table matches the exact manding reference`() {
    val expectedCodes = listOf(
      "1121", "1222", "2111", "2212", "1111", "1212", "2122", "2221",
      "1122", "1221", "2112", "2211", "1112", "1211", "2121", "2222",
    )
    assertEquals(expectedCodes, TaskinWeighting.bazdaTable().map { it.code })
    assertEquals(
      expectedCodes,
      AlTourabTaskins.allFiguresFor(TaskinType.BAZDAA).map { AlTourabFigures.findById(it).code },
    )
  }

  @Test
  fun `calculations follow the weights and the modulo sixteen rule`() {
    assertEquals(1, TaskinWeighting.abdaIndex("1222"))
    assertEquals(16, TaskinWeighting.abdaIndex("2222"))
    assertEquals(1, TaskinWeighting.bazdaIndex("1121")) // 2 + 7 + 8 - 16
    assertEquals(5, TaskinWeighting.bazdaIndex("1111")) // 2 + 7 + 4 + 8 - 16
    assertEquals(16, TaskinWeighting.bazdaIndex("2222"))
    assertEquals("2 + 7 + 8", TaskinWeighting.bazdaTable().first().calculation)
  }

  @Test
  fun `every figure has manding aliases from the comparative tables`() {
    AlTourabFigures.all.forEach { figure ->
      assertTrue("Alias manquants pour ${figure.code}", MandingAliases.forFigure(figure).isNotEmpty())
      assertTrue("${figure.code} absent du registre", figure.code in MandingAliases.allCodes)
    }
    assertEquals(
      listOf("Bayaro", "Bayada", "Djitigui Alba", "Idrissa"),
      MandingAliases.forFigure(AlTourabFigures.all.first { it.code == "2212" }),
    )
  }
}
