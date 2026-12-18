package com.example.geomancy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Vérifie que chaque cours est étiqueté par domaine et que la carte reste cohérente. */
class CourseDomainTest {

  @Test
  fun `every catalog book has at least one domain`() {
    GeomancyCoursesCatalog.allBooks.forEach { book ->
      assertTrue(
        "${book.id} doit avoir au moins un domaine",
        GeomancyCoursesCatalog.domainsFor(book.id).isNotEmpty(),
      )
    }
  }

  @Test
  fun `domains map has no unknown book id`() {
    val ids = GeomancyCoursesCatalog.allBooks.map { it.id }.toSet()
    GeomancyCoursesCatalog.bookDomains.keys.forEach { key ->
      assertTrue("bookDomains contient un id inconnu : $key", key in ids)
    }
  }

  @Test
  fun `books for a domain all declare that domain`() {
    CourseDomain.entries.forEach { domain ->
      val books = GeomancyCoursesCatalog.booksForDomain(domain)
      assertTrue(
        "$domain : liste incohérente",
        books.all { GeomancyCoursesCatalog.domainsFor(it.id).contains(domain) },
      )
    }
    assertTrue(GeomancyCoursesCatalog.booksForDomain(CourseDomain.TASKINA).isNotEmpty())
    assertTrue(GeomancyCoursesCatalog.booksForDomain(CourseDomain.INTERPRETATION).isNotEmpty())
  }

  @Test
  fun `domains carry french and arabic labels`() {
    CourseDomain.entries.forEach { domain ->
      assertTrue(domain.label.isNotBlank())
      assertTrue(domain.arabicLabel.isNotBlank())
    }
    assertEquals("Consultation", CourseDomain.CONSULTATION.label)
  }
}
