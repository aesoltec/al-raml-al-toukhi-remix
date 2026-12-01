package com.example.geomancy

/**
 * Prédictions NON SOURCÉES — [D]
 *
 * Ces fonctions n'ont AUCUNE base dans les traités classiques de géomancie
 * (Al-Toukhi, al-Baḥrī, al-Qawl al-Jāmiʿ, Manbaʿ, manuscrits).
 * Elles sont conservées uniquement à des fins de démonstration et ne doivent
 * JAMAIS être présentées comme des prédictions géomantiques authentiques.
 *
 * Contenu non sourcé :
 * - Scores de buts exacts (Camp A : 2, Camp B : 1)
 * - Buts des deux équipes (BTTS)
 * - Cartons jaunes et rouges
 * - Nombre total de buts
 * - Prédictions de score précis
 *
 * La géomancie authentique peut répondre "qui gagne" (duel), mais JAMAIS
 * "quel sera le score exact 3-2 avec 2 cartons jaunes".
 */

/**
 * Retourne une prédiction de score vide (valeurs par défaut neutres).
 * À utiliser à la place de [computeContestMatchPrecision] quand on ne veut pas
 * afficher de prédictions de score non sourcées.
 */
@Reliability(ReliabilityLevel.D)
fun emptyContestMatchPrecision(): ContestMatchPrecisionForecast =
  ContestMatchPrecisionForecast(
    exactScoreCampA = 0,
    exactScoreCampB = 0,
    alternateScoreLabel = "-",
    totalGoalsRange = "-",
    bothTeamsToScore = false,
    bttsConfidencePercent = 0,
    bttsReason = "Non disponible - prédiction de score non sourcée.",
    yellowCardsCampA = 0..0,
    yellowCardsCampB = 0..0,
    yellowCardsTotalRange = "-",
    cardIntensity = CardIntensityLevel.LOW,
    redCardLikely = false,
    redCardRiskPercent = 0,
    redCardReason = "Non disponible - prédiction non sourcée.",
    scoreReasoning = "La géomancie authentique peut prédire qui gagne (duel), mais pas le score exact.",
  )

