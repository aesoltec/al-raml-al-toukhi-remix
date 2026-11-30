package com.example.geomancy

/**
 * Couche de traduction humaine pour les textes du moteur de géomancie.
 *
 * Philosophie : transformer les données techniques en un langage vivant, chaleureux et pédagogique.
 * Le ton est celui d'un maître géomancien expérimenté qui s'adresse à un débutant avec bienveillance,
 * clarté et poésie. Aucune formulation conditionnelle ("peut-être", "il se pourrait") — les phrases
 * sont affirmatives, comme le voulait Al-Toukhi.
 *
 * Chaque fonction reprend les éléments techniques bruts (figures, maisons, points, polarités) et les
 * transforme en récit : analogies, métaphores, explications étape par étape, conseils pratiques.
 */
object HumanTranslationLayer {

  // ============================================================================
  // UTILITAIRES INTERNES
  // ============================================================================

  private fun unifyTerms(text: String): String {
    val map = mapOf(
      "Adama (Al-Laḥyān)" to "Adama (اللحيان)",
      "Ousmana (Qabḍ al-Dākhil)" to "Ousmana (القبض الداخلي)",
      "Inzan (Qabḍ al-Khārij)" to "Inzan (القبض الخارجي)",
      "Moussa (Al-Jamāʿa)" to "Moussa (الجماعة)",
      "Lawsana (Al-ʿAtaba al-Khārija)" to "Lawsana (العتبة الخارجة)",
      "Solomana (Al-ʿUqla)" to "Solomana (العقلة)",
      "Mangouchi (Al-Inkis)" to "Mangouchi (الإنكيس)",
      "Lomara (Al-Ḥumra)" to "Lomara (الحمرة)",
      "Bayaro (Al-Bayāḍ)" to "Bayaro (البياض)",
      "Kalalaw (Al-Nuṣra al-Khārija)" to "Kalalaw (النصرة الخارجة)",
      "Nouhoun (Al-Nuṣra al-Dākhila)" to "Nouhoun (النصرة الداخلة)",
      "Malidjou (Al-ʿAtaba al-Dākhila)" to "Malidjou (العتبة الداخلة)",
      "Tontigui Garya (Al-Naqī al-Khadd)" to "Tontigui (النقي الخد)",
      "Djanfa Almami (Al-Jūdla)" to "Djanfa Almamy (الجودلة)",
      "Badra Ali (Al-Ijtimāʿ)" to "Badra Ali (الاجتماع)",
      "Taliki (Al-Ṭarīq)" to "Taliki (الطريق)",
    )
    var result = text
    map.forEach { (old, new) -> result = result.replace(old, new) }
    return result
  }

  private fun elementName(e: Element): String = when (e) {
    Element.FIRE -> "Feu"
    Element.AIR -> "Air"
    Element.WATER -> "Eau"
    Element.EARTH -> "Terre"
  }

  private fun motionName(m: FigureMotion): String = when (m) {
    FigureMotion.ENTERING -> "Entrante"
    FigureMotion.EXITING -> "Sortante"
    FigureMotion.FIXED -> "Fixe"
    FigureMotion.MOBILE -> "Mobile"
  }

  private fun polarityName(p: FortunePolarity): String = when (p) {
    FortunePolarity.FORTUNATE -> "faste"
    FortunePolarity.UNFORTUNATE -> "défavorable"
    FortunePolarity.MIXED -> "mixtes"
  }

  // ============================================================================
  // VERDICT FINAL
  // ============================================================================

