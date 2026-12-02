package com.example.geomancy

/**
 * Disposition traditionnelle du Takht en 8 / 4 / 2 / 2 :
 *
 * ```
 * M8  M7  M6  M5  M4  M3  M2  M1
 *   M12    M11      M10     M9
 *       M14           M13
 *             M15      M16
 * ```
 *
 * Référence unique partagée par l'interface (Takht, cours, exercices, thèmes au repos)
 * et les exports PDF : toute représentation d'un thème complet suit cet ordre.
 */
object TakhtLayout {

  val rows: List<List<Int>> =
    listOf(
      (8 downTo 1).toList(),
      (12 downTo 9).toList(),
      listOf(14, 13),
      listOf(15, 16),
    )

  /** Les 16 numéros de maison dans l'ordre d'affichage. */
  val displayOrder: List<Int> = rows.flatten()

  /** Vérifie que la disposition couvre exactement les maisons 1 à 16. */
  fun isValid(): Boolean = displayOrder.sorted() == (1..16).toList()
}
