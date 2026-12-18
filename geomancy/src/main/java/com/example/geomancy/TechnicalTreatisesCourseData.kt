package com.example.geomancy

/**
 * Cours N° 15 à N° 17 — traductions françaises « FR-Complet » :
 * Shaklas et Taskîns, Sakira / Chaquilat / Sacla, The Art of Geomancy (Meade Layne).
 * Nomenclature projet : noms ouest-africains canoniques (Nom Ouest-Africain (Nom Arabe)).
 */
private fun trTech(text: String): String = HumanTranslationLayer.humanizeCourseText(text)

private fun techSection(
  ref: String,
  heading: String,
  body: String,
  arabic: String = "",
  table: String = "",
  aids: List<String> = emptyList(),
): CourseLessonSection =
  CourseLessonSection(
    lessonRef = trTech(ref),
    heading = trTech(heading),
    arabicTerms = trTech(arabic),
    body = trTech(body),
    keyFormulaOrTable = trTech(table),
    visualAids = aids.map { trTech(it) },
  )

// ============================================================================
// LIVRE 15 — Shaklas et Taskîns
// ============================================================================

val shaklasTaskinsCourseBook: CourseBook =
  CourseBook(
    id = trTech("book_15_shaklas_taskins"),
    orderIndex = 15,
    levelBadge = trTech("Cours N° 15 · Techniques avancées"),
    frenchTitle = trTech("Shaklas et Taskîns — Pivots, Ḍamīr et Vérification"),
    arabicTitle = trTech("الشاكلة والتسكين"),
    author = trTech("Compilation (Bulūgh al-Amal, Salernus, Aide, Meade Layne, Al-Fulk)"),
    editionOrManuscript = trTech("Shaklas-Taskins-FR-Complet.md · sources locales vérifiées"),
    totalPagesOrFolios = trTech("10 sections · tables de taskîns"),
    accentElement = Element.FIRE,
    overview =
      trTech(
        "Dix sections techniques issues des sources locales vérifiées : hiérarchie des témoins, pivots, voisins et déchus, " +
          "Juge et Balance, quatre natures et directions, extraction du ḍamīr, regard et parole, taskîns, " +
          "vérification par al-Zanātī, Abdaḥ, Bazdaḥ, Abqaġ et les planètes, enfin Profit et Inversion. " +
          "Chaque voie est conservée sans en écarter aucune, y compris lorsqu'elles divergent."
      ),
    modules =
      listOf(
        CourseModule(
          id = trTech("m15_1_temoins_pivots_natures"),
          moduleNumber = trTech("Module 15.1"),
          bookCitation = trTech("Shaklas-Taskins-FR-Complet.md · compilation de sources locales vérifiées"),
          chapterRef = trTech("Sections 1 à 5 · Témoins, pivots, Juge, natures et directions"),
          title = trTech("Témoins, pivots, natures et directions"),
          summary =
            trTech(
              "Les sections 1 à 5 posent la charpente du thème : témoins, pivots (maisons 1, 4, 7, 10), voisins (2, 5, 8, 11), " +
                "déchus (3, 6, 9, 12), Juge, Balance et Issue de l'issue. Elles exposent les quatre natures et les directions."
            ),
          classicalRules =
            listOf(
              trTech("Les Pivots sont les maisons 1, 4, 7 et 10 : ils donnent la force et la fondation du thème."),
              trTech("Les Voisins sont les maisons 2, 5, 8 et 11 : ils montrent ce qui entoure et soutient."),
              trTech("Les Déchus sont les maisons 3, 6, 9 et 12 : ils indiquent ce qui échappe et se perd."),
              trTech("Le Juge est la figure de synthèse ; la Balance et l'Issue de l'issue (figure 16) complètent la sentence."),
              trTech("Quatre natures : feu (bile jaune), air (sang), eau (pituite), terre (bile noire), avec leurs directions propres."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trTech("Taliki (الطريق) — figure de la voie et des déplacements, souvent issue du calcul.")),
              CourseFigureFocus(14, trTech("Djanfa Almami (الجودلة) — figure du Juge et des retournements.")),
              CourseFigureFocus(1, trTech("Adama (اللحيان) — figure de la Maison I, représentant le demandeur.")),
              CourseFigureFocus(15, trTech("Badra Ali (الاجتماع) — figure de l'équilibre et de la Balance.")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "15.1.1",
                "Les témoins",
                "Le thème repose sur des témoins qui garantissent la cohérence du tirage. " +
                  "La source les expose avant de passer aux pivots et aux déchus. " +
                  "Le témoin droits et gauche sont lus ensemble, en lien avec le Juge."
              ),
              techSection(
                "15.1.2",
                "Pivots, voisins et déchus",
                "Les maisons sont réparties en trois séries de quatre : " +
                  "Pivots (1, 4, 7, 10), Voisins (2, 5, 8, 11), Déchus (3, 6, 9, 12). " +
                  "Cette division permet de savoir immédiatement où porter le regard : " +
                  "force et fondation dans les pivots, soutien dans les voisins, perte ou fuite dans les déchus.",
                table = trTech("Pivots : 1, 4, 7, 10 · Voisins : 2, 5, 8, 11 · Déchus : 3, 6, 9, 12"),
              ),
              techSection(
                "15.1.3",
                "Le Juge, la Balance et l'Issue de l'issue",
                "Le Juge (figure 15 du thème) est la figure de synthèse. " +
                  "La Balance et l'Issue de l'issue (figure 16) interviennent comme instances de contrôle et d'aboutissement. " +
                  "La source précise que ces figures doivent être lues dans l'ordre du thème, sans en isoler une seule.",
                table = trTech("Juge = figure 15 · Issue de l'issue = figure 16"),
              ),
              techSection(
                "15.1.4",
                "Quatre natures et directions",
                "Les figures se répartissent selon quatre natures : feu (bile jaune), air (sang), eau (pituite), terre (bile noire). " +
                  "À chaque nature correspond une direction : Orientales, Occidentales, Septentrionales, Méridionales. " +
                  "Le schéma imprimé des directions n'est pas reproductible dans la conversion : il est signalé [schéma non reproduit].",
                table = trTech("Feu = bile jaune · Air = sang · Eau = pituite · Terre = bile noire"),
                aids = listOf(trTech("Schéma des directions : [schéma non reproduit]")),
              ),
            ),
        ),
        CourseModule(
          id = trTech("m15_2_damir_taskins_verification"),
          moduleNumber = trTech("Module 15.2"),
          bookCitation = trTech("Shaklas-Taskins-FR-Complet.md · compilation de sources locales vérifiées"),
          chapterRef = trTech("Sections 6 à 9 · Ḍamīr, regard, taskîns et vérification"),
          title = trTech("Extraction du ḍamīr, taskîns et vérification"),
          summary =
            trTech(
              "Les sections 6 à 9 exposent plusieurs voies d'extraction du ḍamīr, le regard du regard, la parole de la parole et l'air de l'air, " +
                "la structure des taskîns (cercle, élément, lettre, planète) et leur méthode de vérification " +
                "par al-Zanātī, Abdaḥ, Bazdaḥ, Abqaġ et les planètes."
            ),
          classicalRules =
            listOf(
              trTech("Extraction du ḍamīr : plusieurs voies sont conservées, par exemple le compte des mères mod 12, M1 × M13 puis M5 × M14, le feu de 3/7/11/15, la somme mod 12, M8 × M15, sahm al-ghayb (M9) + sahm bonheur (M11), la marche de la Balance et Abdaḥ."),
              trTech("Le regard du regard, la parole de la parole et l'air de l'air prolongent la lecture de la figure obtenue."),
              trTech("Chaque taskîn se lit en quatre niveaux : cercle (1er), élément (2e), lettre (3e), planète (4e)."),
              trTech("La vérification confronte les résultats d'al-Zanātī, d'Abdaḥ, de Bazdaḥ, d'Abqaġ et des planètes ; les divergences sont conservées."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(4, trTech("Moussa (الجماعة) — figure fréquemment extraite comme ḍamīr de synthèse.")),
              CourseFigureFocus(11, trTech("Nouhoun (النصرة الداخلة) — figure de fortune entrante dans les voies du ḍamīr.")),
              CourseFigureFocus(9, trTech("Bayada / Bayaro / Idrissa (البياض) — figure du sahm al-ghayb (M9) dans une des voies.")),
              CourseFigureFocus(8, trTech("Lomara (الحمرة) — figure du sahm bonheur (M11) dans une des voies.")),
              CourseFigureFocus(2, trTech("Ousmana (القبض الداخل) — figure clé de l'issue et des voies d'Abdaḥ.")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "15.2.1",
                "Les voies d'extraction du ḍamīr",
                "Le ḍamīr (l'intention cachée) s'extrait par plusieurs procédés qui ne donnent pas toujours la même figure. " +
                  "La source énumère : le compte des mères modulo 12 ; M1 × M13, puis M5 × M14 ; le feu de 3/7/11/15 ; " +
                  "la somme modulo 12 ; M8 × M15 ; le sahm al-ghayb (M9) additionné au sahm bonheur (M11) ; " +
                  "la marche de la Balance ; et Abdaḥ. " +
                  "Toutes ces voies sont présentées comme valables ; le praticien les confronte plutôt que d'en éliminer une.",
                table = trTech("Voies principales : mères mod 12 · M1×M13 puis M5×M14 · feu 3/7/11/15 · somme mod 12 · M8×M15 · M9+M11 (sahm al-ghayb + sahm bonheur) · Balance · Abdaḥ"),
              ),
              techSection(
                "15.2.2",
                "Le regard, la parole et l'air",
                "Le regard du regard, la parole de la parole et l'air de l'air désignent trois modalités de lecture complémentaires. " +
                  "Elles relient la figure extraite aux figures voisines et à leur environnement. " +
                  "La source les présente comme des lectures de vérification, non comme des figures nouvelles.",
                aids = listOf(trTech("Schéma regard / parole / air : [schéma non reproduit]")),
              ),
              techSection(
                "15.2.3",
                "Les taskîns",
                "Un taskîn est une grille d'ordre fixe des seize figures. " +
                  "Chaque figure y est lue en quatre niveaux : cercle (1er niveau), élément (2e niveau), lettre (3e niveau), planète (4e niveau). " +
                  "La source donne plusieurs taskîns (notamment al-Ṭabīʿa, Ḥurūf, Aḍdād, Suknā, Bazdaḥ, Abdaḥ).",
                table = trTech("Niveaux du taskîn : 1 cercle · 2 élément · 3 lettre · 4 planète"),
              ),
              techSection(
                "15.2.4",
                "Vérification par les taskîns",
                "Le calcul de vérification s'appuie sur al-Zanātī, Abdaḥ, Bazdaḥ, Abqaġ et les planètes. " +
                  "Abdaḥ additionne les poids 1, 2, 4, 8 des rangs marqués 1 ; Bazdaḥ utilise 2, 7, 4, 8. " +
                  "Si le total dépasse 16, on retranche 16. " +
                  "Les résultats divergents sont conservés et signalés comme provenant de méthodes différentes.",
                table = trTech("Abdaḥ : poids 1-2-4-8 · Bazdaḥ : poids 2-7-4-8 · réduction mod 16"),
              ),
            ),
        ),
        CourseModule(
          id = trTech("m15_3_profit_inversion"),
          moduleNumber = trTech("Module 15.3"),
          bookCitation = trTech("Shaklas-Taskins-FR-Complet.md · compilation de sources locales vérifiées"),
          chapterRef = trTech("Section 10 · Profit et Inversion"),
          title = trTech("Profit et Inversion"),
          summary =
            trTech(
              "La dernière section expose le calcul du Profit (48 lettres) et de l'Inversion : " +
                "les rangs 9 à 12 sont mis en rapport avec les Mères, et l'issue se lit via les figures 4, 14 et 15, avec Ousmana."
            ),
          classicalRules =
            listOf(
              trTech("Le Profit se compte sur 48 lettres et se lit en relation avec les quatre Mères."),
              trTech("Les rangs 9 à 12 sont spécialement examinés avec les Mères pour l'Inversion."),
              trTech("L'issue est déterminée par les figures 4, 14 et 15, en lien avec Ousmana."),
              trTech("Profit et Inversion ne remplacent pas le Juge : ils précisent la direction de la réponse."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(4, trTech("Moussa (الجماعة) — figure 4, intervenant dans le calcul de l'issue.")),
              CourseFigureFocus(14, trTech("Djanfa Almami (الجودلة) — figure 14, intervenant dans l'issue.")),
              CourseFigureFocus(15, trTech("Badra Ali (الاجتماع) — figure 15, intervenant dans l'issue.")),
              CourseFigureFocus(2, trTech("Ousmana (القبض الداخل) — figure associée à l'issue du Profit.")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "15.3.1",
                "Le Profit : compte des 48 lettres",
                "Le Profit se calcule sur 48 lettres, en rapport avec les quatre Mères. " +
                  "Le procédé associe les lettres des noms et les rangs des figures pour obtenir un indicateur de profit ou de perte. " +
                  "La source donne les règles de calcul sans schéma reproductible."
              ),
              techSection(
                "15.3.2",
                "L'Inversion et l'issue",
                "L'Inversion s'appuie sur les rangs 9 à 12 mis en rapport avec les Mères. " +
                  "L'issue se lit ensuite par les figures 4, 14 et 15, avec Ousmana. " +
                  "On confronte le Profit, l'Inversion et le Juge pour formuler la conclusion.",
                table = trTech("Issue : figures 4, 14, 15 + Ousmana · Inversion : rangs 9–12 avec les Mères"),
              ),
            ),
        ),
      ),
  )

// ============================================================================
// LIVRE 16 — Sakira, Chaquilat et Sacla
// ============================================================================

val sakiraChaquilatCourseBook: CourseBook =
  CourseBook(
    id = trTech("book_16_sakira"),
    orderIndex = 16,
    levelBadge = trTech("Cours N° 16 · Divination appliquée"),
    frenchTitle = trTech("Sakira, Chaquilat et Sacla — Pratiques Ouest-Africaines"),
    arabicTitle = trTech("الساكيرا والشاقيلات"),
    author = trTech("Kaïtina, Mamou Kissima Diarra, Mamadou Coulibaly (compilation)"),
    editionOrManuscript = trTech("Sakira-Chaquilat-Sacla-Sources-FR-Complet.md · Scribd 709143429 & 723924527"),
    totalPagesOrFolios = trTech("5 sections · tables de maisons et durées"),
    accentElement = Element.WATER,
    overview =
      trTech(
        "La sakira (procédé de détection rapide du signe qui parle), les saclas nommés de Mamou Kissima Diarra (Livre IV), " +
          "les vingt-trois chaquilat opérationnels de Mamadou Coulibaly (Koutiala) avec leurs durées, " +
          "la table des seize shaklas et les douze regroupements nommés. " +
          "Le terme chaquila / sacla désigne un regroupement de maisons ou de figures, non une figure unique."
      ),
    modules =
      listOf(
        CourseModule(
          id = trTech("m16_1_sakira_kaitina"),
          moduleNumber = trTech("Module 16.1"),
          bookCitation = trTech("Sakira-Chaquilat-Sacla-Sources-FR-Complet.md · tradition de Kaïtina"),
          chapterRef = trTech("Section 1 · La sakira selon Kaïtina"),
          title = trTech("La sakira selon Kaïtina"),
          summary =
            trTech(
              "Kaïtina utilise dix maisons pour la sakira et les répartit en trois groupes. " +
                "Il distingue la foroba sakira (sakira publique) de la sakira secrète. " +
                "L'exemple du mariage croise les maisons VII et III ; le point de l'intention se calcule par la somme des rangées impaires de M1–M12 modulo 12."
            ),
          classicalRules =
            listOf(
              trTech("Maisons utilisables pour la sakira : I, III, VII, VIII, IX, X, XI, XII, XIV, XV."),
              trTech("Trois groupes : XI, XV, III, VII · I, XII, VIII, IX · VIII, X, XII, XIV."),
              trTech("Foroba sakira (sakira des maisons communes) et sakira secrète se distinguent par le nombre de maisons et l'usage."),
              trTech("Exemple du mariage : Maison VII et Maison III ; on combine XV et XI."),
              trTech("Point de l'intention : somme des rangées impaires de M1 à M12, réduite modulo 12."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(8, trTech("Lomara (الحمرة) — figure du mariage (Maison VII) dans l'exemple de Kaïtina.")),
              CourseFigureFocus(1, trTech("Adama (اللحيان) — figure de la Maison III dans l'exemple du mariage.")),
              CourseFigureFocus(9, trTech("Bayada / Bayaro / Idrissa (البياض) — figure de la sakira secrète.")),
              CourseFigureFocus(15, trTech("Badra Ali (الاجتماع) — figure liée à la Maison XV, interrogée avec la Maison XI.")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "16.1.1",
                "Définition et maisons utiles",
                "La sakira est un procédé de détection rapide du « signe qui parle ». " +
                  "Kaïtina retient dix maisons : I, III, VII, VIII, IX, X, XI, XII, XIV et XV. " +
                  "Elle relève d'un savoir expérimenté : le maître choisit mentalement les figures et les maisons avant de conclure.",
                table = trTech("Maisons de la sakira (Kaïtina) : I · III · VII · VIII · IX · X · XI · XII · XIV · XV"),
              ),
              techSection(
                "16.1.2",
                "Les trois groupes de maisons",
                "Les dix maisons se répartissent en trois groupes de travail : " +
                  "Premier groupe : XI, XV, III, VII. Deuxième groupe : I, XII, VIII, IX. Troisième groupe : VIII, X, XII, XIV. " +
                  "La maison VIII figure dans deux groupes ; cette superposition est signalée telle quelle dans la source.",
                table = trTech("Groupe 1 : XI, XV, III, VII · Groupe 2 : I, XII, VIII, IX · Groupe 3 : VIII, X, XII, XIV"),
              ),
              techSection(
                "16.1.3",
                "Foroba sakira et sakira secrète",
                "La foroba sakira est la sakira usuelle, pratiquée avec les maisons communes. " +
                  "La sakira secrète est réservée à des questions plus délicates ou à des praticiens initiés. " +
                  "Le terme « sakira » désigne la méthode ; il ne faut pas le confondre avec la shakla (figure)."
              ),
              techSection(
                "16.1.4",
                "Exemple du mariage et point de l'intention",
                "Pour une question de mariage, Kaïtina interroge la Maison VII (conjoint) et la Maison III (proches, frères). " +
                  "Il croise ensuite la Maison XV et la Maison XI. " +
                  "Le point de l'intention s'obtient en faisant la somme des rangées impaires des figures M1 à M12, puis en réduisant modulo 12. " +
                  "La maison désignée par le reste indique où se porte l'intention.",
                table = trTech("Mariage : Maison VII + Maison III ; XV × XI · PI = somme des rangs impairs de M1–M12 mod 12"),
              ),
            ),
        ),
        CourseModule(
          id = trTech("m16_2_saclas_diarra"),
          moduleNumber = trTech("Module 16.2"),
          bookCitation = trTech("Sakira-Chaquilat-Sacla-Sources-FR-Complet.md · Mamou Kissima Diarra, Livre IV (Scribd 709143429)"),
          chapterRef = trTech("Section 2 · Les saclas nommés — Mamou Kissima Diarra, Livre IV"),
          title = trTech("Les saclas nommés de Mamou Kissima Diarra"),
          summary =
            trTech(
              "Diarra (Livre IV) décrit dix-sept saclas nommés, chacun associé à des maisons précises : " +
                "Chemin de la vie, Maladie, Origine de la maladie, Alléger la douleur, Genre de maladie, Remède, Mariage, Vol, " +
                "Travail, Amour, Trente, Tiai bissaba, Tou bissimilaye, Yiri, Rapprocher HAWA / MOUSSA."
            ),
          classicalRules =
            listOf(
              trTech("Un sacla (chaquila) est un regroupement de maisons ou de figures appliqué à un thème précis."),
              trTech("Maladie : maisons 6, 10, 14 ; Origine de la maladie : maisons 4, 5, 6, 8."),
              trTech("Remède : maisons 1, 4, 7, 10 ; Vol : maisons 1, 4, 7, 10."),
              trTech("Travail : maisons 6 et 13 ; Amour : maisons 5 et 13."),
              trTech("Les saclas Tiai bissaba, Tou bissimilaye, Yiri et Rapprocher HAWA / MOUSSA possèdent leurs variantes propres, conservées comme dans la source."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(1, trTech("Adama (اللحيان) — figure du sacla du Remède (maison 1).")),
              CourseFigureFocus(9, trTech("Bayada / Bayaro / Idrissa (البياض) — figure des saclas de maladie et de guérison.")),
              CourseFigureFocus(13, trTech("Tontigui Garya (النقي الخد) — figure liée au travail (maison 13).")),
              CourseFigureFocus(4, trTech("Moussa (الجماعة) — figure du sacla Rapprocher HAWA / MOUSSA.")),
              CourseFigureFocus(14, trTech("Djanfa Almami (الجودلة) — figure associée au sacla de la maladie (maison 14).")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "16.2.1",
                "Les saclas de la maladie",
                "Diarra décrit plusieurs saclas médicaux : Maladie (maisons 6, 10, 14), Origine de la maladie (4, 5, 6, 8), " +
                  "Alléger la douleur, Genre de maladie, Remède (1, 4, 7, 10). " +
                  "Chaque sacla se lit en croisant les figures des maisons indiquées. " +
                  "Le Remède reprend la série des pivots (1, 4, 7, 10), ce qui souligne la force attendue du traitement.",
                table = trTech("Maladie : 6, 10, 14 · Origine : 4, 5, 6, 8 · Remède : 1, 4, 7, 10"),
              ),
              techSection(
                "16.2.2",
                "Mariage, Vol, Travail et Amour",
                "Le sacla du Mariage examine la relation et ses maisons ; le Vol reprend les maisons 1, 4, 7, 10 pour retrouver l'objet ou l'auteur. " +
                  "Le Travail associe les maisons 6 et 13 ; l'Amour associe les maisons 5 et 13. " +
                  "Ces croisements permettent de préciser la question sans multiplier les tirages.",
                table = trTech("Mariage : maisons du couple · Vol : 1, 4, 7, 10 · Travail : 6 & 13 · Amour : 5 & 13"),
              ),
              techSection(
                "16.2.3",
                "Saclas divers et variantes",
                "D'autres saclas sont nommés : Chemin de la vie, Trente, Tiai bissaba (avec variantes), Tou bissimilaye, Yiri, " +
                  "Rapprocher HAWA / MOUSSA. " +
                  "La source mentionne leurs variantes sans toutes les détailler ; " +
                  "le cours conserve les noms et les rattachements tels quels, sans compléter les cases illisibles."
              ),
            ),
        ),
        CourseModule(
          id = trTech("m16_3_chaquilat_coulibaly"),
          moduleNumber = trTech("Module 16.3"),
          bookCitation = trTech("Sakira-Chaquilat-Sacla-Sources-FR-Complet.md · Mamadou Coulibaly, Koutiala (Scribd 723924527)"),
          chapterRef = trTech("Section 3 · Les chaquilat opérationnels — Mamadou Coulibaly (pp. 50–94)"),
          title = trTech("Les vingt-trois chaquilat de Mamadou Coulibaly"),
          summary =
            trTech(
              "Coulibaly (Koutiala) présente vingt-trois chaquilat opérationnels aux pages 50 à 94, " +
                "puis une table de durées (p. 95) attribuées aux figures : Djanfa Almami 1 jour, Adama 3 jours, Malidjou 5 jours, " +
                "Bayada 10 jours, Tontigui Garya 15 jours, Lawsana 21 jours."
            ),
          classicalRules =
            listOf(
              trTech("Chaquila / sacla = regroupement de maisons ou de figures, non une figure unique."),
              trTech("Les vingt-trois chaquilat de Coulibaly sont des modes opératoires appliqués à des questions concrètes."),
              trTech("Durées : Djanfa Almami 1 jour, Adama 3 jours, Malidjou 5 jours, Bayada 10 jours, Tontigui Garya 15 jours, Lawsana 21 jours."),
              trTech("Ces durées sont des indications de délai, rattachées à la figure significative du thème."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(14, trTech("Djanfa Almami (الجودلة) — durée 1 jour (Coulibaly, p. 95).")),
              CourseFigureFocus(1, trTech("Adama (اللحيان) — durée 3 jours.")),
              CourseFigureFocus(12, trTech("Malidjou (العتبة الداخلة) — durée 5 jours.")),
              CourseFigureFocus(9, trTech("Bayada / Bayaro / Idrissa (البياض) — durée 10 jours.")),
              CourseFigureFocus(13, trTech("Tontigui Garya (النقي الخد) — durée 15 jours.")),
              CourseFigureFocus(5, trTech("Lawsana (العتبة الخارجة) — durée 21 jours.")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "16.3.1",
                "Les vingt-trois chaquilat opérationnels",
                "Les pages 50 à 94 du traité de Coulibaly décrivent vingt-trois chaquilat opérationnels. " +
                  "Chacun indique les maisons à considérer, les combinaisons de figures et la manière de conclure. " +
                  "Le terme chaquila désigne ici un regroupement opératoire, jamais une figure isolée. " +
                  "La conversion n'a pas pu restituer le détail de chacun des vingt-trois chaquilat : le volume PDF reste la référence."
              ),
              techSection(
                "16.3.2",
                "Table des durées",
                "La page 95 donne une table de durées associées aux figures : " +
                  "Djanfa Almami 1 jour, Adama 3 jours, Malidjou 5 jours, Bayada 10 jours, Tontigui Garya 15 jours, Lawsana 21 jours. " +
                  "Ces durées servent à évaluer le délai d'accomplissement d'une affaire ou l'échéance d'une réponse.",
                table =
                  "Djanfa Almami → 1 jour · Adama → 3 jours · Malidjou → 5 jours · " +
                    "Bayada → 10 jours · Tontigui Garya → 15 jours · Lawsana → 21 jours",
              ),
            ),
        ),
        CourseModule(
          id = trTech("m16_4_tables_regroupements"),
          moduleNumber = trTech("Module 16.4"),
          bookCitation = trTech("Sakira-Chaquilat-Sacla-Sources-FR-Complet.md · tables locales vérifiées"),
          chapterRef = trTech("Sections 4–5 · Les seize shaklas et les douze regroupements nommés"),
          title = trTech("Table des seize shaklas et douze regroupements nommés"),
          summary =
            trTech(
              "Le corpus local donne la table des seize shaklas (figures) et douze regroupements nommés : " +
                "Awtād, Taskīn al-Ṭabīʿa, Ḥurūf, Abjad, Bazdaḥ, Zanātī, Ayifġaʿ, Abdaḥ, Abqaġ, cercle/nombre, mélange/planète, al-Mumāzaja."
            ),
          classicalRules =
            listOf(
              trTech("Shakla (pluriel shaklas) = figure géomantique ; à ne pas confondre avec chaquila / sacla = regroupement."),
              trTech("Les seize shaklas sont les seize figures canoniques de quatre rangs de points."),
              trTech("Les douze regroupements nommés organisent les figures selon des critères (piliers, nature, lettres, abjad, poids, cercle, planètes, mélange)."),
              trTech("Chaque regroupement garde son nom et son usage d'origine ; aucun n'est éliminé."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trTech("Taliki (الطريق) — shakla de la voie (1111).")),
              CourseFigureFocus(4, trTech("Moussa (الجماعة) — shakla de l'assemblée (2222).")),
              CourseFigureFocus(11, trTech("Nouhoun (النصرة الداخلة) — shakla de la victoire entrante (2211).")),
              CourseFigureFocus(10, trTech("Kalalaw (النصرة الخارجة) — shakla de la victoire sortante (1122).")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "16.4.1",
                "Les seize shaklas (figures)",
                "La table des seize shaklas donne pour chaque figure son nom canonique et son code de quatre rangs : " +
                  "1111 Taliki, 2222 Moussa, 1222 Adama, 2121 Ousmana, 1212 Inzan, 1112 Lawsana, 1221 Solomana, 2221 Mangouchi, " +
                  "2122 Lomara, 2212 Bayada / Bayaro / Idrissa, 1122 Kalalaw, 2211 Nouhoun, 2111 Malidjou, 1211 Tontigui Garya, " +
                  "1121 Djanfa Almami, 2112 Badra Ali.",
                table =
                  "1111 Taliki · 2222 Moussa · 1222 Adama · 2121 Ousmana · 1212 Inzan · 1112 Lawsana · 1221 Solomana · " +
                    "2221 Mangouchi · 2122 Lomara · 2212 Bayada / Bayaro / Idrissa · 1122 Kalalaw · 2211 Nouhoun · " +
                    "2111 Malidjou · 1211 Tontigui Garya · 1121 Djanfa Almami · 2112 Badra Ali",
              ),
              techSection(
                "16.4.2",
                "Les douze regroupements nommés",
                "Les sources locales nomment douze regroupements : " +
                  "Awtād (les piliers), Taskīn al-Ṭabīʿa (grille de la nature), Ḥurūf (les lettres), Abjad (les valeurs numériques), " +
                  "Bazdaḥ et Abdaḥ (grilles de calcul), Zanātī (grille d'al-Zanātī), Ayifġaʿ, Abqaġ (autres grilles), " +
                  "cercle / nombre, mélange / planète, et al-Mumāzaja (le mélange). " +
                  "Chacun correspond à une manière d'organiser ou de calculer les figures.",
                table =
                  "12 regroupements : Awtād · Taskīn al-Ṭabīʿa · Ḥurūf · Abjad · Bazdaḥ · Zanātī · Ayifġaʿ · Abdaḥ · " +
                    "Abqaġ · cercle/nombre · mélange/planète · al-Mumāzaja",
              ),
            ),
        ),
      ),
  )

// ============================================================================
// LIVRE 17 — The Art of Geomancy — Meade Layne (1945)
// ============================================================================

val meadeLayneCourseBook: CourseBook =
  CourseBook(
    id = trTech("book_17_meade_layne"),
    orderIndex = 17,
    levelBadge = trTech("Cours N° 17 · Traité occidental"),
    frenchTitle = trTech("L'Art de la Géomancie — Divination par l'élément Terre"),
    arabicTitle = trTech("فن الرمل — الكهانة بعنصر التراب"),
    author = trTech("Meade Layne"),
    editionOrManuscript = trTech("The Art of Geomancy: Divination by the Element of Earth (1945), 28 pages PDF"),
    totalPagesOrFolios = trTech("28 pages · Préface + Sections I–XIV + Appendice [sic : pas de section II]"),
    accentElement = Element.EARTH,
    overview =
      trTech(
        "Traité occidental de Meade Layne (1945) en quatorze sections (la section II manque dans la source, notée [sic]) " +
          "et un appendice. Il décrit la formulation de la question, la feuille de tirage, l'interrogation rituelle, " +
          "la construction des figures, un exemple complet (thème Hartmann), l'interprétation, une méthode zodiacale " +
          "attribuée à Gérard et la méthode d'Agrippa. Les significations de plusieurs figures sont [illisible] dans la source."
      ),
    modules =
      listOf(
        CourseModule(
          id = trTech("m17_1_preparation_interrogation"),
          moduleNumber = trTech("Module 17.1"),
          bookCitation = trTech("The Art of Geomancy — Meade Layne (1945)"),
          chapterRef = trTech("Préface, Sommaire, Sections I, III, IV et V [sic : pas de section II]"),
          title = trTech("Préparation : figures, question, feuille de tirage et interrogation"),
          summary =
            trTech(
              "Après une préface et un sommaire, la Section I présente les seize figures (plusieurs sens sont illisibles). " +
                "La Section III [sic] enseigne à formuler la question ; la Section IV décrit la feuille de tirage (cercle, pentagramme, sigle) ; " +
                "la Section V donne l'interrogation rituelle avec invocation et tracé de seize lignes."
            ),
          classicalRules =
            listOf(
              trTech("La question doit être formulée clairement ; on évite les questions morales ou sur la mort."),
              trTech("La feuille de tirage porte un cercle d'environ 2 pouces, un pentagramme, un sigle au centre, le numéro de la maison en haut à gauche et la question en haut à droite."),
              trTech("L'interrogation comporte une invocation (BARTZABEL) et le tracé de seize lignes de droite à gauche, sans les compter, groupées par quatre."),
              trTech("Le tracé se fait sur un plateau de terre ou de sable consacré ; la source note que la section II manque ([sic])."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trTech("Taliki (الطريق) — figure de la voie ; sens [illisible] dans la table de la Section I.")),
              CourseFigureFocus(14, trTech("Djanfa Almami (الجودلة) — figure associée au jeune homme de feu (Bélier, Mars) dans la Section XI.")),
              CourseFigureFocus(7, trTech("Mangouchi (الإنكيس) — figure associée à une mauvaise influence de Saturne (Verseau) dans la Section XI.")),
              CourseFigureFocus(4, trTech("Moussa (الجماعة) — figure dont le sens est [illisible] dans la table de la Section I.")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "17.1.1",
                "Préface et cadre du traité",
                "Meade Layne présente la géomancie comme une divination par l'élément Terre, héritière des seize figures de points. " +
                  "Le sommaire restitué montre la progression : figures, question, feuille de tirage, interrogation, construction, " +
                  "exemple, interprétation, résumé des étapes, correspondances, nature des figures, tableaux, maisons, méthode de Gérard, appendice. " +
                  "La numérotation passe de la Section I à la Section III : la Section II est absente de la source ([sic])."
              ),
              techSection(
                "17.1.2",
                "Les seize figures",
                "La Section I donne le tableau des seize figures avec leurs noms traditionnels et leurs dessins. " +
                  "Dans la conversion, les noms sont transposés vers la nomenclature ouest-africaine canonique ; " +
                  "les significations imprimées sont souvent [illisible]. " +
                  "Les figures citées dans la suite du traité sont : Taliki, Moussa, Lomara, Adama, Inzan, Badra Ali, Solomana, " +
                  "Nouhoun, Kalalaw, Tontigui Garya, Djanfa Almami, Mangouchi, Malidjou, Lawsana, Bayada / Bayaro / Idrissa, Ousmana.",
                table =
                  "Noms canoniques du tableau de la Section I : Adama · Ousmana · Inzan · Moussa · Lawsana · Solomana · " +
                    "Mangouchi · Lomara · Bayada / Bayaro / Idrissa · Kalalaw · Nouhoun · Malidjou · Tontigui Garya · " +
                    "Djanfa Almami · Badra Ali · Taliki",
              ),
              techSection(
                "17.1.3",
                "Formuler la question (Section III [sic])",
                "La Section III expose comment poser la question au consultant (Querent). " +
                  "La question doit être précise et formulée avant le tirage. " +
                  "Le traité déconseille les questions morales ou portant sur la mort. " +
                  "La formulation occupe une place centrale : c'est elle qui détermine la figure du Réconciliateur."
              ),
              techSection(
                "17.1.4",
                "La feuille de tirage (Section IV)",
                "La feuille de tirage porte un cercle d'environ 2 pouces de diamètre, un pentagramme inscrit au centre et un sigle au milieu. " +
                  "Le numéro de la maison est inscrit en haut à gauche, la question en haut à droite. " +
                  "Ces marques tracent le cadre rituel du thème.",
                aids = listOf(trTech("Schéma de la feuille de tirage : [schéma non reproduit]")),
              ),
              techSection(
                "17.1.5",
                "L'interrogation proprement dite (Section V)",
                "L'interrogation commence par une invocation où figure le nom BARTZABEL. " +
                  "On trace ensuite seize lignes de droite à gauche, sans les compter, en les répartissant par groupes de quatre. " +
                  "Le tracé s'effectue sur un plateau de terre ou de sable consacré. " +
                  "Les lignes sont ensuite comptées pour former les figures.",
                table = trTech("Invocation : BARTZABEL · 16 lignes · droite → gauche · groupes de 4 · sans compter"),
              ),
            ),
        ),
        CourseModule(
          id = trTech("m17_2_construction_exemple"),
          moduleNumber = trTech("Module 17.2"),
          bookCitation = trTech("The Art of Geomancy — Meade Layne (1945)"),
          chapterRef = trTech("Sections VI–VII · Construction des figures et exemple imprimé"),
          title = trTech("Construire les figures et lire l'exemple"),
          summary =
            trTech(
              "La Section VI détaille la construction : pair = deux marques, impair = une marque, quatre Mères, " +
                "Filles (Tête, Cou, Corps, Pieds), Nièces, Témoins, Juge, Réconciliateur (figure 16 = Juge + figure de la question) et Part de Fortune. " +
                "La Section VII applique la méthode à un exemple imprimé (thème Hartmann)."
            ),
          classicalRules =
            listOf(
              trTech("Compter les traits : impair = 1 marque, pair = 2 marques ; on forme les quatre Mères."),
              trTech("Les Filles se lisent en Tête, Cou, Corps et Pieds ; les Nièces s'obtiennent par addition 1+2, 3+4, 5+6, 7+8."),
              trTech("Les Témoins sont 9+10 et 11+12 ; le Juge doit avoir un nombre pair de points impairs."),
              trTech("Le Juge Supérieur ou Réconciliateur (figure 16) s'obtient en ajoutant le Juge à la figure de la question ; la Part de Fortune complète le thème."),
              trTech("L'exemple imprimé (Hartmann) sert de cas d'école avec sa disposition et ses figures."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(11, trTech("Nouhoun (النصرة الداخلة) — figure du Réconciliateur dans l'exemple (2211).")),
              CourseFigureFocus(10, trTech("Kalalaw (النصرة الخارجة) — figure présente en Maison IV dans l'exemple.")),
              CourseFigureFocus(2, trTech("Ousmana (القبض الداخل) — figure en Opposition avec la Maison I dans l'exemple.")),
              CourseFigureFocus(6, trTech("Solomana (العقلة) — figure en Sextile inférieur dans l'exemple.")),
              CourseFigureFocus(15, trTech("Badra Ali (الاجتماع) — figure en Sextile supérieur dans l'exemple.")),
              CourseFigureFocus(14, trTech("Djanfa Almami (الجودلة) — figure en Trigone supérieur dans l'exemple.")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "17.2.1",
                "Construction pas à pas (Section VI)",
                "On compte les lignes tracées : un nombre impair donne une marque, un nombre pair deux marques. " +
                  "Les quatre premières figures sont les Mères. " +
                  "On lit ensuite les Filles sur la Tête, le Cou, le Corps et les Pieds des Mères. " +
                  "Les Nièces s'obtiennent en additionnant deux figures voisines : 1+2, 3+4, 5+6, 7+8. " +
                  "Les Témoins sont 9+10 et 11+12. Le Juge s'obtient à partir des Témoins et doit compter un nombre pair de points impairs. " +
                  "Le Juge Supérieur ou Réconciliateur (figure 16) s'obtient en ajoutant le Juge à la figure de la question. " +
                  "La Part de Fortune est calculée à part.",
                table =
                  "Mères 1–4 · Filles (Tête, Cou, Corps, Pieds) 5–8 · Nièces 9=1+2, 10=3+4, 11=5+6, 12=7+8 · " +
                    "Témoins 13=9+10, 14=11+12 · Juge 15=13+14 (pair) · Réconciliateur 16=15+figure question · PF",
              ),
              techSection(
                "17.2.2",
                "Filiation, Juge et Réconciliateur",
                "La filiation suit l'ordre des Mères, Filles, Nièces, Témoins et Juge. " +
                  "Le Juge doit obligatoirement présenter un nombre pair de points impairs ; sinon le thème est invalide. " +
                  "Le Réconciliateur (figure 16) ajoute le Juge à la figure de la question : " +
                  "il indique la conciliation possible entre la demande et le verdict."
              ),
              techSection(
                "17.2.3",
                "L'exemple imprimé (Section VII)",
                "La Section VII applique la méthode à un thème imprimé (exemple Hartmann). " +
                  "Le thème sert à montrer la disposition des figures et la manière de les lire. " +
                  "Les figures de l'exemple sont reprises dans la Section VIII (lecture des aspects).",
                aids = listOf(trTech("Thème Hartmann : [schéma non reproduit]")),
              ),
            ),
        ),
        CourseModule(
          id = trTech("m17_3_interpretation_tableaux"),
          moduleNumber = trTech("Module 17.3"),
          bookCitation = trTech("The Art of Geomancy — Meade Layne (1945)"),
          chapterRef = trTech("Sections VIII–XIII · Placement, interprétation, résumé, correspondances, nature, tableaux et maisons"),
          title = trTech("Interprétation : aspects, Résumé des étapes et tables des figures"),
          summary =
            trTech(
              "La Section VIII place les figures dans les maisons et expose la lecture directe d'Hartmann et la méthode zodiacale recommandée, " +
                "avec un exemple complet d'aspects. Les Sections IX à XIII donnent le résumé des étapes (24 points), " +
                "les correspondances (souvent [illisible]), la nature des figures, le tableau des significations et les sujets des maisons."
            ),
          classicalRules =
            listOf(
              trTech("La lecture directe d'Hartmann s'oppose à la méthode recommandée de placement zodiacal des maisons."),
              trTech("Exemple : en Maison I, Opposition avec Ousmana, Carré inférieur avec Kalalaw, Carré supérieur avec Bayada, Sextile inférieur avec Solomana, Sextile supérieur avec Badra Ali, Trigone inférieur avec Kalalaw, Trigone supérieur avec Djanfa Almami."),
              trTech("Part de Fortune de l'exemple : 74 points, 74 mod 12 = reste 2."),
              trTech("Étape 6 du résumé : si Lomara ou Lawsana se trouve à l'Ascendant, détruire le thème et attendre au moins deux heures."),
              trTech("La Section XI donne la nature des figures (Taliki = voyage ; Lomara = rouge/colère ; Adama = joie/santé ; Inzan = perte ; Badra Ali = union ; Solomana = prison/lien/obstacle ; Nouhoun = succès ; Kalalaw = aide extérieure ; Tontigui = fille/beauté ; Djanfa = jeune homme de feu ; Mangouchi = mauvaise Saturne ; Malidjou = bons résultats)."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trTech("Taliki (الطريق) — nature : voyage (Section XI).")),
              CourseFigureFocus(8, trTech("Lomara (الحمرة) — nature : rouge, colère ; à l'Ascendant, impose d'attendre ≥ 2 heures (étape 6).")),
              CourseFigureFocus(1, trTech("Adama (اللحيان) — nature : joie, santé.")),
              CourseFigureFocus(15, trTech("Badra Ali (الاجتماع) — nature : union ; Sextile supérieur en Maison I dans l'exemple.")),
              CourseFigureFocus(6, trTech("Solomana (العقلة) — nature : prison, lien, obstacle.")),
              CourseFigureFocus(11, trTech("Nouhoun (النصرة الداخلة) — nature : succès ; figure du Réconciliateur dans l'exemple.")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "17.3.1",
                "Placement et méthode recommandée (Section VIII)",
                "Hartmann disposait les figures selon une lecture directe. " +
                  "L'auteur recommande au contraire de placer les figures selon les maisons zodiacales. " +
                  "La lecture combine la signification de la figure et celle de la maison. " +
                  "L'auteur pose quatre règles de lecture (numérotées 1 à 4 dans la source)."
              ),
              techSection(
                "17.3.2",
                "L'exemple : aspects et calculs",
                "En Maison I, l'exemple donne : Opposition avec Ousmana, Carré inférieur avec Kalalaw, Carré supérieur avec Bayada, " +
                  "Sextile inférieur avec Solomana, Sextile supérieur avec Badra Ali, Trigone inférieur avec Kalalaw, Trigone supérieur avec Djanfa Almami. " +
                  "La figure de la Maison IV est Kalalaw. " +
                  "La Part de Fortune vaut 74 points ; 74 mod 12 = 2. " +
                  "Le Réconciliateur est Nouhoun (2211).",
                table =
                  "M1 : Opposition Ousmana · Carré inf. Kalalaw · Carré sup. Bayada · " +
                    "Sextile inf. Solomana · Sextile sup. Badra Ali · Trigone inf. Kalalaw · Trigone sup. Djanfa Almami · " +
                    "MIV = Kalalaw · PF = 74 mod 12 = 2 · Réconciliateur = Nouhoun (2211)",
              ),
              techSection(
                "17.3.3",
                "Le résumé des étapes (Section IX)",
                "La Section IX récapitule la méthode en 24 étapes numérotées. " +
                  "L'étape 6 énonce : si Lomara ou Lawsana se trouve à l'Ascendant, détruire le thème et attendre au moins deux heures avant de recommencer. " +
                  "Les étapes suivantes couvrent la construction, le placement, les aspects et l'interprétation."
              ),
              techSection(
                "17.3.4",
                "Correspondances, nature et tableaux (Sections X–XII)",
                "La Section X donne des correspondances (planètes, éléments, signes) souvent marquées [illisible] ; " +
                  "seul un fragment est lisible pour Taliki (rue, voie, voyage). " +
                  "La Section XI donne la nature des figures : Taliki = voyage ; Lomara = rouge, colère ; Adama = joie, santé ; " +
                  "Inzan = perte ; Badra Ali = union ; Solomana = prison, lien, obstacle ; Nouhoun = succès ; Kalalaw = aide extérieure ; " +
                  "Tontigui = fille, beauté ; Djanfa = garçon jeune, Feu, Bélier, Mars ; Mangouchi = mauvaise, Saturne, Verseau ; " +
                  "Malidjou = bons résultats ; Lawsana = mauvais en Maison I. " +
                  "La Section XII donne le tableau des significations (Nouhoun : favorable, bonnes maisons 3, 5, 7, 9, 11, 12 ; le reste est [illisible]).",
                aids = listOf(trTech("Tableau des significations (Section XII) : [illisible]")),
              ),
              techSection(
                "17.3.5",
                "Les sujets des maisons (Section XIII)",
                "La Section XIII parcourt les maisons zodiacales : I, II, IV, V, VI, VII, VIII et IX sont lisibles ; " +
                  "X à XII sont [illisible], avec des fragments pour XI (protection, richesse, amis) et XII (perte, emprisonnement, ennemis secrets). " +
                  "Chaque maison reçoit une figure et se lit selon son sujet propre."
              ),
            ),
        ),
        CourseModule(
          id = trTech("m17_4_gerard_agrippa"),
          moduleNumber = trTech("Module 17.4"),
          bookCitation = trTech("The Art of Geomancy — Meade Layne (1945)"),
          chapterRef = trTech("Section XIV · Méthode de Gérard + Appendice"),
          title = trTech("La méthode de Gérard et la méthode d'Agrippa"),
          summary =
            trTech(
              "La Section XIV expose une méthode attribuée à Gérard [sic] : A) signes zodiacaux et placement, B) insertion des planètes, " +
                "C) une autre méthode, D) méthode d'Agrippa, E) dignités (schéma non reproduit). " +
                "L'appendice imprimé complète le traité."
            ),
          classicalRules =
            listOf(
              trTech("Méthode de Gérard : les quatre premières lignes donnent la figure placée en Maison I, à laquelle correspond un signe zodiacal (exemple : Nouhoun = Lion)."),
              trTech("Ordre des signes depuis la Maison I : Lion, Vierge, Balance, Scorpion, Sagittaire, Capricorne, Verseau, Poissons, Bélier, Taureau, Gémeaux, Cancer."),
              trTech("Insertion des planètes (Soleil, Lune, Vénus, Mercure, Saturne, Jupiter, Mars, Nœuds) par tirages de quatre lignes réduits modulo 12."),
              trTech("Une autre méthode et la méthode d'Agrippa proposent des placements différents pour les figures 9 à 12."),
              trTech("Les dignités planétaires sont imprimées sous forme de tableau : [schéma non reproduit]."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(11, trTech("Nouhoun (النصرة الداخلة) — exemple de figure placée en Maison I = Lion dans la méthode de Gérard.")),
              CourseFigureFocus(4, trTech("Moussa (الجماعة) — figure dont le placement varie selon la méthode d'Agrippa.")),
              CourseFigureFocus(9, trTech("Bayada / Bayaro / Idrissa (البياض) — figure concernée par les variantes de placement des figures 9 à 12.")),
            ),
          detailedLessons =
            listOf(
              techSection(
                "17.4.1",
                "Signes zodiacaux et placement (A)",
                "La méthode de Gérard part des quatre premières lignes pour obtenir une figure placée en Maison I. " +
                  "Cette figure correspond à un signe du zodiaque ; l'exemple donné est Nouhoun = Lion. " +
                  "Les signes se succèdent ensuite dans l'ordre : Lion (I), Vierge (II), Balance (III), Scorpion (IV), " +
                  "Sagittaire (V), Capricorne (VI), Verseau (VII), Poissons (VIII), Bélier (IX), Taureau (X), Gémeaux (XI), Cancer (XII).",
                table = trTech("I Lion · II Vierge · III Balance · IV Scorpion · V Sagittaire · VI Capricorne · VII Verseau · VIII Poissons · IX Bélier · X Taureau · XI Gémeaux · XII Cancer"),
              ),
              techSection(
                "17.4.2",
                "Insertion des planètes (B)",
                "Les planètes sont insérées par des tirages de quatre lignes réduits modulo 12. " +
                  "L'ordre donné par le traité est : Soleil, Lune, Vénus, Mercure, Saturne, Jupiter, Mars, Nœuds. " +
                  "Chaque planète est ainsi affectée à une maison du thème.",
                table = trTech("Planètes : Soleil · Lune · Vénus · Mercure · Saturne · Jupiter · Mars · Nœuds (tirages de 4 lignes mod 12)"),
              ),
              techSection(
                "17.4.3",
                "Autre méthode et méthode d'Agrippa (C–D)",
                "Le traité présente une « autre méthode » et la méthode d'Agrippa. " +
                  "Elles diffèrent de la méthode moderne pour le placement des figures 9 à 12. " +
                  "Le cours conserve ces variantes sans en privilégier une."
              ),
              techSection(
                "17.4.4",
                "Dignités et appendice (E)",
                "Le tableau des dignités planétaires est imprimé mais non reproductible : [schéma non reproduit]. " +
                  "L'appendice complète la présentation des figures et des correspondances.",
                aids = listOf(trTech("Tableau des dignités (E) : [schéma non reproduit] · Appendice : [schéma non reproduit]")),
              ),
            ),
        ),
      ),
  )
