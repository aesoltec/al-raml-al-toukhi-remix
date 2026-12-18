package com.example.geomancy

/**
 * Catalogue des cours de géomancie (Ilm al-Raml),
 * commençant obligatoirement par Cheikh ʿAbd al-Fattāḥ al-Sayyid al-Ṭūkhī
 * (Bulūgh al-Amal & Manbaʿ Uṣūl al-Raml).
 */
object GeomancyCoursesCatalog {

  val allBooks: List<CourseBook> =
    listOf(
      toukhiCourseBook,
      toukhiManbaCourseBook,
      bahriCourseBook,
      qawlCourseBook,
      hawiCourseBook,
      ms2380CourseBook,
      ms2405CourseBook,
      foundationsCourseBook,
      comparativeDoctrinesCourseBook,
      salernusCourseBook,
      aideGeomancieCourseBook,
      kassiboCourseBook,
      jansenCourseBook,
      hebertCourseBook,
      shaklasTaskinsCourseBook,
      sakiraChaquilatCourseBook,
      meadeLayneCourseBook,
    )

  val totalModulesCount: Int
    get() = allBooks.sumOf { it.modules.size }

  /**
   * Domaine(s) doctrinal(aux) de chaque cours : consultation, taskîna, shacla,
   * interprétation, ḍamīr, figures, maisons, rituel, arithmétique, histoire.
   */
  val bookDomains: Map<String, List<CourseDomain>> =
    mapOf(
      "book_1_toukhi" to
        listOf(
          CourseDomain.FIGURES, CourseDomain.HOUSES, CourseDomain.INTERPRETATION,
          CourseDomain.DAMIR, CourseDomain.TASKINA, CourseDomain.CONSULTATION,
        ),
      "book_2_toukhi_manba" to
        listOf(
          CourseDomain.FIGURES, CourseDomain.HOUSES, CourseDomain.INTERPRETATION,
          CourseDomain.DAMIR, CourseDomain.TASKINA, CourseDomain.ARITHMETIC,
        ),
      "book_2_bahri" to
        listOf(CourseDomain.TASKINA, CourseDomain.FIGURES, CourseDomain.ARITHMETIC),
      "book_3_qawl" to
        listOf(CourseDomain.INTERPRETATION, CourseDomain.HOUSES, CourseDomain.FIGURES),
      "book_4_hawi" to
        listOf(CourseDomain.INTERPRETATION, CourseDomain.CONSULTATION, CourseDomain.HOUSES),
      "book_5_ms2380" to
        listOf(CourseDomain.FIGURES, CourseDomain.INTERPRETATION),
      "book_6_ms2405" to
        listOf(CourseDomain.FIGURES, CourseDomain.HOUSES),
      "book_8_foundations" to
        listOf(
          CourseDomain.FIGURES, CourseDomain.HOUSES, CourseDomain.INTERPRETATION,
          CourseDomain.DAMIR, CourseDomain.TASKINA, CourseDomain.CONSULTATION,
          CourseDomain.ARITHMETIC,
        ),
      "book_9_doctrines_comparees" to
        listOf(CourseDomain.TASKINA, CourseDomain.ARITHMETIC, CourseDomain.FIGURES),
      "book_10_salernus" to
        listOf(CourseDomain.FIGURES, CourseDomain.HOUSES, CourseDomain.INTERPRETATION, CourseDomain.CONSULTATION),
      "book_11_aide" to
        listOf(CourseDomain.CONSULTATION, CourseDomain.INTERPRETATION, CourseDomain.HOUSES, CourseDomain.DAMIR, CourseDomain.FIGURES),
      "book_12_ouest_africaine" to
        listOf(CourseDomain.HISTORY, CourseDomain.HOUSES, CourseDomain.FIGURES, CourseDomain.RITUAL),
      "book_13_etudes_africaines" to
        listOf(CourseDomain.ARITHMETIC, CourseDomain.RITUAL, CourseDomain.FIGURES, CourseDomain.HISTORY),
      "book_14_analyse_structurale" to
        listOf(CourseDomain.FIGURES, CourseDomain.HOUSES, CourseDomain.INTERPRETATION, CourseDomain.HISTORY),
      "book_15_shaklas_taskins" to
        listOf(CourseDomain.SHAKLA, CourseDomain.TASKINA, CourseDomain.DAMIR, CourseDomain.ARITHMETIC, CourseDomain.INTERPRETATION),
      "book_16_sakira" to
        listOf(CourseDomain.CONSULTATION, CourseDomain.HOUSES, CourseDomain.TASKINA, CourseDomain.FIGURES, CourseDomain.INTERPRETATION),
      "book_17_meade_layne" to
        listOf(CourseDomain.CONSULTATION, CourseDomain.FIGURES, CourseDomain.HOUSES, CourseDomain.INTERPRETATION, CourseDomain.RITUAL),
    )

  fun domainsFor(bookId: String): List<CourseDomain> = bookDomains[bookId].orEmpty()

  fun booksForDomain(domain: CourseDomain): List<CourseBook> =
    allBooks.filter { domainsFor(it.id).contains(domain) }

  fun findBook(bookId: String): CourseBook? = allBooks.firstOrNull { it.id == bookId }

  fun findModule(moduleId: String): Pair<CourseBook, CourseModule>? {
    for (book in allBooks) {
      val module = book.modules.firstOrNull { it.id == moduleId }
      if (module != null) return book to module
    }
    return null
  }
}
