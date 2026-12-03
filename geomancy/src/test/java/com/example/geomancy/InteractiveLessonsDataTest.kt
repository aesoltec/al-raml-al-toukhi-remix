package com.example.geomancy

import org.junit.Assert.assertFalse
import org.junit.Test

/** Les textes pédagogiques ne doivent jamais contenir d'UTF-8 doublement encodé. */
class InteractiveLessonsDataTest {

  @Test
  fun `lesson texts contain no double encoded utf8 mojibake`() {
    val markers = listOf("Ã©", "Ã¨", "Ã§", "Ã€", "â€", "â€™", "Ù†", "Ø§", "Ã´", "Ã”")
    InteractiveLessonsData.getAllLessons().forEach { lesson ->
      val texts = listOf(lesson.title, lesson.arabicTitle, lesson.content) +
        lesson.examples + lesson.exercises + lesson.visualAids
      texts.forEach { text ->
        markers.forEach { marker ->
          assertFalse("${lesson.id} contient $marker : ${text.take(80)}", text.contains(marker))
        }
      }
    }
  }

  @Test
  fun `first lesson uses proper accents and arabic script`() {
    val first = InteractiveLessonsData.getAllLessons().first()
    assertFalse(first.content.contains("gÃ©omancie"))
    assert(first.content.contains("géomancie"))
    assert(first.arabicTitle.contains("أساس"))
    assert(first.visualAids.any { it.startsWith("1121 = • • •• •") })
  }
}