  /**
   * Génère le verdict final avec autorité et bienveillance.
   * Le Juge parle — pas de conditionnel, pas d'hésitation.
   */
  fun verdictMessage(judgeFigure: String, isFavorable: Boolean, isDraw: Boolean = false): String {
    return when {
      isDraw -> {
        "Le Juge Suprême, $judgeFigure, rend un verdict d'équilibre. " +
          "Ni victoire ni défaite — c'est un moment de pause, de souffle. " +
          "Le sable vous conseille d'attendre, de laisser les choses se décanter avant d'agir. " +
          "L'équilibre n'est pas un échec : c'est une invitation à la patience."
      }
      isFavorable -> {
        "Le Juge Suprême, $judgeFigure, rend un verdict favorable. " +
          "Les figures sont alignées en votre faveur, comme des étoiles qui forment une constellation propice. " +
          "C'est le moment d'agir avec confiance et détermination. " +
          "Le sable vous bénit et vous encourage sur votre chemin."
      }
      else -> {
        "Le Juge Suprême, $judgeFigure, rend un verdict défavorable. " +
          "Les figures vous avertissent d'un obstacle ou d'une difficulté à venir. " +
          "Ce n'est pas une fatalité — c'est un avertissement bienveillant, comme un nuage qui précède l'orage. " +
          "Prenez des précautions, consultez votre maître, restez vigilant. " +
          "Le sable vous protège en vous prévenant."
      }
    }
  }

  // ============================================================================
  // LECTURE GÉNÉRALE D'UNE MAISON
  // ============================================================================

  /**
   * Interprète une figure dans une maison donnée, de manière naturelle et imagée.
   */
  fun generalPrediction(
    figureName: String,
    arabicName: String,
    houseNumber: Int,
    houseName: String,
    isFavorable: Boolean,
  ): String {
    val figure = "$figureName ($arabicName)"
    return if (isFavorable) {
      "Bonne nouvelle ! La figure $figure s'installe en Maison $houseNumber ($houseName). " +
        "Elle apporte une énergie lumineuse et favorable. " +
        "Comme un soleil qui se lève après une nuit sombre, elle éclaire votre chemin " +
        "et vous ouvre des portes dans ce domaine de votre vie. " +
        "Saisissez cette opportunité."
    } else {
      "Attention. La figure $figure siège en Maison $houseNumber ($houseName). " +
        "Elle vous avertit d'un obstacle ou d'une difficulté dans ce domaine. " +
        "Ce n'est pas une condamnation — c'est un signal d'alarme, un nuage qui passe. " +
        "Prenez des précautions, restez attentif, et consultez votre maître pour un remède adapté."
    }
  }

  // ============================================================================
  // DAMIR (INTENTION CACHÉE)
  // ============================================================================

  /**
   * Révèle la pensée secrète du consultant avec douceur et profondeur.
   * Le Damir est le cœur de la consultation — ce que le consultant ne dit pas encore.
   */
  fun damirPrediction(
    dominantElement: String,
    unspokenFocus: String,
  ): String {
    return "Le sable, avec sa sagesse millénaire, révèle ce que votre cœur murmure en silence. " +
      "Votre esprit est occupé par : $unspokenFocus. " +
      "C'est tout à fait naturel de porter ce souci — le simple fait de le reconnaître " +
      "est déjà un pas vers la clarté. " +
      "Le sable ne juge pas ; il éclaire. Il vous aide à comprendre ce que votre cœur désire vraiment, " +
      "pour que vous puissiez agir avec lucidité et confiance."
  }

  /**
   * Version approfondie du Damir avec domaine, figure et état émotionnel.
   */
  fun damirDeepMessage(domain: String, figureName: String, emotionalState: String): String {
    return "Le sable révèle votre intention cachée. " +
      "Domaine préoccupant : $domain. " +
      "Figure qui vous accompagne : $figureName. " +
      "Votre état émotionnel : $emotionalState. " +
      "Le Damir est le miroir de votre âme — ce que vous ne dites pas encore, " +
      "le sable le voit déjà. Accueillez cette révélation avec bienveillance envers vous-même."
  }

  // ============================================================================
  // MÉTROLOGIE
  // ============================================================================

  /**
   * Rend les calculs métrologiques vivants et compréhensibles.
   * Les nombres deviennent des mesures concrètes.
   */
  fun metrologyPrediction(
    type: String,
    value: Int,
    unit: String,
  ): String {
    return "Le sable vous donne une indication précieuse : $type est d'environ $value $unit. " +
      "Cette mesure vient de la figure qui gouverne la maison concernée, " +
      "comme un compas qui oriente le navigateur. " +
      "Gardez à l'esprit que c'est une indication, pas une certitude absolue. " +
      "Le sable montre le chemin, mais c'est vous qui marchez."
  }

  // ============================================================================
  // MÉTÉO
  // ============================================================================

