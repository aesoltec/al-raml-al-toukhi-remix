package com.example.geomancy

/**
 * Cours N° 1 (obligatoirement en premier) :
 * « Bulūgh al-Amal fī ʿIlm al-Raml » (بلوغ الأمل في علم الرمل)
 * de Cheikh ʿAbd al-Fattāḥ al-Sayyid al-Ṭūkhī (Beyrouth, 1411 H / 1991, 98 pages).
 */
val toukhiCourseBook: CourseBook =
  CourseBook(
    id = HumanTranslationLayer.humanizeCourseText("book_1_toukhi"),
    orderIndex = 1,
    levelBadge = HumanTranslationLayer.humanizeCourseText("Cours N° 1 · Fondamentaux"),
    frenchTitle = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal fī ʿIlm al-Raml (L’Atteinte de l’Espérance)"),
    arabicTitle = HumanTranslationLayer.humanizeCourseText("بلوغ الأمل في علم الرمل"),
    author = HumanTranslationLayer.humanizeCourseText("Cheikh ʿAbd al-Fattāḥ al-Sayyid al-Ṭūkhī (Directeur d’Al-Futūḥ al-Falakī)"),
    editionOrManuscript = HumanTranslationLayer.humanizeCourseText("Al-Maktaba al-Thaqāfiyya, Beyrouth, 1411 H / 1991"),
    totalPagesOrFolios = HumanTranslationLayer.humanizeCourseText("98 pages · 40 Bāb + Jadāwil"),
    accentElement = Element.FIRE,
    overview =
      HumanTranslationLayer.humanizeCourseText("Traité pilier de l'application : Cheikh al-Ṭūkhī codifie en 40 chapitres clairs la pureté rituelle du tracé dans le sable, l'érection des 16 maisons, les Tasākīn, les 7 procédés d'Istikhrāj al-Ḍamīr, les jugements thématiques et la synthèse finale du duel (p. 97)."),
    modules =
      listOf(
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m1_1_trace_16_lignes"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 1.1"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal fī ʿIlm al-Raml — Cheikh al-Ṭūkhī (1991)"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("Bāb 1 · pp. 6–8"),
          title = HumanTranslationLayer.humanizeCourseText("Pureté du tracé, 16 lignes & Érection du Takht"),
          summary =
            HumanTranslationLayer.humanizeCourseText("Dans le Bāb 1 de « Bulūgh al-Amal », Cheikh al-Ṭūkhī enseigne que le géomancien doit se tenir en état de pureté (ṭahāra), face à la Qibla, réciter Al-Fātiḥa et la sourate Al-Zalzala avant de tracer 4 × 4 lignes de points sans les compter à l'avance."),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("Ne jamais dépasser 12 points par ligne ; réduire par paires jusqu'à un reste Fard (1 point) ou Zawj (2 points)."),
              HumanTranslationLayer.humanizeCourseText("Les 4 premières lignes forment M1, puis M2, M3 et M4 (Les Mères / Al-Ummahāt)."),
              HumanTranslationLayer.humanizeCourseText("Extraction horizontale des 4 Filles (Banāt M5–M8) à partir des rangs Feu, Air, Eau et Terre des Mères."),
              HumanTranslationLayer.humanizeCourseText("Dérivation par addition binaire des Nièces (M9–M12), Témoins (M13–M14), Juge (M15, obligatoirement pair) et 16e Maison (M15 ⊕ M1)."),
              HumanTranslationLayer.humanizeCourseText("Discipline du sable : limiter la consultation à 3 tirages sérieux par jour et ne pas répéter une même question le même jour."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(1, HumanTranslationLayer.humanizeCourseText("Adama (Al-Laḥyān) — Ouverture noble et droiture de l'intention")),
              CourseFigureFocus(2, HumanTranslationLayer.humanizeCourseText("Ousmana (Qabḍ al-Dākhil) — Réception et rassemblement des points")),
              CourseFigureFocus(15, HumanTranslationLayer.humanizeCourseText("Badra Ali (Al-Ijtimāʿ) — Gouverneur naturel du Juge M15")),
              CourseFigureFocus(16, HumanTranslationLayer.humanizeCourseText("Taliki (Al-Ṭarīq) — Gouverneur naturel de l'Issue M16")),
            ),
          takhtExample =
            CourseTakhtExample(
              title = HumanTranslationLayer.humanizeCourseText("Thème d'initiation : Consultation d'ouverture (Bāb 1)"),
              sourceRef = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal (Al-Ṭūkhī), Bāb 1, pp. 6–8"),
              domain = QuestionDomain.GENERAL,
              planetHour = Planet.JUPITER,
              question = HumanTranslationLayer.humanizeCourseText("Ouverture et réussite d'une entreprise entamée avec rectitude"),
              motherDotCounts = listOf(5, 6, 8, 4, 6, 7, 8, 5, 4, 6, 5, 7, 6, 4, 8, 6),
              interpretationSteps =
                listOf(
                  HumanTranslationLayer.humanizeCourseText("M1 (Adama 1222) et M2 (Ousmana 2121) annoncent une intention droite et un gain entrant."),
                  HumanTranslationLayer.humanizeCourseText("M3 (Nuṣra Dākhila 2211) et M4 (Jamāʿa 2222) apportent soutien collectif et ancrage solide."),
                  HumanTranslationLayer.humanizeCourseText("Les Filles M5–M8 redistribuent les quatre éléments (Feu à Terre) vers les Nièces M9–M12."),
                  HumanTranslationLayer.humanizeCourseText("Vérifie la parité du Juge M15 (nombre pair de points total) avant de conclure sur M16."),
                ),
            ),
          detailedLessons = bulughM1Lessons + bulughExtraLessons.subList(0, 1),
        ),
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m1_2_natures_maisons"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 1.2"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal fī ʿIlm al-Raml — Cheikh al-Ṭūkhī (1991)"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("Bāb 2–6 · pp. 8–11"),
          title = HumanTranslationLayer.humanizeCourseText("Natures des 16 figures, Awtād, Maisons & Éléments"),
          summary =
            HumanTranslationLayer.humanizeCourseText("Dans les chapitres 2 à 6 de « Bulūgh al-Amal », al-Ṭūkhī classe les 16 figures selon leur mouvement (Entrantes, Sortantes, Fixes, Mobiles), leur fortune (Fastes, Néfastes, Mixtes) et répartit les 16 maisons entre Awtād, Succédentes et Cadentes."),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("Mouvements : figures Entrantes (Ousmana, Nuṣra Dākhila, ʿAtaba Dākhila, Ijtimāʿ), Sortantes (Inzan, ʿAtaba Khārija, Nuṣra Khārija), Fixes (Adama, Moussa, ʿUqla, Inkis, Bayāḍ) et Mobiles (Ḥumra, Naqī al-Khadd, Jūdla, Ṭarīq)."),
              HumanTranslationLayer.humanizeCourseText("Awtād (Piliers M1, M4, M7, M10) : état présent, force et fondations immédiates."),
              HumanTranslationLayer.humanizeCourseText("Succédentes (M2, M5, M8, M11) : devenir proche et suites concrètes de la question."),
              HumanTranslationLayer.humanizeCourseText("Cadentes (M3, M6, M9, M12) : passé accompli, déplacements mineurs et affaiblissement."),
              HumanTranslationLayer.humanizeCourseText("Les 4 Mawāzīn du thème : M12, M14, M15 et M16 forment la balance finale de l'arrêt."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(12, HumanTranslationLayer.humanizeCourseText("Malidjou (Al-ʿAtaba al-Dākhila) — Figure Entrante des commencements")),
              CourseFigureFocus(5, HumanTranslationLayer.humanizeCourseText("Lawsana (Al-ʿAtaba al-Khārija) — Figure Sortante de rupture ou départ")),
              CourseFigureFocus(6, HumanTranslationLayer.humanizeCourseText("Solomana (Al-ʿUqla) — Figure Fixe de retenue et d'attente")),
              CourseFigureFocus(13, HumanTranslationLayer.humanizeCourseText("Tontigui Garya (Al-Naqī al-Khadd) — Figure Mobile de grâce et d'entente")),
            ),
          takhtExample =
            CourseTakhtExample(
              title = HumanTranslationLayer.humanizeCourseText("Lecture des 4 Awtād (M1, M4, M7, M10) et des 4 Mawāzīn (Bāb 3–6)"),
              sourceRef = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal (Al-Ṭūkhī), Bāb 3–6, pp. 8–10"),
              domain = QuestionDomain.GENERAL,
              planetHour = Planet.VENUS,
              question = HumanTranslationLayer.humanizeCourseText("Observer la répartition Entrantes / Fixes / Sortantes dans les Awtād"),
              motherDotCounts = listOf(6, 5, 5, 5, 5, 6, 5, 6, 5, 6, 6, 5, 5, 6, 5, 5),
              interpretationSteps =
                listOf(
                  HumanTranslationLayer.humanizeCourseText("M1 (Malidjou 2111, Entrante) et M4 (Tontigui Garya 1211, Mobile) ouvrent le thème avec souplesse et accueil."),
                  HumanTranslationLayer.humanizeCourseText("M2 (Ousmana 2121, Entrante) consolide le devenir proche tandis que M3 (Solomana 1221, Fixe) stabilise l'acquis."),
                  HumanTranslationLayer.humanizeCourseText("Observer la complémentarité des éléments Feu/Air et Eau/Terre à travers M7, M10 et les 4 Mawāzīn."),
                ),
            ),
          detailedLessons = bulughM2Lessons + bulughExtraLessons.subList(1, 2),
        ),
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m1_3_tasakin_damir"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 1.3"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal fī ʿIlm al-Raml — Cheikh al-Ṭūkhī (1991)"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("Bāb 7–15 · pp. 11–26"),
          title = HumanTranslationLayer.humanizeCourseText("Tasākīn, Durées & 7 méthodes d’Istikhrāj al-Ḍamīr"),
          summary =
            HumanTranslationLayer.humanizeCourseText("Le cœur des Bāb 7 à 15 de « Bulūgh al-Amal » expose les ordres de demeure (Taskīn al-Zanātī, al-Ayyām, al-Ḥurūf, al-Jūdala), le calcul des délais et les 7 méthodes pour dévoiler la pensée secrète (Ḍamīr) et l'objet caché (Khabīya)."),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("Seuil des 90 et 60 points (Bāb 14) : > 90 points annonce une décision rapide et franche ; < 60 indique jeu fermé ou rétention."),
              HumanTranslationLayer.humanizeCourseText("Istikhrāj al-Ḍamīr : additionner le rang Taskīn et le réduire mod 16 ou repérer la figure répétée ≥ 3 fois (Mustawlī)."),
              HumanTranslationLayer.humanizeCourseText("Extraction du prénom & Khabīya (Bāb 10–13) : correspondance Abjad des rangs actifs de M1, M15 et de la figure dominante."),
              HumanTranslationLayer.humanizeCourseText("Tableau des contraires (Al-Aḍdād) : inverser les 4 rangs d'une figure (⊕ Ṭarīq) pour connaître son opposé."),
              HumanTranslationLayer.humanizeCourseText("Durées temporelles (Bāb 8) : selon que la figure significative siège en Watad (jours/mois), Succédente ou Cadente."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(7, HumanTranslationLayer.humanizeCourseText("Mangouchi (Al-Inkis) — Indice des choses enfouies et secrets (Khabīya)")),
              CourseFigureFocus(9, HumanTranslationLayer.humanizeCourseText("Bayaro (Al-Bayāḍ) — Clarté de l'esprit, écriture et vérité")),
              CourseFigureFocus(11, HumanTranslationLayer.humanizeCourseText("Nouhoun (Al-Nuṣra al-Dākhila) — Intention noble et victoire assurée")),
              CourseFigureFocus(3, HumanTranslationLayer.humanizeCourseText("Inzan (Qabḍ al-Khārij) — Dépense ou objet sorti de la main")),
            ),
          takhtExample =
            CourseTakhtExample(
              title = HumanTranslationLayer.humanizeCourseText("Istikhrāj al-Ḍamīr : Découvrir l'objet ou le souci secret (Bāb 12–14)"),
              sourceRef = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal (Al-Ṭūkhī), Bāb 12–14, pp. 18–25"),
              domain = QuestionDomain.HIDDEN_INTENT,
              planetHour = Planet.MERCURY,
              question = HumanTranslationLayer.humanizeCourseText("Identifier le souci caché du consultant et le délai de résolution"),
              motherDotCounts = listOf(8, 5, 8, 6, 8, 8, 5, 6, 6, 7, 5, 5, 5, 5, 5, 7),
              interpretationSteps =
                listOf(
                  HumanTranslationLayer.humanizeCourseText("M1 (Lomara (Al-Ḥumra) 2122) révèle une préoccupation ardente ou un conflit récent."),
                  HumanTranslationLayer.humanizeCourseText("M2 (Bayaro (Al-Bayāḍ) 2212) et M3 (Malidjou (Al-ʿAtaba al-Dākhila) 2111) orientent vers un écrit, un document ou une démarche officielle."),
                  HumanTranslationLayer.humanizeCourseText("M4 (Taliki (Al-Ṭarīq) 1111) place le souci sur un déplacement ou une décision en suspens."),
                  HumanTranslationLayer.humanizeCourseText("Compare le total des points aux seuils de 60 et 90 (Bāb 14) et relève l'élément dominant dans le Ḍamīr."),
                ),
            ),
          detailedLessons = bulughM3Lessons + bulughExtraLessons.subList(2, 3),
        ),
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m1_4_jugements_duel"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 1.4"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal fī ʿIlm al-Raml — Cheikh al-Ṭūkhī (1991)"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("Bāb 16–40 · pp. 26–43"),
          title = HumanTranslationLayer.humanizeCourseText("Consultations thématiques : Voyage, Vol, Maladie & Duel"),
          summary =
            HumanTranslationLayer.humanizeCourseText("Dans la seconde moitié théorique de « Bulūgh al-Amal » (Bāb 16 à 40), al-Ṭūkhī applique le Takht à chaque cas de la vie : nouvelles de l'absent, vol, maladie, trésors, prévisions annuelles (Nayrūz) et confrontation entre deux adversaires (Bāb 26 & 29)."),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("Voyageur absent (Bāb 16–18) : observer M1, M9 (route lointaine) et la direction élémentaire du Témoin M13."),
              HumanTranslationLayer.humanizeCourseText("Vol & Objet perdu (Bāb 20–22) : M7 désigne le voleur, M2 le bien ; si M7 et M15 se rejoignent en Entrantes, le bien revient."),
              HumanTranslationLayer.humanizeCourseText("Al-Ghālib wa-l-Maghlūb (Bāb 26 & 29) : Camp A (M1, M2, M10, M13) contre Camp B (M7, M8, M4, M14), arbitrage par M15."),
              HumanTranslationLayer.humanizeCourseText("Maladie & Humeurs (Bāb 24) : la figure de M6 indique la nature chaude/froide du mal ; comparer M1 et M8."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(14, HumanTranslationLayer.humanizeCourseText("Djanfa Almami (Al-Jūdla) — Audace offensive dans le duel et l'action")),
              CourseFigureFocus(8, HumanTranslationLayer.humanizeCourseText("Lomara (Al-Ḥumra) — Ardeur martiale, tension et cartons disciplinaires")),
              CourseFigureFocus(10, HumanTranslationLayer.humanizeCourseText("Kalalaw (Al-Nuṣra al-Khārija) — Percée extérieure et victoire rapide")),
              CourseFigureFocus(4, HumanTranslationLayer.humanizeCourseText("Moussa (Al-Jamāʿa) — Partage des points, match nul ou foule")),
            ),
          takhtExample =
            CourseTakhtExample(
              title = HumanTranslationLayer.humanizeCourseText("Duel sportif & Al-Ghālib wa-l-Maghlūb (Bāb 26 & 29)"),
              sourceRef = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal (Al-Ṭūkhī), Bāb 26 & 29, pp. 34–37"),
              domain = QuestionDomain.CONTEST,
              planetHour = Planet.SUN,
              question = HumanTranslationLayer.humanizeCourseText("Camp A vs Camp B : lecture des deux camps et rôle du Juge"),
              motherDotCounts = listOf(7, 8, 6, 8, 6, 6, 5, 5, 5, 8, 5, 6, 8, 5, 6, 6),
              interpretationSteps =
                listOf(
                  HumanTranslationLayer.humanizeCourseText("Camp A ouvre sur M1 = Adama (1222) et M2 = Nuṣra Dākhila (2211), figures solaires et fastes."),
                  HumanTranslationLayer.humanizeCourseText("Camp B repose sur M3 = Inzan (1212) et M4 = Lomara (2122), marquant dépense d'énergie et tension."),
                  HumanTranslationLayer.humanizeCourseText("Le moteur compare les axes (M1, M2, M10, M13) contre (M7, M8, M4, M14) puis tranche par M15."),
                ),
            ),
          detailedLessons = bulughM4Lessons + bulughExtraLessons.subList(3, 4),
        ),
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m1_5_hulul_jadawil_p97"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 1.5"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal fī ʿIlm al-Raml — Cheikh al-Ṭūkhī (1991)"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("Ḥulūl al-Ashkāl & Synthèse finale · pp. 43–97"),
          title = HumanTranslationLayer.humanizeCourseText("Les 16 Figures dans les 16 Maisons & Synthèse p. 94–97"),
          summary =
            HumanTranslationLayer.humanizeCourseText("La dernière grande section de « Bulūgh al-Amal » répertorie les traits physiques et moraux (Ṣifāt, pp. 43–72), les 256 combinaisons Ḥulūl al-Ashkāl (pp. 73–93), le tableau des rapports Jadwal al-Nisab (p. 94) et la règle finale du vainqueur (p. 97)."),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("Ḥulūl al-Ashkāl (pp. 73–93) : chaque figure prend une nuance particulière selon la maison 1..16 où elle apparaît."),
              HumanTranslationLayer.humanizeCourseText("Jadwal al-Nisab (p. 94) : distinguer Ṭālib (M1), Maṭlūb (M7), Dalīl, Shāhid, Sirr et Mustawlī (figure répétée ≥ 3 fois)."),
              HumanTranslationLayer.humanizeCourseText("Contrôle de véracité par Tarbīʿ (pp. 95–96) : croiser les angles pour vérifier si le thème répond sans trouble."),
              HumanTranslationLayer.humanizeCourseText("Règle finale du duel (p. 97) : comparer les points ouverts de la Droite (M1 + M13 + M15) face à la Gauche (M7 + M14 + M16), avec transfert vers l'arbitre M10."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(11, HumanTranslationLayer.humanizeCourseText("Nouhoun (Al-Nuṣra al-Dākhila) — Souveraineté et stabilité en M1/M10/M15")),
              CourseFigureFocus(15, HumanTranslationLayer.humanizeCourseText("Badra Ali (Al-Ijtimāʿ) — Jonction des témoins et sentence équilibrée")),
              CourseFigureFocus(1, HumanTranslationLayer.humanizeCourseText("Adama (Al-Laḥyān) — Élévation et loyauté sur le côté droit (M1/M13)")),
              CourseFigureFocus(5, HumanTranslationLayer.humanizeCourseText("Lawsana (Al-ʿAtaba al-Khārija) — Affaiblissement lorsqu'elle occupe M16")),
            ),
          takhtExample =
            CourseTakhtExample(
              title = HumanTranslationLayer.humanizeCourseText("Application p. 97 : Balance Droite (M1+M13+M15) vs Gauche (M7+M14+M16)"),
              sourceRef = HumanTranslationLayer.humanizeCourseText("Bulūgh al-Amal (Al-Ṭūkhī), p. 97"),
              domain = QuestionDomain.CONTEST,
              planetHour = Planet.MARS,
              question = HumanTranslationLayer.humanizeCourseText("Vérification finale du côté droit face au côté gauche (p. 97)"),
              motherDotCounts = listOf(6, 5, 5, 6, 5, 6, 8, 8, 8, 5, 7, 7, 5, 7, 5, 8),
              interpretationSteps =
                listOf(
                  HumanTranslationLayer.humanizeCourseText("Additionne les points impairs (actifs) sur l'axe droit M1 + M13 + M15 puis sur l'axe gauche M7 + M14 + M16."),
                  HumanTranslationLayer.humanizeCourseText("Observe la bascule vers M10 (maison d'honneur et d'arbitrage) lorsque les deux plateaux sont proches."),
                  HumanTranslationLayer.humanizeCourseText("Repère toute figure répétée trois fois ou plus (Mustawlī) qui impose sa sentence à l'ensemble du thème."),
                ),
            ),
          detailedLessons = bulughM5Lessons + bulughExtraLessons.subList(4, 5),
        ),
      ),
  )
