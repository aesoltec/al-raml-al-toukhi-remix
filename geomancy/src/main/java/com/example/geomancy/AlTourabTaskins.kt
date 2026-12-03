package com.example.geomancy

/**
 * Référence documentaire d'un taskīn (grille de repos des 16 figures).
 *
 * @property arabicName nom arabe du taskīn tel qu'il figure dans le manuscrit
 * @property source page du manuscrit de référence
 * @property reliability [A] grille lue directement sur le manuscrit,
 *   [B] alias ou lecture partielle, [C] grille non utilisable (non confirmée ou invalide).
 *   Cette échelle est propre aux taskīn et ne doit pas être confondue avec
 *   [ReliabilityLevel] qui qualifie les règles du moteur.
 * @property grid ID des figures de repos, de la maison 1 à la maison 16
 * @property note précision sur la lecture ou l'absence de source
 */
data class TaskinReference(
  val arabicName: String,
  val source: String,
  val reliability: Char,
  val grid: List<Int>,
  val note: String = "",
)

/** Une maison du thème au repos : numéro de maison et figure qui y repose. */
data class RestHouseFigure(
  val houseNumber: Int,
  val figure: GeomanticFigure,
)

/**
 * Les taskīn (grilles de repos) de l'ʿIlm al-Raml.
 *
 * L'index de la liste correspond au numéro de maison (index 0 = maison 1, ..., index 15 = maison 16).
 * La valeur est l'ID de la figure qui repose dans cette maison selon ce taskīn.
 *
 * Source confirmée : « Al-Fulk al-Mashḥūn fī ʿIlm al-Raml al-Maṣūn »
 * (dossier doc pdf). Les grilles [A] ont été relevées directement sur les
 * tableaux du manuscrit ; les grilles [C] restent des valeurs neutres en
 * attendant une source manuscrite exploitable.
 */
object AlTourabTaskins {

  private val manuscript = "Al-Fulk al-Mashḥūn"

  /** Grille neutre (figure n dans la maison n) utilisée tant qu'aucune source n'est confirmée. */
  private val neutral = (1..16).toList()