  /**
   * Parle du temps à venir comme un sage qui lit le ciel.
   */
  fun weatherPrediction(
    dominantElement: String,
    delay: Int,
  ): String {
    return when (dominantElement) {
      "EAU" -> "Le sable murmure que la pluie viendra dans environ $delay jours. " +
        "Comme un nuage qui s'amoncelle à l'horizon, l'eau se prépare à tomber. " +
        "Préparez-vous en conséquence : protégez ce qui doit l'être, et accueillez cette pluie comme une bénédiction."
      "AIR" -> "Le sable annonce du vent et des changements de temps dans environ $delay jours. " +
        "Comme une brise qui tourne, l'air se déplace et apporte du nouveau. " +
        "Soyez attentif aux signes du ciel et adaptez-vous avec souplesse."
      "FEU" -> "Le sable annonce de la sécheresse et de la chaleur dans environ $delay jours. " +
        "Comme un soleil ardent qui brûle la terre, la chaleur s'installe. " +
        "Protégez-vous de l'excès et cherchez l'ombre et la fraîcheur."
      "TERRE" -> "Le sable annonce de la stabilité et du froid dans environ $delay jours. " +
        "Comme la terre qui se fige sous le gel, le temps sera calme et froid. " +
        "C'est un moment de repos et de réflexion, pas d'action intense."
      else -> "Le sable ne donne pas d'indication claire sur la météo à venir. " +
        "Les figures sont neutres sur ce point. Observez le ciel et faites confiance à votre intuition."
    }
  }

  // ============================================================================
  // COULEURS
  // ============================================================================

  /**
   * Poétique et précise — les couleurs qui résonnent avec chaque élément.
   */
  fun colorPrediction(element: String): String {
    return when (element) {
      "FEU" -> "Les couleurs qui résonnent avec cette figure sont le rouge flamboyant, l'orange chaud et l'or éclatant. " +
        "Ce sont les couleurs du feu, de la passion et de l'action."
      "AIR" -> "Les couleurs qui résonnent avec cette figure sont le jaune lumineux, le vert clair et le blanc pur. " +
        "Ce sont les couleurs de l'air, de la légèreté et de la clarté."
      "EAU" -> "Les couleurs qui résonnent avec cette figure sont le bleu profond, le blanc lunaire, l'argent et le vert d'eau. " +
        "Ce sont les couleurs de l'eau, de la fluidité et de la réceptivité."
      "TERRE" -> "Les couleurs qui résonnent avec cette figure sont le brun chaud, le noir profond, le gris et l'ocre. " +
        "Ce sont les couleurs de la terre, de la stabilité et de l'ancrage."
      else -> "La couleur n'est pas déterminée par les figures actuelles."
    }
  }

  // ============================================================================
  // ODEURS
  // ============================================================================

  /**
   * Sensible et précise — les odeurs qui accompagnent chaque élément.
   */
  fun odorPrediction(element: String): String {
    return when (element) {
      "FEU" -> "L'odeur associée est âcre, brûlée, épicée ou encens fort. " +
        "C'est l'odeur du feu, de l'action et de l'énergie."
      "AIR" -> "L'odeur associée est florale, légère ou parfum discret. " +
        "C'est l'odeur de l'air, de la douceur et de la légèreté."
      "EAU" -> "L'odeur associée est humide, marine, fade ou savon. " +
        "C'est l'odeur de l'eau, de la pureté et de la réceptivité."
      "TERRE" -> "L'odeur associée est terreux, moisi, lourd ou racines. " +
        "C'est l'odeur de la terre, de l'ancrage et de la profondeur."
      else -> "L'odeur n'est pas déterminée par les figures actuelles."
    }
  }

  // ============================================================================
  // SYNTHÈSE DU THÈME
  // ============================================================================

