package com.example.geomancy

import java.util.*

/**
 * Les 5 taskīn (grilles de repos) de l'ʿIlm al-Raml.
 *
 * Chaque taskīn assigne une figure de repos (figureZanati) à chacune des 16 maisons du Takht.
 * L'index de la liste correspond au numéro de maison (index 0 = maison 1, ..., index 15 = maison 16).
 * La valeur est l'ID de la figure qui repose dans cette maison selon ce taskīn.
 *
 * Le taskīn zanāti est documenté avec certitude dans les manuels de Cheikh al-Toukhi.
 * Les 4 autres taskīn sont déclarés avec une structure valide ; leurs permutations exactes
 * doivent être confirmées depuis les sources manuscrites correspondantes.
 */
object AlTourabTaskins {

  /** Grille taskīn zanāti : figure n repose dans maison n (référence ouest-africaine). */
  private val zanati = listOf(
    1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16
  )

  /**
   * Toutes les grilles de taskīn.
   * Les clés TaskinType.TUSI, SHUSHTARI, HABASHI, FIFTH utilisent temporairement
   * la grille zanāti en attendant confirmation depuis leurs sources respectives.
   */
  val grids: Map<TaskinType, List<Int>> = mapOf(
    TaskinType.ZANATI to zanati,
    TaskinType.TUSI to zanati,         // ⚠ À remplacer par les vraies données du taskīn al-Ṭūsī
    TaskinType.SHUSHTARI to zanati,    // ⚠ À remplacer par les vraies données du taskīn al-Shūshtarī
    TaskinType.HABASHI to zanati,      // ⚠ À remplacer par les vraies données du taskīn al-Ḥabashī
    TaskinType.FIFTH to zanati,        // ⚠ À remplacer par les vraies données du cinquième taskīn
  )

  /**
   * Retourne l'ID de la figure qui repose dans la maison donnée selon le taskīn donné.
   *
   * @param houseNumber numéro de maison (1 à 16)
   * @param taskin type de taskīn
   * @return ID de la figure de repos (1 à 16)
   * @throws IllegalArgumentException si le numéro de maison est hors de 1..16
   */
  fun figureFor(houseNumber: Int, taskin: TaskinType): Int {
    require(houseNumber in 1..16) { "Le numéro de maison doit être entre 1 et 16, reçu $houseNumber" }
    return grids.getValue(taskin)[houseNumber - 1]
  }

  /**
   * Retourne la liste complète des 16 figures de repos (maisons 1→16) pour un taskīn donné.
   */
  fun allFiguresFor(taskin: TaskinType): List<Int> = grids.getValue(taskin)

  /**
   * Vérifie si une figure donnée est dans sa maison de repos selon un taskīn.
   */
  fun isFigureAtRest(figureId: Int, houseNumber: Int, taskin: TaskinType): Boolean {
    return figureFor(houseNumber, taskin) == figureId
  }

  /**
   * Retourne le numéro de la maison de repos d'une figure selon un taskīn (0 si introuvable).
   */
  fun restHouseFor(figureId: Int, taskin: TaskinType): Int {
    val grid = grids.getValue(taskin)
    return grid.indexOf(figureId) + 1 // indexOf retourne -1 si absent → 0
  }
}