  /** Références documentaires, avec niveau de fiabilité. */
  val references: Map<TaskinType, TaskinReference> = mapOf(
    TaskinType.ZANATI to TaskinReference(
      arabicName = "الزناتي",
      source = "Convention pédagogique du projet",
      reliability = 'B',
      grid = neutral,
      note = "Ordre de référence 1..16 de Laḥyān à Ṭarīq ; le taskīn al-Suknā d'al-Zanātī est décrit séparément.",
    ),
    TaskinType.TUSI to TaskinReference(
      arabicName = "الطوسي", source = "", reliability = 'C', grid = neutral,
      note = "Grille temporaire : source manuscrite non disponible.",
    ),
    TaskinType.SHUSHTARI to TaskinReference(
      arabicName = "الشوشتري", source = "", reliability = 'C', grid = neutral,
      note = "Grille temporaire : source manuscrite non disponible.",
    ),
    TaskinType.HABASHI to TaskinReference(
      arabicName = "الحبشي", source = "", reliability = 'C', grid = neutral,
      note = "Grille temporaire : source manuscrite non disponible.",
    ),
    TaskinType.FIFTH to TaskinReference(
      arabicName = "التسكين الخامس", source = "", reliability = 'C', grid = neutral,
      note = "Grille temporaire : source manuscrite non disponible.",
    ),
    TaskinType.FULK_MASHHUN to TaskinReference(
      arabicName = "الفلك المشحون",
      source = "$manuscript (tableaux des pp. 34–57)",
      reliability = 'C',
      grid = listOf(1, 2, 3, 4, 14, 13, 7, 8, 9, 10, 11, 12, 5, 6, 16, 15),
      note = "Grille historique du projet : à recouper avec un tableau explicite du manuscrit.",
    ),
    TaskinType.HADBAA to TaskinReference(
      arabicName = "الحدباء", source = "", reliability = 'C', grid = neutral,
      note = "Grille temporaire : absente des tableaux disponibles du manuscrit.",
    ),
    TaskinType.ALKHAD to TaskinReference(
      arabicName = "ألخد", source = "", reliability = 'C', grid = neutral,
      note = "Grille temporaire : absente des tableaux disponibles du manuscrit.",
    ),
    TaskinType.SAKZAJ to TaskinReference(
      arabicName = "سكذج", source = "", reliability = 'C', grid = neutral,
      note = "Grille temporaire : absente des tableaux disponibles du manuscrit.",
    ),
    TaskinType.ABDAAH to TaskinReference(
      arabicName = "ابدح",
      source = "$manuscript, p. 54 (PDF p. 56)",
      reliability = 'A',
      grid = listOf(1, 8, 10, 9, 3, 15, 5, 7, 6, 2, 14, 11, 13, 12, 16, 4),
      note = "Abdaḥ de Khalaf al-Barbarī : poids des rangs 1, 2, 4, 8.",
    ),
    TaskinType.ALBAIYA to TaskinReference(
      arabicName = "الباعية", source = "", reliability = 'C', grid = neutral,
      note = "Grille temporaire : source manuscrite non disponible.",
    ),
    TaskinType.ALURUF to TaskinReference(
      arabicName = "الحروف",
      source = "$manuscript, p. 35 (PDF p. 37)",
      reliability = 'A',
      grid = listOf(1, 7, 8, 9, 10, 11, 12, 5, 14, 13, 2, 3, 4, 6, 15, 16),
      note = "Tableau des 16 lettres et de leur figure (ا→الأحيان … ع→الطريق).",
    ),
    TaskinType.ABJAD to TaskinReference(
      arabicName = "أبجد",
      source = "$manuscript, pp. 42–43 (PDF pp. 44–45)",
      reliability = 'A',
      grid = listOf(1, 8, 9, 7, 15, 5, 14, 13, 12, 16, 10, 3, 6, 2, 11, 4),
      note = "Ordre confirmé par le poème mnémotechnique du manuscrit.",
    ),
    TaskinType.BAZDAA to TaskinReference(
      arabicName = "بزدح / يزدح (العدد والمدد)",
      source = "$manuscript, pp. 46–47 (PDF pp. 48–49)",
      reliability = 'A',
      grid = listOf(14, 1, 12, 9, 16, 3, 8, 7, 10, 6, 15, 11, 5, 13, 2, 4),
      note = "Taskīn al-ʿAdad wa-l-Midad attribué à al-Zanātī (Feu=2, Air=7, Eau=4, Terre=8).",
    ),
    TaskinType.KHALAFBARBAR to TaskinReference(
      arabicName = "خلف البربري",
      source = "$manuscript, p. 54 (PDF p. 56)",
      reliability = 'B',
      grid = listOf(1, 8, 10, 9, 3, 15, 5, 7, 6, 2, 14, 11, 13, 12, 16, 4),
      note = "Alias de Abdaḥ : « تسكين ابدح للشيخ خلف البربري » dans le manuscrit.",
    ),
    TaskinType.TABIIA to TaskinReference(
      arabicName = "الطبيعة",
      source = "$manuscript, p. 56 (PDF p. 58)",
      reliability = 'A',
      grid = listOf(8, 1, 5, 13, 12, 3, 11, 7, 10, 2, 14, 9, 6, 16, 15, 4),
      note = "Classement élémentaire (ناريّات، هوائيّات، مائيّات، ترابيّات).",
    ),
    TaskinType.MIZAJ to TaskinReference(
      arabicName = "المزاج",
      source = "$manuscript, p. 46 (PDF p. 48)",
      reliability = 'A',
      grid = listOf(13, 4, 14, 11, 2, 5, 6, 15, 3, 7, 9, 10, 8, 16, 12, 1),
      note = "Taskīn al-Mizāj : chaque figure est appariée à son contraire.",
    ),
    TaskinType.SUKNA to TaskinReference(
      arabicName = "السكنى",
      source = "$manuscript, p. 51 (PDF p. 53)",
      reliability = 'A',
      grid = listOf(1, 2, 3, 4, 14, 6, 7, 8, 9, 10, 11, 5, 16, 12, 15, 13),
      note = "Second taskīn d'al-Zanātī, dit « تسكين السكنى ».",
    ),
    TaskinType.DAIRA to TaskinReference(
      arabicName = "الدائرة / الأصل",
      source = "$manuscript, p. 49 (PDF p. 51)",
      reliability = 'A',
      grid = listOf(14, 1, 12, 9, 13, 5, 8, 7, 10, 6, 15, 11, 16, 3, 4, 2),
      note = "Aussi appelé « تسكين الأصل ».",
    ),
    TaskinType.ADHDAD to TaskinReference(
      arabicName = "الأضداد",
      source = "$manuscript, p. 51 (PDF p. 53)",
      reliability = 'A',
      grid = listOf(14, 13, 1, 7, 12, 5, 9, 8, 11, 10, 15, 6, 16, 4, 2, 3),
      note = "Chaque figure est opposée à celle qui lui succède.",
    ),
    TaskinType.AYQAGH to TaskinReference(
      arabicName = "أيقغ (تسكين المراتب)",
      source = "$manuscript, p. 53 (PDF p. 55)",
      reliability = 'C',
      grid = listOf(1, 2, 14, 9, 3, 12, 16, 7, 6, 13, 10, 11, 13, 15, 5, 4),
      note = "Grille invalide du manuscrit : النقي الخد répété en M10 et M13, الحمرة absente (vérifié à 400 dpi). Non sélectionnable ; à reconstituer depuis une autre source.",
    ),
  )

