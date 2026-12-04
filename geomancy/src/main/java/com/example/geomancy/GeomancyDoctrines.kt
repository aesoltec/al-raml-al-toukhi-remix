package com.example.geomancy

/**
 * Identifiants des méthodes de classement des figures. Plusieurs méthodes peuvent
 * se contredire : l'application les conserve TOUTES et laisse l'utilisateur choisir.
 */
enum class DoctrineId {
  /** Classe élémentaire par les deux premiers rangs (11/12/21/22). */
  ELEMENT_FIRST_TWO,
  /** Classe élémentaire par les rangs extrêmes (1xx2/1xx1/2xx1/2xx2). */
  ELEMENT_EXTREMES,
  /** Mouvement par les rangs extrêmes (table des quatre figures). */
  MOTION_EXTREMES,
  /** Mouvement par la paire القبض الداخل / القبض الخارج. */
  MOTION_QABD,
  /** Figures « fixes » = figures palindrome (inchangées par renversement). */
  MOTION_PALINDROME,
  /** Élément tel que catalogué dans l'encyclopédie du projet. */
  ENCYCLOPEDIA_ELEMENT,
  /** Mouvement tel que catalogué dans l'encyclopédie du projet. */
  ENCYCLOPEDIA_MOTION,
}

data class Doctrine(
  val id: DoctrineId,
  val name: String,
  val arabicName: String,
  val source: String,
  val reliability: Char,
  val description: String,
  val sourceCount: Int,
  /** Nombre de livres du corpus contenant explicitement cette règle (comptage automatique). */
  val corpusBookCount: Int = 0,
  /** Nombre de pages du corpus contenant cette règle. */
  val corpusPageCount: Int = 0,
)

/**
 * Toutes les doctrines de classement connues du corpus.
 *
 * L'échelle de fiabilité est celle des taskīn : [A] attesté dans un livre du corpus,
 * [B] synthèse ou règle dérivée, [C] non sourcé dans les livres consultés.
 */
object GeomancyDoctrines {

  val all: List<Doctrine> =
    listOf(
      Doctrine(
        id = DoctrineId.ELEMENT_FIRST_TWO,
        name = "Éléments par les deux premiers rangs",
        arabicName = "تسكين الطبيعة / سكذج",
        source = "Al-Fulk al-Mashḥūn pp. 34, 56 (Bazdaḥ) · Manbaʿ Uṣūl al-Raml leçon 25 (Sakzaj) · cours Fondements d'al-Ṭūkhī",
        reliability = 'A',
        description = "11xx = Feu · 12xx = Air · 21xx = Eau · 22xx = Terre.",
        sourceCount = 3,
        corpusBookCount = 4,
        corpusPageCount = 47,
      ),
      Doctrine(
        id = DoctrineId.ELEMENT_EXTREMES,
        name = "Éléments par les rangs extrêmes",
        arabicName = "العناصر بالطرفين",
        source = "Règle signalée par l'utilisateur ; non retrouvée explicitement dans les livres exploités",
        reliability = 'C',
        description = "1xx2 = Feu · 1xx1 = Air · 2xx1 = Eau · 2xx2 = Terre.",
        sourceCount = 0,
        corpusBookCount = 0,
        corpusPageCount = 0,
      ),
      Doctrine(
        id = DoctrineId.MOTION_EXTREMES,
        name = "Mouvement par les rangs extrêmes",
        arabicName = "تسكين الأشكال الأربعة (أدح) / الأضداد",
        source = "Al-Qawl al-Jāmīʿ p. 31 (table أدح) · Al-Fulk al-Mashḥūn p. 51 (الأضداد)",
        reliability = 'A',
        description = "1xx2 = Sortante · 2xx1 = Entrante · 1xx1 = Mobile · 2xx2 = Fixe.",
        sourceCount = 2,
        corpusBookCount = 2,
        corpusPageCount = 28,
      ),
      Doctrine(
        id = DoctrineId.MOTION_QABD,
        name = "Mouvement par la paire al-Qabḍ",
        arabicName = "القبض الداخل والخارج",
        source = "Règle didactique dérivée de القبض الداخل (2121) et القبض الخارج (1212)",
        reliability = 'B',
        description = "21xx = Entrante · 12xx = Sortante · 1xx1 = Mobile · 2xx2 = Fixe.",
        sourceCount = 1,
        corpusBookCount = 1,
        corpusPageCount = 71,
      ),
      Doctrine(
        id = DoctrineId.MOTION_PALINDROME,
        name = "Figures fixes palindrome",
        arabicName = "الأشكال الثوابت الأربعة",
        source = "Al-Fulk al-Mashḥūn, p. 37 imprimée (PDF 39), باب تسكين الحروف : « الأشكال الأربعة الأواخر هي الأشكال الثوابت » — soit م/الجماعة 2222, ن/العقلة 1221, س/الاجتماع 2112, ع/الطريق 1111",
        reliability = 'A',
        description = "Seules les 4 figures inchangées par renversement (1221, 2112, 1111, 2222) sont Fixes ; les autres suivent les rangs extrêmes. Contredit par Al-Qawl pp. 14 et 31, qui classe 1221 et 1111 comme Mobile.",
        sourceCount = 1,
        corpusBookCount = 1,
        corpusPageCount = 3,
      ),
      Doctrine(
        id = DoctrineId.ENCYCLOPEDIA_ELEMENT,
        name = "Éléments de l'encyclopédie",
        arabicName = "عناصر الموسوعة",
        source = "Encyclopédie du projet (GeomanticFigureEncyclopedia / AlTourabFigures)",
        reliability = 'B',
        description = "Élément attribué figure par figure, indépendamment des rangs.",
        sourceCount = 1,
      ),
      Doctrine(
        id = DoctrineId.ENCYCLOPEDIA_MOTION,
        name = "Mouvements de l'encyclopédie",
        arabicName = "حركات الموسوعة",
        source = "Encyclopédie du projet (GeomanticFigure.motion)",
        reliability = 'B',
        description = "Mouvement attribué figure par figure, indépendamment des rangs.",
        sourceCount = 1,
      ),
    )