  /**
   * Synthèse finale du thème avec Juge et Sentence.
   * Parle avec autorité et bienveillance.
   */
  fun themeSynthesis(
    judgeFigure: String,
    sentenceFigure: String,
    isFavorable: Boolean,
  ): String {
    return if (isFavorable) {
      "En conclusion, le thème révèle une tendance favorable. " +
        "Le Juge ($judgeFigure) et la Sentence ($sentenceFigure) sont en harmonie, " +
        "comme deux rivières qui se rejoignent pour former un fleuve puissant. " +
        "C'est le moment d'agir avec confiance. Le sable vous bénit et vous accompagne sur votre chemin."
    } else {
      "En conclusion, le thème révèle des obstacles à surmonter. " +
        "Le Juge ($judgeFigure) et la Sentence ($sentenceFigure) indiquent des difficultés. " +
        "Ce n'est pas une fatalité — c'est un avertissement bienveillant. " +
        "Prenez des précautions, consultez votre maître, et restez vigilant. " +
        "Le sable vous protège en vous prévenant."
    }
  }

  // ============================================================================
  // MIGRATION DU CONSULTANT
  // ============================================================================

  /**
   * Explique le déplacement du consultant dans le thème.
   */
  fun querentMigration(
    figureName: String,
    destinations: String,
    connectsToDomain: Boolean,
    domainName: String? = null,
  ): String {
    val base = "La figure $figureName (vous, le consultant) se déplace vers $destinations. " +
      "Elle quitte sa maison de repos pour aller ailleurs dans le thème."
    return if (connectsToDomain && domainName != null) {
      "$base Elle va directement vers la Maison de votre question ($domainName). " +
        "C'est un signe fort : votre préoccupation et votre destin sont liés."
    } else {
      base
    }
  }

  // ============================================================================
  // FLANC (VOISINAGE)
  // ============================================================================

  /**
   * Décrit l'environnement d'une maison — ses voisines bénéfiques ou néfastes.
   */
  fun flankingStatus(
    targetHouse: Int,
    targetFigure: String,
    beneficCount: Int,
    maleficCount: Int,
    totalNeighbors: Int,
  ): String {
    return when {
      beneficCount == totalNeighbors && totalNeighbors > 0 ->
        "La figure $targetFigure en Maison $targetHouse est entourée de figures fastes. " +
          "Elle est soutenue, portée par des influences positives."
      maleficCount == totalNeighbors && totalNeighbors > 0 ->
        "La figure $targetFigure en Maison $targetHouse est encadrée de figures défavorables. " +
          "Soyez prudent — les influences autour d'elle sont lourdes."
      else ->
        "La figure $targetFigure en Maison $targetHouse côtoie des influences mixtes. " +
          "Le bénéfice et le défi se côtoient — à vous de discerner."
    }
  }

  // ============================================================================
  // MIGRATION DU DOMAINE
  // ============================================================================

  /**
   * Décrit où se déplace le significateur du domaine questionné.
   */
  fun domainMigration(
    figureName: String,
    houseNumber: Int,
    repetitions: List<Int>,
    domainName: String,
  ): String {
    if (repetitions.size == 1) {
      return "La figure $figureName demeure en Maison $houseNumber ($domainName). " +
        "Elle est stable, bien ancrée dans son domaine."
    }
    val others = repetitions.filter { it != houseNumber }.joinToString { "M$it" }
    return "La figure $figureName ($domainName) résonne également en $others. " +
      "Votre préoccupation touche plusieurs maisons — elle est reliée à plusieurs aspects de votre vie."
  }

  // ============================================================================
  // TEMPS ET DURÉE
  // ============================================================================

  /**
   * Interprète le délai donné par la direction du Juge.
   */
  fun timingPrediction(
    motion: String,
    delay: String,
  ): String {
    return when (motion) {
      "ENTRANTE" -> "Le délai est en JOURS : $delay. L'action est proche, rapide."
      "SORTANTE" -> "Le délai est en SEMAINES : $delay. Prenez le temps, ne forcez rien."
      "FIXE" -> "Le délai est en MOIS : $delay. Lenteur et stabilité — rien ne presse."
      "MOBILE" -> "Le délai est en ANNÉES : $delay. L'inscription se fait dans le long terme."
      else -> "Le délai est de $delay."
    }
  }

  // ============================================================================
  // UNIFICATION DE TERMINOLOGIE
  // ============================================================================

  /**
   * Unifie la terminologie : "NomOuestAfricain (NomArabe)".
   */
  fun unify(text: String): String = unifyTerms(text)

  /**
   * Alias pour humanize — garde la rétrocompatibilité avec le moteur.
   */
  fun humanize(text: String): String = unify(text)
}
