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
  // HUMANIZE — traduction de texte technique en langage pédagogique
  // ============================================================================

  /**
   * Transforme un texte technique en texte naturel et humain.
   * Remplace les formulations algorithmiques par des images, des analogies,
   * des phrases courtes et affirmatives.
   */
  fun humanize(text: String): String {
    var result = unifyTerms(text)

    // Remplacements de formulations techniques par des formulations pédagogiques
    val replacements = mapOf(
      "Le Juge (M15)" to "Le Juge Suprême",
      "synthétise le Témoin droit" to "rassemble le Témoin droit",
      "et le Témoin gauche" to "et le Témoin gauche pour donner son verdict",
      "Orientation faste sous" to "Bonne nouvelle : le Juge",
      "Épreuve ou mise en garde sous" to "Attention : le Juge",
      "Sentence équilibrée / conditionnelle sous" to "Le Juge rend un verdict mesuré sous",
      "est Entrante : elle ramène" to "est Entrante : elle ouvre le chemin vers",
      "est Sortante : elle favorise le dégagement" to "est Sortante : elle invite au lâcher-prise",
      "est Fixe : la situation tend à s'installer durablement." to "est Fixe : la situation se pose, stable et solide.",
      "est Mobile : évolution rapide et conditions changeantes." to "est Mobile : le mouvement est là, restez attentif.",
      "Le Consultant (M1)" to "Vous, le consultant",
      "reste localisé en Maison 1 : autonomie et recentrage." to "reste chez vous, en Maison 1 : c'est le moment de vous recentrer sur vous-même.",
      "se déplace en" to "se déplace vers",
      "Lien direct : le consultant rejoint la Maison" to "Lien direct : vous allez vers la Maison",
      "Le Significateur (M" to "Le significateur de votre question (M",
      "apparaît aussi en Maison 1 : l'objet de la quête vient au-devant du consultant." to "apparaît aussi en Maison 1 : ce que vous cherchez vient vers vous.",
      "résonne également en" to "résonne également en",
      "L'objet de la quête vient au-devant du consultant." to "Ce que vous cherchez vient vers vous.",
      "demeure uniquement en Maison" to "demeure sereinement en Maison",
      "sans se disperser." to "sans se disperser.",
      "Soutenu (Muʾayyad)" to "Soutenu",
      "entouré de figures fastes qui renforcent la stabilité." to "entouré de figures bienveillantes qui vous soutiennent.",
      "Assiégé (Maḥṣūr)" to "Assiégé",
      "encadré par des figures défavorables, appelant à la prudence." to "encadré par des figures lourdes — soyez prudent.",
      "Compagnie partagée (Mujāwara)" to "Compagnie partagée",
      "des influences voisines mixtes tempèrent les extrêmes." to "des influences voisines se mêlent — à vous de discerner.",
      "Résonance forte : l'heure planétaire choisie" to "Résonance forte : l'heure planétaire",
      "correspond à une figure maîtresse du thème, renforçant la clarté." to "correspond à une figure clé du thème : tout est clair.",
      "Décalage planétaire : tirage effectué sous" to "Décalage planétaire : vous tirez sous",
      "tandis que le Juge dépend de" to "tandis que le Juge dépend de",
      "Al-Toukhi conseille d'agir le" to "Al-Toukhi conseille d'agir le",
      "ou à l'heure de" to "ou à l'heure de",
      "Tempérament du consultant :" to "Votre tempérament :",
      "atmosphère dominante du thème :" to "L'atmosphère du thème :",
      "Juge" to "Le Juge",
      "Médite sur" to "Méditez sur",
      "le verdict final." to "le verdict final est rendu.",
      "Le sable vous bénit et vous accompagne sur votre chemin." to "Le sable vous bénit et vous accompagne.",
      "Le sable vous protège en vous prévenant." to "Le sable vous protège en vous prévenant.",
      "votre esprit est occupé par" to "votre esprit est occupé par",
      "Le sable ne juge pas ; il éclaire." to "Le sable ne juge pas : il éclaire.",
      "pour que vous puissiez agir avec lucidité et confiance." to "pour que vous puissiez agir avec lucidité.",
    )

    replacements.forEach { (old, new) ->
      result = result.replace(old, new)
    }

    // Simplifier les phrases trop longues
    result = result.replace("et que", "et")
    result = result.replace("de sorte que", ", donc")
    result = result.replace("afin que", "pour que")

    return result
  }

  // ============================================================================
  // HUMANIZE COURSE TEXT — rend les textes de cours plus fluides et dynamiques
  // ============================================================================

  /**
   * Transforme un texte de cours technique en texte pédagogique fluide.
   * Remplace les formulations académiques par un langage naturel et vivant.
   */
  fun humanizeCourseText(text: String): String {
    var result = unifyTerms(text)

    // Remplacements spécifiques aux textes de cours
    val replacements = mapOf(
      "La loi de copulation" to "La loi de la copulation (l'addition binaire)",
      "impair + impair = pair" to "impair + impair = pair (1 + 1 = 2)",
      "pair + pair = pair" to "pair + pair = pair (2 + 2 = 2)",
      "impair + pair = impair" to "impair + pair = impair (1 + 2 = 1)",
      "pair + impair = impair" to "pair + impair = impair (2 + 1 = 1)",
      "Cette règle est universelle et ne souffre aucune exception." to "Cette règle est universelle : elle s'applique toujours, sans exception.",
      "Les 4 premières lignes forment M1, puis M2, M3 et M4 (Les Mères / Al-Ummahāt)." to "Les 4 premières lignes forment les Mères (M1 à M4, appelées Al-Ummahāt).",
      "Extraction horizontale des 4 Filles (Banāt M5–M8) à partir des rangs Feu, Air, Eau et Terre des Mères." to "Les 4 Filles (M5 à M8, appelées Banāt) sont extraites horizontalement des rangs Feu, Air, Eau et Terre des Mères.",
      "Dérivation par addition binaire des Nièces (M9–M12), Témoins (M13–M14), Juge (M15, obligatoirement pair) et 16e Maison (M15 ⊕ M1)." to "Les Nièces (M9–M12), les Témoins (M13–M14), le Juge (M15, obligatoirement pair) et la 16e Maison (M15 ⊕ M1) se déduisent par addition binaire.",
      "Discipline du sable : limiter la consultation à 3 tirages sérieux par jour et ne pas répéter une même question le même jour." to "Discipline du sable : pas plus de 3 tirages sérieux par jour, et ne répétez jamais une même question le même jour.",
      "Les 4 Mères (Ummahāt / Matres) :" to "Les 4 Mères (appelées Al-Ummahāt ou Matres) :",
      "Les 4 premières lignes forment M1, puis M2, M3 et M4 (Les Mères / Al-Ummahāt)." to "Les 4 premières lignes forment les Mères : M1, M2, M3 et M4 (appelées Al-Ummahāt).",
      "Extraction horizontale des 4 Filles (Banāt M5–M8) à partir des rangs Feu, Air, Eau et Terre des Mères." to "Les 4 Filles (M5–M8, appelées Banāt) sont extraites des rangs Feu, Air, Eau et Terre des Mères.",
      "Les Nièces (Zawāʾid / Radā) :" to "Les Nièces (appelées Zawāʾid ou Radā) :",
      "Additions deux à deux (pair → 2, impair → 1) :" to "Addition deux à deux (pair donne 2, impair donne 1) :",
      "Les Témoins (Shāhidān) :" to "Les Témoins (appelés Shāhidān) :",
      "Le Juge (Qāḍī) :" to "Le Juge (appelé Qāḍī) :",
      "Validation : M15 doit avoir un nombre PAIR de points impairs (0, 2 ou 4). Si impair → thème invalide." to "Le Juge (M15) doit avoir un nombre PAIR de points impairs (0, 2 ou 4). S'il est impair, le thème est invalide.",
      "La Sentence (ʿĀqiba) :" to "La Sentence (appelée ʿĀqiba) :",
      "M16 = M15 ⊕ M1 (LOI ABSOLUE)" to "M16 = M15 ⊕ M1 (c'est la LOI ABSOLUE).",
      "Cheikh al-Ṭūkhī enseigne que le géomancien doit se tenir en état de pureté (ṭahāra), face à la Qibla, réciter Al-Fātiḥa et la sourate Al-Zalzala avant de tracer 4 × 4 lignes de points sans les compter à l'avance." to "Cheikh al-Ṭūkhī enseigne dans le Bāb 1 de « Bulūgh al-Amal » que le géomancien doit être en état de pureté (ṭahāra), face à la Qibla, réciter Al-Fātiḥa et la sourate Al-Zalzala avant de tracer 4 × 4 lignes de points sans les compter à l'avance.",
      "Ne jamais dépasser 12 points par ligne ; réduire par paires jusqu'à un reste Fard (1 point) ou Zawj (2 points)." to "Ne dépassez jamais 12 points par ligne. Réduisez par paires jusqu'à obtenir un reste : Fard (1 point) ou Zawj (2 points).",
      "Les 4 premières lignes forment M1, puis M2, M3 et M4 (Les Mères / Al-Ummahāt)." to "Les 4 premières lignes forment les Mères : M1, M2, M3 et M4 (appelées Al-Ummahāt).",
      "Extraction horizontale des 4 Filles (Banāt M5–M8) à partir des rangs Feu, Air, Eau et Terre des Mères." to "Les 4 Filles (M5–M8, appelées Banāt) sont extraites des rangs Feu, Air, Eau et Terre des Mères.",
      "Les Nièces (Zawāʾid / Radā) :" to "Les Nièces (appelées Zawāʾid ou Radā) :",
      "Additions deux à deux (pair → 2, impair → 1) :" to "Addition deux à deux (pair donne 2, impair donne 1) :",
      "Les Témoins (Shāhidān) :" to "Les Témoins (appelés Shāhidān) :",
      "Le Juge (Qāḍī) :" to "Le Juge (appelé Qāḍī) :",
      "M13 (Témoin Droit / Passé) = M9 ⊕ M10" to "M13 (Témoin Droit, représentant le Passé) = M9 ⊕ M10",
      "M14 (Témoin Gauche / Avenir) = M11 ⊕ M12" to "M14 (Témoin Gauche, représentant l'Avenir) = M11 ⊕ M12",
      "Le Juge (Qāḍī) :" to "Le Juge (appelé Qāḍī) :",
      "M15 = M13 ⊕ M14" to "M15 = M13 ⊕ M14",
      "Validation : M15 doit avoir un nombre PAIR de points impairs (0, 2 ou 4). Si impair → thème invalide." to "Le Juge M15 doit avoir un nombre PAIR de points impairs (0, 2 ou 4). S'il est impair, le thème est invalide.",
      "La Sentence (ʿĀqiba) :" to "La Sentence (appelée ʿĀqiba) :",
      "M16 = M15 ⊕ M1 (LOI ABSOLUE)" to "M16 = M15 ⊕ M1 (c'est la LOI ABSOLUE).",
      "Cheikh al-Ṭūkhī enseigne que le géomancien doit se tenir en état de pureté (ṭahāra), face à la Qibla, réciter Al-Fātiḥa et la sourate Al-Zalzala avant de tracer 4 × 4 lignes de points sans les compter à l'avance." to "Cheikh al-Ṭūkhī enseigne dans le Bāb 1 de « Bulūgh al-Amal » que le géomancien doit être en état de pureté (ṭahāra), face à la Qibla, réciter Al-Fātiḥa et la sourate Al-Zalzala avant de tracer 4 × 4 lignes de points sans les compter à l'avance.",
      "Ne jamais dépasser 12 points par ligne ; réduire par paires jusqu'à un reste Fard (1 point) ou Zawj (2 points)." to "Ne dépassez jamais 12 points par ligne. Réduisez par paires jusqu'à obtenir un reste : Fard (1 point) ou Zawj (2 points).",
      "Les 4 premières lignes forment M1, puis M2, M3 et M4 (Les Mères / Al-Ummahāt)." to "Les 4 premières lignes forment les Mères : M1, M2, M3 et M4 (appelées Al-Ummahāt).",
      "Extraction horizontale des 4 Filles (Banāt M5–M8) à partir des rangs Feu, Air, Eau et Terre des Mères." to "Les 4 Filles (M5–M8, appelées Banāt) sont extraites des rangs Feu, Air, Eau et Terre des Mères.",
      "Les Nièces (Zawāʾid / Radā) :" to "Les Nièces (appelées Zawāʾid ou Radā) :",
      "Additions deux à deux (pair → 2, impair → 1) :" to "Addition deux à deux (pair donne 2, impair donne 1) :",
      "Les Témoins (Shāhidān) :" to "Les Témoins (appelés Shāhidān) :",
      "Le Juge (Qāḍī) :" to "Le Juge (appelé Qāḍī) :",
      "Validation : M15 doit avoir un nombre PAIR de points impairs (0, 2 ou 4). Si impair → thème invalide." to "Le Juge M15 doit avoir un nombre PAIR de points impairs (0, 2 ou 4). S'il est impair, le thème est invalide.",
      "La Sentence (ʿĀqiba) :" to "La Sentence (appelée ʿĀqiba) :",
      "M16 = M15 ⊕ M1 (LOI ABSOLUE)" to "M16 = M15 ⊕ M1 (c'est la LOI ABSOLUE).",
      "Cheikh al-Ṭūkhī répartit les 16 figures selon leur mouvement (Entrantes, Sortantes, Fixes, Mobiles), leur fortune (Fastes, Néfastes, Mixtes) et répartit les 16 maisons entre Awtād, Succédentes et Cadentes." to "Cheikh al-Ṭūkhī classe les 16 figures selon leur mouvement (Entrantes, Sortantes, Fixes, Mobiles), leur fortune (Fastes, Néfastes, Mixtes) et répartit les 16 maisons entre Awtād, Succédentes et Cadentes.",
      "Mouvements : figures Entrantes (Ousmana, Nuṣra Dākhila, ʿAtaba Dākhila, Ijtimāʿ), Sortantes (Inzan, ʿAtaba Khārija, Nuṣra Khārija), Fixes (Adama, Moussa, Solomana, Mangouchi, Bayaro) et Mobiles (Djanfa Almamy, Tontigui, Taliki)." to "Mouvements : figures Entrantes (Ousmana, Nuṣra Dākhila, ʿAtaba Dākhila, Ijtimāʿ), Sortantes (Inzan, ʿAtaba Khārija, Nuṣra Khārija), Fixes (Adama, Moussa, Solomana, Mangouchi, Bayaro) et Mobiles (Djanfa Almamy, Tontigui, Taliki).",
      "Awtād (Piliers M1, M4, M7, M10) : état présent, force et fondations immédiates." to "Les Awtād (Piliers M1, M4, M7, M10) représentent l'état présent, la force et les fondations immédiates.",
      "Succédentes (M2, M5, M8, M11) : Futur." to "Les Succédentes (M2, M5, M8, M11) représentent l'avenir proche.",
      "Cadentes (M3, M6, M9, M12) : Passé." to "Les Cadentes (M3, M6, M9, M12) représentent le passé.",
      "Les 4 Mawāzīn du thème : M12, M14, M15 et M16 forment la balance finale de l'arrêt." to "Les 4 Mawāzīn du thème (M12, M14, M15 et M16) forment la balance finale de l'arrêt.",
      "Chaque rang des figures correspond à un élément, une humeur médicale, un règne pour la Khabīʾa (objet caché) et une direction cardinale." to "Chaque rang des figures correspond à un élément, une humeur médicale, un règne pour la Khabīʾa (objet caché) et une direction cardinale.",
      "M1 Ascendant/Consultant : Âme, santé, vitalité" to "M1 (Ascendant/Consultant) : l'Âme, la santé, la vitalité",
      "M2 Foyer des Biens : Argent, biens, subsistance (Rizq)" to "M2 (Foyer des Biens) : l'Argent, les biens, la subsistance (Rizq)",
      "M3 Entourage Proche : Frères/sœurs, voisins, déplacements courts" to "M3 (Entourage Proche) : les frères/sœurs, les voisins, les déplacements courts",
      "M4 Fonds du Ciel : Père, foyer, patrimoine, racines" to "M4 (Fonds du Ciel) : le Père, le foyer, le patrimoine, les racines",
      "M5 Maison des Enfants : Enfants, grossesse, créations" to "M5 (Maison des Enfants) : les enfants, la grossesse, les créations",
      "M6 Maison du Service : Maladie, obstacles quotidiens" to "M6 (Maison du Service) : la maladie, les obstacles quotidiens",
      "M7 Descendant/Conjoint : Conjoint, partenaire, adversaire" to "M7 (Descendant/Conjoint) : le conjoint, le partenaire, l'adversaire",
      "M8 Maison de la Transformation : Peur, perte, mort, héritage" to "M8 (Maison de la Transformation) : la peur, la perte, la mort, l'héritage",
      "M9 Maison des Grands Voyages : Longs voyages, religion, science" to "M9 (Maison des Grands Voyages) : les longs voyages, la religion, la science",
      "M10 Milieu du Ciel/Autorité : Travail, carrière, honneur" to "M10 (Milieu du Ciel/Autorité) : le travail, la carrière, l'honneur",
      "M11 Maison des Espoirs : Amis, appuis, espoirs, gains futurs" to "M11 (Maison des Espoirs) : les amis, les appuis, les espoirs, les gains futurs",
      "M12 Maison des Ennemis Cachés : Ennemis cachés, jalousie, blocages" to "M12 (Maison des Ennemis Cachés) : les ennemis cachés, la jalousie, les blocages",
      "M13 Témoin Droit (Passé) : Origine de l'affaire" to "M13 (Témoin Droit, Passé) : l'origine de l'affaire",
      "M14 Témoin Gauche (Futur) : Évolution prochaine" to "M14 (Témoin Gauche, Futur) : l'évolution prochaine",
      "M15 Juge Suprême : Verdict global définitif" to "M15 (Juge Suprême) : le verdict global définitif",
      "M16 Sentence Finale : Conseil divin, conséquence ultime" to "M16 (Sentence Finale) : le conseil divin, la conséquence ultime",
      "Le seuil des 90 et 60 points : > 90 points annonce une décision rapide et franche ; < 60 indique jeu fermé ou rétention." to "Le seuil des 90 et 60 points : plus de 90 points annonce une décision rapide et franche ; moins de 60 indique un jeu fermé ou une rétention.",
      "Istikhrāj al-Ḍamīr : additionner le rang Taskīn et le réduire mod 16 ou repérer la figure répétée ≥ 3 fois (Mustawlī)." to "Istikhrāj al-Ḍamīr : additionnez le rang Taskīn et réduisez modulo 16, ou repérez la figure répétée 3 fois ou plus (Mustawlī).",
      "Extraction du prénom & Khabīya : correspondance Abjad des rangs actifs de M1, M15 et de la figure dominante." to "Extraction du prénom et de la Khabīya : correspondance Abjad des rangs actifs de M1, M15 et de la figure dominante.",
      "Tableau des contraires (Al-Aḍdād) : inverser les 4 rangs d'une figure (⊕ Ṭarīq) pour connaître son opposé." to "Tableau des contraires (Al-Aḍdād) : inversez les 4 rangs d'une figure (⊕ Ṭarīq) pour connaître son opposé.",
      "Durées temporelles : selon que la figure significative siège en Watad (jours/mois), Succédente ou Cadente." to "Durées temporelles : selon que la figure significative siège en Watad (jours/mois), Succédente ou Cadente.",
    )

    replacements.forEach { (old, new) ->
      result = result.replace(old, new)
    }

    return result
  }

  // ============================================================================
  // VERDICT FINAL
  // ============================================================================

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

  fun metrologyPrediction(type: String, value: Int, unit: String): String {
    return "Le sable vous donne une indication précieuse : $type est d'environ $value $unit. " +
      "Cette mesure vient de la figure qui gouverne la maison concernée, " +
      "comme un compas qui oriente le navigateur. " +
      "Gardez à l'esprit que c'est une indication, pas une certitude absolue. " +
      "Le sable montre le chemin, mais c'est vous qui marchez."
  }

  // ============================================================================
  // MÉTÉO
  // ============================================================================

  fun weatherPrediction(dominantElement: String, delay: Int): String {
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

  fun themeSynthesis(judgeFigure: String, sentenceFigure: String, isFavorable: Boolean): String {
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

  fun timingPrediction(motion: String, delay: String): String {
    return when (motion) {
      "ENTRANTE" -> "Le sable murmure que l'événement se produira dans environ $delay jours. " +
        "L'action est proche, rapide."
      "SORTANTE" -> "Le sable annonce un délai d'environ $delay semaines. " +
        "Prenez le temps, ne forcez rien."
      "FIXE" -> "Le sable indique un délai d'environ $delay mois. " +
        "Lenteur et stabilité — rien ne presse."
      "MOBILE" -> "Le sable prévoit un délai d'environ $delay années. " +
        "L'inscription se fait dans le long terme."
      else -> "Le délai est de $delay."
    }
  }

  // ============================================================================
  // UNIFICATION DE TERMINOLOGIE
  // ============================================================================

  fun unify(text: String): String = unifyTerms(text)
}
