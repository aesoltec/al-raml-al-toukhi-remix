package com.example.geomancy

/**
 * Les deux taskīns numériques décrits dans Al-Fulk al-Mashḥūn (p. 55 imprimée / PDF 57) :
 * - Abdaḥ (أبدح) : poids 1, 2, 4, 8 appliqués aux rangs impairs ; total 0 → 16.
 * - Bazdaḥ (بزدح) : poids 2, 7, 4, 8 ; total > 16 → on retranche 16 ; total 0 → 16.
 *
 * Les grilles correspondantes sont ABDAAH et BAZDAA dans [AlTourabTaskins].
 */
object TaskinWeighting {

  val ABDA_WEIGHTS = listOf(1, 2, 4, 8)
  val BAZDA_WEIGHTS = listOf(2, 7, 4, 8)

  /** Somme des poids des rangs marqués 1 (impairs). */
  fun weightedTotal(code: String, weights: List<Int>): Int {
    require(code.length == 4 && code.all { it == '1' || it == '2' }) { "Code géomantique invalide : $code" }
    return code.indices.sumOf { index -> if (code[index] == '1') weights[index] else 0 }
  }

  /** Index Abdaḥ de 1 à 16. */
  fun abdaIndex(code: String): Int {
    val total = weightedTotal(code, ABDA_WEIGHTS)
    return if (total == 0) 16 else total
  }

  /** Index Bazdaḥ de 1 à 16 (modulo 16, 0 → 16). */
  fun bazdaIndex(code: String): Int {
    val total = weightedTotal(code, BAZDA_WEIGHTS) % 16
    return if (total == 0) 16 else total
  }

  fun abdaHouseFor(figure: GeomanticFigure): Int = abdaIndex(figure.code)

  fun bazdaHouseFor(figure: GeomanticFigure): Int = bazdaIndex(figure.code)

  data class Row(
    val house: Int,
    val figure: GeomanticFigure,
    val code: String,
    val calculation: String,
  )

  private fun table(weights: List<Int>, index: (String) -> Int): List<Row> =
    (1..16).map { house ->
      val figure = AlTourabFigures.all.first { index(it.code) == house }
      val parts = figure.code.indices.filter { figure.code[it] == '1' }.map { "${weights[it]}" }
      val expression = if (parts.isEmpty()) "16" else parts.joinToString(" + ")
      Row(house, figure, figure.code, expression)
    }

  /** Tableau comparatif complet, maisons 1 à 16. */
  fun abdaTable(): List<Row> = table(ABDA_WEIGHTS, ::abdaIndex)

  fun bazdaTable(): List<Row> = table(BAZDA_WEIGHTS, ::bazdaIndex)
}
