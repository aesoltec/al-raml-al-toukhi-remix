package com.example.geomancy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Vérifie que toutes les doctrines sont conservées, même lorsqu'elles se contredisent. */
class GeomancyDoctrinesTest {

  @Test
  fun `all doctrines resolve for every one of the sixteen figures`() {
    DoctrineId.entries.forEach { doctrine ->
      assertEquals("Doctrine $doctrine", 16, AlTourabFigures.all.size)
      AlTourabFigures.all.forEach { figure ->
        assertTrue(GeomancyDoctrines.elementFor(figure, doctrine) is Element)
        assertTrue(GeomancyDoctrines.motionFor(figure, doctrine) is FigureMotion)
      }
    }
  }

  @Test
  fun `palindrome doctrine fixes exactly the four symmetric figures`() {
    val fixed = AlTourabFigures.all.filter {
      GeomancyDoctrines.motionFor(it, DoctrineId.MOTION_PALINDROME) == FigureMotion.FIXED
    }.map { it.code }.toSet()
    assertEquals(setOf("1221", "2112", "1111", "2222"), fixed)
  }

  @Test
  fun `al fulk last four figures of the huruf taskin are the fixed ones`() {
    val lastFour = AlTourabTaskins.allFiguresFor(TaskinType.ALURUF).takeLast(4)
      .map { AlTourabFigures.findById(it).code }.toSet()
    assertEquals(setOf("2222", "1221", "2112", "1111"), lastFour)
    assertEquals('A', GeomancyDoctrines.find(DoctrineId.MOTION_PALINDROME).reliability)
  }

  @Test
  fun `al qawl extremes doctrine matches the four figure table`() {
    fun group(motion: FigureMotion) = AlTourabFigures.all.filter {
      GeomancyDoctrines.motionFor(it, DoctrineId.MOTION_EXTREMES) == motion
    }.map { it.code }.toSet()
    assertEquals(setOf("1222", "1122", "1212", "1112"), group(FigureMotion.EXITING))
    assertEquals(setOf("2211", "2111", "2221", "2121"), group(FigureMotion.ENTERING))
    assertEquals(setOf("1211", "1111", "1221", "1121"), group(FigureMotion.MOBILE))
    assertEquals(setOf("2122", "2212", "2112", "2222"), group(FigureMotion.FIXED))
  }

  @Test
  fun `contradictions between doctrines are preserved`() {
    val adama = AlTourabFigures.all.first { it.code == "1222" }
    assertNotEquals(
      GeomancyDoctrines.elementFor(adama, DoctrineId.ELEMENT_FIRST_TWO),
      GeomancyDoctrines.elementFor(adama, DoctrineId.ENCYCLOPEDIA_ELEMENT),
    )
    assertNotEquals(
      GeomancyDoctrines.motionFor(adama, DoctrineId.MOTION_EXTREMES),
      GeomancyDoctrines.motionFor(adama, DoctrineId.ENCYCLOPEDIA_MOTION),
    )
  }

  @Test
  fun `default doctrine is the most cited one according to corpus counting`() {
    assertEquals(4, GeomancyDoctrines.find(DoctrineId.ELEMENT_FIRST_TWO).corpusBookCount)
    assertEquals(2, GeomancyDoctrines.find(DoctrineId.MOTION_EXTREMES).corpusBookCount)
    assertEquals(0, GeomancyDoctrines.find(DoctrineId.ELEMENT_EXTREMES).corpusBookCount)
    assertEquals(DoctrineId.ELEMENT_FIRST_TWO, GeomancyDoctrines.defaultElementDoctrine.id)
    assertEquals(DoctrineId.MOTION_EXTREMES, GeomancyDoctrines.defaultMotionDoctrine.id)
  }
}
