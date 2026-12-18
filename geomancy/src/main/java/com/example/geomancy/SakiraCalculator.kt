package com.example.geomancy

/**
 * Calculateur de la Sakira (سائرة) — procédé de détection du "signe qui parle"
 * décrit par Kaïtina, tiré probablement de l'ouvrage d'Ez Zenati (pages 582-583
 * du corpus La Géomancie ouest-africaine de Bréhima Kassibo).
 *
 * Seules dix maisons peuvent se prêter à la sakira :
 *   I, III, VII, VIII, IX, X, XI, XII, XIV et XV.
 * Elles sont regroupées par affinité selon la nature du problème posé.
 *
 * - Sakira majeure : les dix maisons regroupées deux par deux.
 * - Sakira moyenne : les dix maisons regroupées par quatre.
 * - Foroba Sakira (sakira commune) : premier groupe, thèmes d'intérêt commun.
 * - Sakira secrète : deuxième et troisième groupes (adversité, mort, complot, pouvoir).
 */
object SakiraCalculator {

  /** Les dix maisons éligibles à la sakira (numéros 1..16). */
  val SAKIRA_HOUSES = listOf(1, 3, 7, 8, 9, 10, 11, 12, 14, 15)

  /** Groupe 1 — foroba sakira (sakira commune), thèmes d'intérêt commun. */
  val GROUP_1 = listOf(11, 15, 3, 7)

  /** Groupe 2 — sakira moyenne. */
  val GROUP_2 = listOf(1, 12, 8, 9)

  /** Groupe 3 — sakira secrète (adversité, mort, complot, pouvoir). */
  val GROUP_3 = listOf(8, 10, 12, 14)

  /** Tous les groupes ordonnés. */
  val ALL_GROUPS = listOf(GROUP_1, GROUP_2, GROUP_3)

  enum class SakiraType(val label: String) {
    MAJEURE("Sakira majeure — groupement par paires"),
    MOYENNE("Sakira moyenne — groupement par quatre"),
    SECRETE("Sakira secrète — groupes 2 et 3"),
    FOROBA("Foroba sakira — sakira commune (groupe 1)")
  }

  data class SakiraGroupResult(
    val groupNumber: Int,
    val houses: List<Int>,
    val figures: List<GeomanticFigure>,
    val sakiraType: SakiraType,
    val speakingSign: GeomanticFigure?,
    val isSecret: Boolean,
  )

  data class SakiraCalculation(
    val reading: TakhtReading,
    val majorResult: SakiraGroupResult?,
    val mediumResults: List<SakiraGroupResult>,
    val secretResults: List<SakiraGroupResult>,
    val forobaResult: SakiraGroupResult?,
    val speakingSign: GeomanticFigure?,
    val dominantElement: Element?,
  )

  /**
   * Calcule la sakira complète à partir d'un TakhtReading.
   * Les opérations portent sur les FIGURES qui occupent les maisons, pas sur les maisons elles-mêmes.
   */
  fun calculate(reading: TakhtReading): SakiraCalculation {
    val houses = reading.houses
    val byNumber = houses.associateBy { it.info.number }

    // Sakira majeure : chaque maison éligible est pairée avec une autre maison éligible,
    // ici on utilise le groupement canonique par paires du corpus : (XI,XV), (III,VII), (I,XII), (VIII,IX), (X,XIV)
    // puis on détermine le signe qui parle par combinaison (copulation) des figures de la paire.
    val pairings = listOf(
      listOf(11, 15),
      listOf(3, 7),
      listOf(1, 12),
      listOf(8, 9),
      listOf(10, 14),
    )

    val majorPairs = pairings.map { pair ->
      val f1 = byNumber.getValue(pair[0]).figure
      val f2 = byNumber.getValue(pair[1]).figure
      val combined = AlTourabFigures.combine(f1, f2)
      SakiraGroupResult(
        groupNumber = 1,
        houses = pair,
        figures = listOf(f1, f2),
        sakiraType = SakiraType.MAJEURE,
        speakingSign = combined,
        isSecret = false,
      )
    }

    // Sakira moyenne : groupes de quatre maisons (les trois groupes canoniques).
    val mediumResults = ALL_GROUPS.mapIndexed { index, group ->
      val figures = group.map { byNumber.getValue(it).figure }
      // Le "signe qui parle" du groupe = combinaison successive des 4 figures
      var speaking = figures[0]
      for (i in 1 until figures.size) {
        speaking = AlTourabFigures.combine(speaking, figures[i])
      }
      SakiraGroupResult(
        groupNumber = index + 1,
        houses = group,
        figures = figures,
        sakiraType = SakiraType.MOYENNE,
        speakingSign = speaking,
        isSecret = index != 0, // groupe 1 = foroba (commun), groupes 2 et 3 = secret
      )
    }

    val forobaResult = mediumResults.firstOrNull { it.groupNumber == 1 }
    val secretResults = mediumResults.filter { it.isSecret }
    val mediumNonForoba = mediumResults.filter { it.groupNumber != 1 }

    // Signe qui parle global : le signe le plus répété / dominant parmi les résultats
    val allSpeakingSigns =
      (majorPairs.map { it.speakingSign } + mediumResults.map { it.speakingSign }).filterNotNull()
    val speakingSign =
      allSpeakingSigns.groupingBy { it.id }.eachCount().maxByOrNull { it.value }?.let { entry ->
        allSpeakingSigns.first { it.id == entry.key }
      } ?: allSpeakingSigns.firstOrNull()

    // Élément dominant : élément du signe qui parle, sinon élément dominant du damir
    val dominantElement =
      speakingSign?.dominantElement ?: reading.analysis.damirReport.dominantElement

    return SakiraCalculation(
      reading = reading,
      majorResult = majorPairs.firstOrNull { it.speakingSign == speakingSign },
      mediumResults = mediumNonForoba,
      secretResults = secretResults,
      forobaResult = forobaResult,
      speakingSign = speakingSign,
      dominantElement = dominantElement,
    )
  }

  /** Interprétation textuelle d'un résultat de groupe sakira. */
  fun interpret(result: SakiraGroupResult): String {
    val figuresText = result.figures.joinToString(" + ") { it.westAfricanName }
    val signText = result.speakingSign?.let { "→ ${it.westAfricanName} (${it.transliteration})" } ?: "indéterminé"
    val houseText = result.houses.joinToString("M") { "M$it" }.removePrefix("M").replace(" ", " M")
    val typeLabel = when (result.sakiraType) {
      SakiraType.MAJEURE -> "Sakira majeure (paires)"
      SakiraType.MOYENNE -> "Sakira moyenne (groupe de 4)"
      SakiraType.SECRETE -> "Sakira secrète"
      SakiraType.FOROBA -> "Foroba sakira (commune)"
    }
    val secretNote = if (result.isSecret) " — groupe secret (adversité, mort, complot, pouvoir)" else ""
    return "$typeLabel : maisons [$houseText] · figures [$figuresText] · signe qui parle : $signText$secretNote"
  }
}
