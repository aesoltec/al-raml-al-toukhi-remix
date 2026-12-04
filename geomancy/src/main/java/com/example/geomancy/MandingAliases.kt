package com.example.geomancy

/**
 * Noms mandingues relevés dans les cours et les tableaux comparatifs des taskīns.
 * Le nom principal reste [GeomanticFigure.westAfricanName] ; ces alias sont des
 * variantes attestées, utilisables dans les cours et les explications.
 */
object MandingAliases {

  private val aliases =
    mapOf(
      "1222" to listOf("Adama", "Leḥyān"),
      "2122" to listOf("Lomara", "Oumar"),
      "1122" to listOf("Kalalaw", "Allah Taala"),
      "2212" to listOf("Bayaro", "Bayada", "Djitigui Alba", "Idrissa"),
      "1212" to listOf("Inzan", "Issa"),
      "2112" to listOf("Ali", "Badra Ali"),
      "1112" to listOf("Lawsana"),
      "2221" to listOf("Mangouchi"),
      "1221" to listOf("Solomana", "Massa Solomana"),
      "2121" to listOf("Ousmana", "Mori Zoumana"),
      "1121" to listOf("Djanfa Almamy", "Youssouf"),
      "2211" to listOf("Nouhou"),
      "1211" to listOf("Tontigui", "Gariaa"),
      "2111" to listOf("Malidjou", "Mahdi"),
      "1111" to listOf("Taliki", "Taliki Brahima"),
      "2222" to listOf("Moussa"),
    )

  fun forFigure(figure: GeomanticFigure): List<String> =
    aliases[figure.code] ?: listOf(figure.westAfricanName)

  fun label(figure: GeomanticFigure): String = forFigure(figure).joinToString(" / ")

  val allCodes: Set<String> = aliases.keys
}