@Reliability(ReliabilityLevel.D)
fun computeContestMatchPrecision(
  houses: List<ChartHouse>,
  predictedOutcome: MatchOutcome,
  sideAScore: Double,
  sideBScore: Double,
  totalChartDots: Int,
  rightSideOpenPoints: Int,
  leftSideOpenPoints: Int,
): ContestMatchPrecisionForecast {
  val activeFireTotal = houses.count { it.figure.fire == PointParity.ODD }
  val solomanaCount = houses.count { it.figure.id == 6 }
  val totalOddPoints = houses.sumOf { it.figure.activeRankCount }
  val h1 = houses[0].figure
  val h7 = houses[6].figure
  val judge = houses[14].figure

  fun attackSpark(fig: GeomanticFigure): Int {
    var pts = 0
    if (fig.dominantElement == Element.FIRE || fig.dominantElement == Element.AIR) pts += 1
    if (fig.motion == FigureMotion.ENTERING || fig.motion == FigureMotion.MOBILE) pts += 1
    if (fig.id in setOf(1, 2, 8, 10, 11, 12, 14)) pts += 1
    if (fig.id in setOf(6, 7)) pts -= 1
    return pts.coerceAtLeast(0)
  }

  val attackA = listOf(1, 2, 5, 10, 13).sumOf { attackSpark(houses[it - 1].figure) }
  val attackB = listOf(4, 7, 8, 11, 14).sumOf { attackSpark(houses[it - 1].figure) }
  val margin = kotlin.math.abs(sideAScore - sideBScore)

  var bttsScore = 0
  if (totalChartDots >= 90) bttsScore += 2 else if (totalChartDots < 84) bttsScore -= 2 else bttsScore -= 1
  when {
    attackA >= 4 && attackB >= 4 -> bttsScore += 2
    attackA >= 3 && attackB >= 3 -> bttsScore += 1
    else -> bttsScore -= 2
  }
  if (rightSideOpenPoints >= 5 && leftSideOpenPoints >= 5) bttsScore += 1
  if (activeFireTotal >= 8) bttsScore += 1 else if (activeFireTotal <= 5) bttsScore -= 1
  if (solomanaCount >= 2 || h1.id == 6 || h7.id == 6) bttsScore -= 2
  if (margin >= 8.0) bttsScore -= 1

  val sterileLock =
    totalChartDots < 84 ||
      (solomanaCount >= 2 && activeFireTotal <= 7) ||
      ((h1.id == 6 || h7.id == 6) && activeFireTotal <= 6) ||
      (totalOddPoints <= 26 && activeFireTotal <= 6)

  val (scoreA, scoreB, altScore) =
    when (predictedOutcome) {
      MatchOutcome.DRAW -> {
        when {
          sterileLock || bttsScore < 1 -> Triple(0, 0, "1–1 ou 1–0")
          totalChartDots >= 98 && activeFireTotal >= 9 && attackA >= 5 && attackB >= 5 ->
            Triple(2, 2, "1–1 ou 2–1")
          else -> Triple(1, 1, if (totalChartDots < 90) "0–0 ou 2–2" else "2–2 ou 0–0")
        }
      }
      MatchOutcome.CAMP_A_WIN -> {
        val bttsFlag = bttsScore >= 2
        val gap =
          when {
            margin >= 9.5 && attackA >= 6 -> 3
            margin >= 5.0 -> 2
            else -> 1
          }
        val loser =
          when {
            !bttsFlag -> 0
            totalChartDots >= 98 && attackA >= 5 && attackB >= 5 && gap <= 2 -> 2
            else -> 1
          }
        val winner = loser + gap
        val alt =
          when {
            loser == 0 && gap == 1 -> "2–0 ou 2–1"
            loser == 0 && gap == 2 -> "1–0 ou 3–1"
            loser == 0 -> "2–0 ou 3–1"
            gap == 1 -> "${winner - 1}–${loser - 1} ou ${winner + 1}–$loser"
            else -> "$winner–0 ou ${winner - 1}–$loser"
          }
        Triple(winner, loser, alt)
      }
      MatchOutcome.CAMP_B_WIN -> {
        val bttsFlag = bttsScore >= 2
        val gap =
          when {
            margin >= 9.5 && attackB >= 6 -> 3
            margin >= 5.0 -> 2
            else -> 1
          }
        val loser =
          when {
            !bttsFlag -> 0
            totalChartDots >= 98 && attackA >= 5 && attackB >= 5 && gap <= 2 -> 2
            else -> 1
          }
        val winner = loser + gap
        val alt =
          when {
            loser == 0 && gap == 1 -> "0–2 ou 1–2"
            loser == 0 && gap == 2 -> "0–1 ou 1–3"
            loser == 0 -> "0–2 ou 1–3"
            gap == 1 -> "${loser - 1}–${winner - 1} ou $loser–${winner + 1}"
            else -> "0–$winner ou $loser–${winner - 1}"
          }
        Triple(loser, winner, alt)
      }
    }

  val bothScore = scoreA > 0 && scoreB > 0
  val bttsConfidence = (54 + kotlin.math.abs(bttsScore) * 6).coerceIn(54, 89)
  val bttsReason =
    if (bothScore) {
      "Thème ${if (totalChartDots >= 90) "ouvert ($totalChartDots pts)" else "animé en Feu ($activeFireTotal/16)"} avec potentiel offensif équilibré (A=$attackA, B=$attackB)."
    } else {
      "Fermeture défensive (points=$totalChartDots, Solomana×$solomanaCount, Feu=$activeFireTotal/16) limitant l'un des deux camps."
    }

  val totalGoals = scoreA + scoreB
  val totalGoalsRange =
    when {
      totalGoals <= 1 -> "0–2 buts"
      totalGoals == 2 -> "1–3 buts"
      totalGoals == 3 -> "2–4 buts"
      else -> "3–5+ buts"
    }

  val scoreReasoning =
    when (predictedOutcome) {
      MatchOutcome.DRAW ->
        if (scoreA == 0) {
          "Partage fermé : faible ouverture ($totalChartDots pts) et présence de retenue."
        } else {
          "Parité attendue autour de $scoreA–$scoreB selon l'équilibre du Juge ${judge.westAfricanName} et l'indice d'ouverture ($totalChartDots pts)."
        }
      MatchOutcome.CAMP_A_WIN, MatchOutcome.CAMP_B_WIN ->
        "Écart géomantique de ${FigureWeightTable.formatWeight(margin)} pt(s) (${if (totalChartDots >= 90) "thème ouvert > 90" else "jeu retenu < 90"}) donnant l'avantage ${predictedOutcome.shortLabel}."
      }

  fun houseTension(houseNum: Int): Int {
    val fig = houses[houseNum - 1].figure
    var t =
      when (fig.id) {
        8 -> 3 // Lomara (Mars, Feu)
        14 -> 2 // Djanfa Almami (Mars, Air)
        5 -> 2 // Lawsana (Dhanab)
        6 -> 2 // Solomana (Saturne)
        3, 7 -> 1 // Inzan, Mangouchi
        else -> 0
      }
    if (AlTourabHouses.dignityOf(fig, houseNum) == PlanetaryDignity.FALL) {
      t += 1
    }
    return t
  }

  val sharedHeat = listOf(6, 12, 15).sumOf(::houseTension)
  val tensionA = listOf(1, 2, 5, 10, 13).sumOf(::houseTension) + (sharedHeat / 2)
  val tensionB = listOf(4, 7, 8, 11, 14).sumOf(::houseTension) + ((sharedHeat + 1) / 2)
  val totalTension = tensionA + tensionB

  fun tensionToYellowRange(t: Int): IntRange =
    when {
      t <= 1 -> 0..2
      t <= 3 -> 1..2
      t <= 5 -> 1..3
      t <= 7 -> 2..4
      else -> 3..5
    }

  val yellowA = tensionToYellowRange(tensionA)
  val yellowB = tensionToYellowRange(tensionB)
  val totalMinY = (yellowA.first + yellowB.first).coerceAtLeast(1)
  val totalMaxY = (yellowA.last + yellowB.last).coerceAtMost(9)
  val yellowTotalRange = "$totalMinY–$totalMaxY cartons"
  val cardIntensity =
    when {
      totalTension >= 14 -> CardIntensityLevel.CRITICAL
      totalTension >= 10 -> CardIntensityLevel.HIGH
      totalTension >= 6 -> CardIntensityLevel.MODERATE
      else -> CardIntensityLevel.LOW
    }

  val marsCount = houses.count { it.figure.id == 8 || it.figure.id == 14 }
  val marsCritical = listOf(6, 8, 12, 15).filter { houses[it - 1].figure.id == 8 || houses[it - 1].figure.id == 14 }
  val ruptureCritical = listOf(12, 15).filter { houses[it - 1].figure.id in setOf(5, 6, 8) }
  val fallCount = houses.count { AlTourabHouses.dignityOf(it.figure, it.info.number) == PlanetaryDignity.FALL }

  val redScore =
    (if (marsCritical.isNotEmpty()) 3 else 0) +
      (if (marsCount >= 3) 2 else 0) +
      (if (ruptureCritical.isNotEmpty()) 2 else 0) +
      fallCount.coerceAtMost(3) +
      (if (totalTension >= 12) 2 else 0)
  val redRiskPercent = (12 + redScore * 7).coerceIn(12, 78)
  val redLikely = redRiskPercent >= 50

  val redTriggers = mutableListOf<String>()
  if (marsCritical.isNotEmpty()) {
    redTriggers += "Mars présent en ${marsCritical.joinToString { "M$it" }}"
  }
  if (ruptureCritical.isNotEmpty()) {
    redTriggers += "figure de sanction/rupture en ${ruptureCritical.joinToString { "M$it" }}"
  }
  if (marsCount >= 3) {
    redTriggers += "Mars répété ×$marsCount"
  }
  val redReason =
    if (redTriggers.isEmpty()) {
      "Aucune signature martienne critique en M6/M8/M12/M15 : expulsion peu probable."
    } else {
      "${redTriggers.joinToString(" ; ").replaceFirstChar { it.uppercase() }} (tension=$totalTension)."
    }

  return ContestMatchPrecisionForecast(
    exactScoreCampA = scoreA,
    exactScoreCampB = scoreB,
    alternateScoreLabel = altScore,
    totalGoalsRange = totalGoalsRange,
    bothTeamsToScore = bothScore,
    bttsConfidencePercent = bttsConfidence,
    bttsReason = bttsReason,
    yellowCardsCampA = yellowA,
    yellowCardsCampB = yellowB,
    yellowCardsTotalRange = yellowTotalRange,
    cardIntensity = cardIntensity,
    redCardLikely = redLikely,
    redCardRiskPercent = redRiskPercent,
    redCardReason = redReason,
    scoreReasoning = scoreReasoning,
  )
}