  /** Doctrine par défaut : la plus citée dans le corpus. */
  val defaultElementDoctrine: Doctrine = all.filter {
    it.id in setOf(
      DoctrineId.ELEMENT_FIRST_TWO,
      DoctrineId.ELEMENT_EXTREMES,
      DoctrineId.ENCYCLOPEDIA_ELEMENT,
    )
  }.maxWith(
    compareBy<Doctrine> { it.corpusBookCount }
      .thenBy { it.corpusPageCount }
      .thenByDescending { it.reliability },
  )

  val defaultMotionDoctrine: Doctrine = all.filter {
    it.id in setOf(
      DoctrineId.MOTION_EXTREMES,
      DoctrineId.MOTION_QABD,
      DoctrineId.MOTION_PALINDROME,
      DoctrineId.ENCYCLOPEDIA_MOTION,
    )
  }.maxWith(
    compareBy<Doctrine> { it.corpusBookCount }
      .thenBy { it.corpusPageCount }
      .thenByDescending { it.reliability },
  )

  fun find(id: DoctrineId): Doctrine = all.first { it.id == id }

  /** Renverse l'ordre des quatre rangs (Feu ↔ Terre, Air ↔ Eau). */
  fun reversedCode(figure: GeomanticFigure): String = figure.code.reversed()

  fun isPalindrome(figure: GeomanticFigure): Boolean = reversedCode(figure) == figure.code

  fun elementFor(figure: GeomanticFigure, doctrine: DoctrineId): Element =
    when (doctrine) {
      DoctrineId.ELEMENT_FIRST_TWO ->
        when (figure.code.take(2)) {
          "11" -> Element.FIRE
          "12" -> Element.AIR
          "21" -> Element.WATER
          "22" -> Element.EARTH
          else -> figure.dominantElement
        }
      DoctrineId.ELEMENT_EXTREMES -> elementByExtremes(figure)
      DoctrineId.ENCYCLOPEDIA_ELEMENT, DoctrineId.MOTION_EXTREMES,
      DoctrineId.MOTION_QABD, DoctrineId.MOTION_PALINDROME, DoctrineId.ENCYCLOPEDIA_MOTION,
      -> figure.dominantElement
    }

  fun motionFor(figure: GeomanticFigure, doctrine: DoctrineId): FigureMotion =
    when (doctrine) {
      DoctrineId.MOTION_EXTREMES -> motionByExtremes(figure)
      DoctrineId.MOTION_QABD -> motionByQabd(figure)
      DoctrineId.MOTION_PALINDROME ->
        if (isPalindrome(figure)) {
          FigureMotion.FIXED
        } else {
          when (figure.code[0].toString() + figure.code[3]) {
            "12" -> FigureMotion.EXITING
            "21" -> FigureMotion.ENTERING
            else -> FigureMotion.MOBILE
          }
        }
      DoctrineId.ENCYCLOPEDIA_MOTION -> figure.motion
      DoctrineId.ELEMENT_FIRST_TWO, DoctrineId.ELEMENT_EXTREMES,
      DoctrineId.ENCYCLOPEDIA_ELEMENT,
      -> figure.motion
    }

  private fun elementByExtremes(figure: GeomanticFigure): Element =
    when (figure.code[0].toString() + figure.code[3]) {
      "12" -> Element.FIRE
      "11" -> Element.AIR
      "21" -> Element.WATER
      "22" -> Element.EARTH
      else -> figure.dominantElement
    }

  private fun motionByExtremes(figure: GeomanticFigure): FigureMotion =
    when (figure.code[0].toString() + figure.code[3]) {
      "12" -> FigureMotion.EXITING
      "21" -> FigureMotion.ENTERING
      "11" -> FigureMotion.MOBILE
      "22" -> FigureMotion.FIXED
      else -> figure.motion
    }

  private fun motionByQabd(figure: GeomanticFigure): FigureMotion =
    when {
      figure.code.take(2) == "21" -> FigureMotion.ENTERING
      figure.code.take(2) == "12" -> FigureMotion.EXITING
      figure.code[0] == '1' && figure.code[3] == '1' -> FigureMotion.MOBILE
      figure.code[0] == '2' && figure.code[3] == '2' -> FigureMotion.FIXED
      else -> motionByExtremes(figure)
    }
}