  /** Toutes les grilles de taskīn, confirmées ou temporaires. */
  val grids: Map<TaskinType, List<Int>> = references.mapValues { it.value.grid }

  /** Taskīn dont la grille a été relevée directement dans le manuscrit ([A]). */
  val confirmedTypes: List<TaskinType> = references.filter { it.value.reliability == 'A' }.keys.toList()

  /** Libellé complet affiché dans le sélecteur :nom arabe + fiabilité. */
  fun labelFor(taskin: TaskinType): String {
    val ref = references.getValue(taskin)
    return "${ref.arabicName} [${ref.reliability}]"
  }

  /** Retourne l'ID de la figure qui repose dans la maison donnée selon le taskīn donné. */
  fun figureFor(houseNumber: Int, taskin: TaskinType): Int {
    require(houseNumber in 1..16) { "Le numéro de maison doit être entre 1 et 16, reçu $houseNumber" }
    return grids.getValue(taskin)[houseNumber - 1]
  }

  /** Retourne la liste complète des 16 figures de repos (maisons 1→16) pour un taskīn donné. */
  fun allFiguresFor(taskin: TaskinType): List<Int> = grids.getValue(taskin)

  /** Vérifie si une figure donnée est dans sa maison de repos selon un taskīn. */
  fun isFigureAtRest(figureId: Int, houseNumber: Int, taskin: TaskinType): Boolean =
    figureFor(houseNumber, taskin) == figureId

  /** Retourne le numéro de la maison de repos d'une figure selon un taskīn (0 si introuvable). */
  fun restHouseFor(figureId: Int, taskin: TaskinType): Int =
    grids.getValue(taskin).indexOf(figureId) + 1

  /** Thème au repos complet d'un taskīn : les 16 figures dans leur maison de repos (M1→M16). */
  fun restTheme(taskin: TaskinType): List<RestHouseFigure> =
    (1..16).map { house -> RestHouseFigure(house, AlTourabFigures.findById(figureFor(house, taskin))) }

  /**
   * Élément de la maison au repos (figure qui y repose selon le taskīn).
   * Sert à colorer le fond de la maison, indépendamment de la figure qui l'occupe actuellement.
   */
  fun restElementFor(houseNumber: Int, taskin: TaskinType): Element =
    AlTourabFigures.findById(figureFor(houseNumber, taskin)).dominantElement

  /**
   * Classe élémentaire (11/12/21/22) de la maison au repos selon le taskīn.
   * À utiliser pour colorer le fond des maisons dans la disposition 8/4/2/2.
   */
  fun restElementalClassFor(houseNumber: Int, taskin: TaskinType): Element =
    AlTourabFigures.findById(figureFor(houseNumber, taskin)).elementalClass
}
