package com.example.geomancy

import java.util.*

/**
 * Les 15 taskīn (grilles de repos) de l'ʿIlm al-Raml.
 *
 * Chaque taskīn assigne une figure de repos (figureZanati) à chacune des 16 maisons du Takht.
 * L'index de la liste correspond au numéro de maison (index 0 = maison 1, ..., index 15 = maison 16).
 * La valeur est l'ID de la figure qui repose dans cette maison selon ce taskīn.
 *
 * Le taskīn zanāti est documenté avec certitude dans les manuels de Cheikh al-Toukhi.
 * Le taskīn FULK_MASHHUN provient du manuscrit Al-Fulk al-Mashḥūn, page 36.
 * Les autres taskīn (TUSI, SHUSHTARI, HABASHI, FIFTH, HADBAA, ALKHAD, SAKZAJ, ABDAAH, ALBAIYA, ALURUF, ABJAD, BAZDAA, KHALAFBARBAR)
 * utilisent temporairement la grille zanāti en attendant confirmation depuis leurs sources respectives.
 */
object AlTourabTaskins {

  /** Grille taskīn zanāti : figure n repose dans maison n (référence ouest-africaine). */
  private val zanati = listOf(
    1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16
  )

  /**
   * Toutes les grilles de taskīn.
   * Les taskīns sans grille confirmée utilisent temporairement la grille zanāti.
   */
  val grids: Map<TaskinType, List<Int>> = mapOf(
    TaskinType.ZANATI to zanati,
    TaskinType.TUSI to zanati,
    TaskinType.SHUSHTARI to zanati,
    TaskinType.HABASHI to zanati,
    TaskinType.FIFTH to zanati,
    TaskinType.FULK_MASHHUN to listOf(
      1, 2, 3, 4, 14, 13, 7, 8, 9, 10, 11, 12, 5, 6, 16, 15
    ), // Taskīn d'Al-Fulk al-Mashḥūn, page 36
    TaskinType.HADBAA to zanati,
    TaskinType.ALKHAD to zanati,
    TaskinType.SAKZAJ to zanati,
    TaskinType.ABDAAH to zanati,
    TaskinType.ALBAIYA to zanati,
    TaskinType.ALURUF to zanati,
    TaskinType.ABJAD to zanati,
    TaskinType.BAZDAA to zanati,
    TaskinType.KHALAFBARBAR to zanati,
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
