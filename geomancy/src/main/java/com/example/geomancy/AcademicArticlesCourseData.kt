package com.example.geomancy

/**
 * Cours N° 12 à N° 14 — traductions françaises « FR-Complet » des articles académiques :
 * Bréhima Kassibo (1992), Jan Jansen (2011), J. C. Hébert (1961).
 * Nomenclature projet : noms ouest-africains canoniques (Nom Ouest-Africain (Nom Arabe)).
 */
private fun trAc(text: String): String = HumanTranslationLayer.humanizeCourseText(text)

private fun acSection(
  ref: String,
  heading: String,
  body: String,
  arabic: String = "",
  table: String = "",
  aids: List<String> = emptyList(),
): CourseLessonSection =
  CourseLessonSection(
    lessonRef = trAc(ref),
    heading = trAc(heading),
    arabicTerms = trAc(arabic),
    body = trAc(body),
    keyFormulaOrTable = trAc(table),
    visualAids = aids.map { trAc(it) },
  )

// ============================================================================
// LIVRE 12 — La Géomancie Ouest-Africaine — Bréhima Kassibo (1992)
// ============================================================================

val kassiboCourseBook: CourseBook =
  CourseBook(
    id = trAc("book_12_ouest_africaine"),
    orderIndex = 12,
    levelBadge = trAc("Cours N° 12 · Anthropologie"),
    frenchTitle = trAc("La Géomancie Ouest-Africaine — Formes endogènes et emprunts extérieurs"),
    arabicTitle = trAc("علم الرمل في غرب إفريقيا"),
    author = trAc("M. Bréhima Kassibo"),
    editionOrManuscript = trAc("Cahiers d'études africaines, vol. 32, n°128, 1992, pp. 541–596 · DOI 10.3406/cea.1992.1528"),
    totalPagesOrFolios = trAc("57 pages (541–596) · article en français"),
    accentElement = Element.EARTH,
    overview =
      trAc(
        "Article d'anthropologie sur les géomancies ouest-africaines : la question des origines endogènes ou importées, " +
          "les formes « blanche » (lettrée, proche du système classique Ez enat) et « noire » (païenne), " +
          "l'adaptation des figures et des maisons, les systèmes à plus de seize maisons et la valeur sociale du savoir du sable. " +
          "L'OCR de cette édition numérique est bruité ; les développements restituables sont exposés et les passages douteux signalés."
      ),
    modules =
      listOf(
        CourseModule(
          id = trAc("m12_1_origines_diffusion"),
          moduleNumber = trAc("Module 12.1"),
          bookCitation = trAc("La Géomancie Ouest-Africaine — Bréhima Kassibo (Cahiers d'études africaines, 1992)"),
          chapterRef = trAc("Introduction et problématique (pp. 541–548)"),
          title = trAc("Origines, formes endogènes et emprunts"),
          summary =
            trAc(
              "Kassibo examine si la géomancie ouest-africaine est autochtone ou issue du système classique arabo-islamique. " +
                "Il distingue la géomancie « blanche » des lettrés musulmans et la géomancie « noire » des praticiens païens, " +
                "et montre que les emprunts sont réciproques et anciens."
            ),
          classicalRules =
            listOf(
              trAc("La géomancie classique se caractérise par seize figures (vecteurs binaires de dimension 4) et seize maisons, dont les douze premières ont un sens astrologique."),
              trAc("On distingue la géomancie « blanche » (écriture, lettrés musulmans) et la géomancie « noire » (transmission initiatique, pratique des non-lettrés)."),
              trAc("L'hypothèse d'une symbiose culturelle est examinée : traditionalisme oral et civilisation de l'écrit se sont rencontrés depuis plus de mille ans."),
              trAc("Les figures et les maisons ont gardé une structure commune, mais les noms et les usages varient selon les aires culturelles."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(1, trAc("Adama (اللحيان) — figure liée à la Maison II (chance, biens) dans les systèmes soudaniens.")),
              CourseFigureFocus(16, trAc("Taliki (الطريق) — figure de la route, utilisée pour expliquer les transferts de noms entre maisons et figures.")),
              CourseFigureFocus(4, trAc("Moussa (الجماعة) — figure de l'assemblée, attachée à la Maison XVI (fin) dans les systèmes ouest-africains.")),
              CourseFigureFocus(14, trAc("Djanfa Almami (الجودلة) — figure de la Maison I (vie) dans les systèmes dérivés d'Ez enat.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "12.1.1",
                "La question de l'origine",
                "L'article part d'une interrogation : la géomancie ouest-africaine est-elle une création autochtone ou un emprunt au système classique ? " +
                  "Kassibo rappelle les théories qui placent l'origine en Perse, en Arabie, en Chine, en Égypte, en Inde ou en Mésopotamie. " +
                  "Les plus anciens traités connus sont en arabe ou adaptés de l'arabe ; la pratique se répand en Afrique et en Europe. " +
                  "La présence de la géomancie d'un bout à l'autre du continent pose la question d'une éventuelle unité culturelle."
              ),
              acSection(
                "12.1.2",
                "Géomancie blanche et géomancie noire",
                "La géomancie « blanche » est liée à l'écriture et aux lettrés musulmans (khatt al-raml, turabu). " +
                  "La géomancie « noire » (buguri, latiru en bambara) est transmise par initiation, dans un cadre ésotérique, " +
                  "et sert à la thérapie, la conjuration, l'agression ou la défense. " +
                  "Ces deux formes ne sont pas étanches : l'article souligne la circulation des procédés et des noms."
              ),
              acSection(
                "12.1.3",
                "Voies de diffusion et rôle de l'écriture",
                "La diffusion s'appuie sur les marchands et lettrés arabo-berbères, puis sur les négociants soudanais (Wangara, Wakoré, Diula, Marka) " +
                  "et les marabouts. L'écriture arabe est le véhicule de la pensée scientifique arabo-musulmane. " +
                  "La géomancie classique a pu pénétrer les sociétés secrètes (komo, korè) sans que celles-ci perdent leur caractère religieux propre. " +
                  "L'article cite les témoignages de Binger, Mollien et Maubert sur la consultation."
              ),
            ),
        ),
        CourseModule(
          id = trAc("m12_2_systemes_apparentes"),
          moduleNumber = trAc("Module 12.2"),
          bookCitation = trAc("La Géomancie Ouest-Africaine — Bréhima Kassibo (Cahiers d'études africaines, 1992)"),
          chapterRef = trAc("Étude comparative des systèmes géomantiques (pp. 548–562)"),
          title = trAc("Ez enat, Ez Zenati et les systèmes à plus de seize maisons"),
          summary =
            trAc(
              "Kassibo décrit le système Ez enat / Ez Zenati comme référence classique, la table des seize figures au repos, " +
                "les systèmes à plus de seize maisons (kalajan, bére) et les tableaux réduits à sept figures observés par les ethnographes."
            ),
          classicalRules =
            listOf(
              trAc("Le système Ez enat (attribué à al-Zanātī) fixe l'ordre des seize figures au repos et leur signification ; les systèmes ouest-africains en dérivent."),
              trAc("Le kalajan est un système à vingt-deux maisons ou plus : les quatre dernières figures d'un premier thème servent de mères à un second thème."),
              trAc("Le bére est un système à vingt-deux maisons utilisé par les chasseurs donso ; les mères y sont obtenues par tirage aléatoire de petits cailloux."),
              trAc("Le siratu nabili utilise trente-trois grains (33 × 3 = 99 ou 100 grains) et se pratique aussi bien chez les païens que chez les musulmans."),
              trAc("Les tableaux à sept figures (Labouret & Travélé) ne sont pas des systèmes dégradés mais des procédés secrets d'exposition."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(4, trAc("Moussa (الجماعة) — figure finale du système Ez enat, associée à l'assemblée.")),
              CourseFigureFocus(16, trAc("Taliki (الطريق) — figure de la voie, employée dans la table au repos.")),
              CourseFigureFocus(8, trAc("Lomara (الحمرة) — figure rouge, attachée au mariage (Maison VII) chez Ez enat.")),
              CourseFigureFocus(11, trAc("Nouhoun (النصرة الداخلة) — figure de la victoire entrante dans les systèmes apparentés.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "12.2.1",
                "Ez enat et Ez Zenati",
                "Le système Ez enat (ou Ez Zenati) sert de référence : il associe les seize figures aux seize maisons et à des noms de prophètes ou de personnages. " +
                  "Les systèmes ouest-africains ont repris cet ordre au repos. " +
                  "Kassibo montre que les noms des figures et ceux des maisons se sont parfois échangés : le nom de la maison est devenu nom de figure. " +
                  "Il n'y a donc pas confusion, mais recouvrement dynamique du sens."
              ),
              acSection(
                "12.2.2",
                "Les seize figures dans le système au repos",
                "L'article donne la table des seize figures au repos avec leurs noms ouest-africains imprimés : " +
                  "Janfa almamy, Adama, Malej, Albayada, Tariki, [illisible]ansa, Lumara, Mankusi, Kalalaw, Mansa Solomani, Badara, Nunkoro, Lusiné, Tontigi, Mori Sumana, Jamati Moussa. " +
                  "Ces noms sont transposés dans la nomenclature canonique du projet. " +
                  "Le cours ne restitue pas les colonnes illisibles du tableau comparatif.",
                table =
                  "Noms imprimés (source) → noms canoniques : " +
                    "Janfa almamy → Djanfa Almami · Adama → Adama · Malej → Malidjou · Albayada → Bayada / Bayaro / Idrissa · " +
                    "Tariki → Taliki · Lumara → Lomara · Mankusi → Mangouchi · Kalalaw → Kalalaw · " +
                    "Mansa Solomani → Solomana · Badara → Badra Ali · Nunkoro → Nouhoun · Tontigi → Tontigui Garya · " +
                    "Jamati Moussa → Moussa",
                aids = listOf(trAc("Tableau comparatif imprimé des systèmes : [schéma non reproduit]")),
              ),
              acSection(
                "12.2.3",
                "Les systèmes à plus de seize maisons",
                "Le kalajan ajoute des maisons en produisant un second tableau à partir des quatre dernières figures du premier. " +
                  "Le bére, système à vingt-deux maisons des chasseurs donso, tire les mères au moyen de petits cailloux. " +
                  "Le siratu nabili utilise un chapelet de trente-trois grains. " +
                  "Dans tous ces systèmes, il n'y a pas création de nouvelles figures : l'ordre et la signification se répètent par superposition des tableaux."
              ),
              acSection(
                "12.2.4",
                "Tableaux réduits et procédés sakira",
                "Kassibo conteste l'idée de systèmes « tronqués » ou « dégradés » chez Labouret et Travélé : " +
                  "les tableaux à sept figures relèvent de procédés rapides (sakira) que les maîtres gardent secrets. " +
                  "Les praticiens expérimentés gardent en tête la configuration du système au repos et choisissent d'abord mentalement les figures. " +
                  "On retrouve aussi l'usage du chapelet, des noix de cola et des grains au Soudan occidental, au Bénin et à Madagascar."
              ),
            ),
        ),
        CourseModule(
          id = trAc("m12_3_maisons_prophetes"),
          moduleNumber = trAc("Module 12.3"),
          bookCitation = trAc("La Géomancie Ouest-Africaine — Bréhima Kassibo (Cahiers d'études africaines, 1992)"),
          chapterRef = trAc("Histoire des maisons et des figures (pp. 562–585)"),
          title = trAc("Les maisons, leurs noms et les récits des prophètes"),
          summary =
            trAc(
              "L'article suit maison par maison les noms locaux, les figures correspondantes et les récits bibliques ou coraniques " +
                "qui servent de support mnémotechnique : vie, chance, mère, père, maladie, mariage, mort, voyages, pouvoir, amitié, ennemis, " +
                "puis les quatre maisons ajoutées (XIII à XVI)."
            ),
          classicalRules =
            listOf(
              trAc("Les douze premières maisons conservent le sens astrologique classique ; les quatre dernières reçoivent un sens propre dans les systèmes africains."),
              trAc("Chaque figure est rattachée à un personnage (prophète, ancêtre, héros) dont l'histoire résume la signification."),
              trAc("Le nom de la figure et le nom de la maison peuvent coïncider : dans ce cas, la figure prend le nom de la maison."),
              trAc("Les récits ne sont pas des ornements : ils fixent le sens de la maison et permettent au praticien de le mémoriser."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(14, trAc("Djanfa Almami (الجودلة) — figure de la Maison I (vie) : la trahison d'« Issa ».")),
              CourseFigureFocus(1, trAc("Adama (اللحيان) — figure de la Maison II (chance, biens).")),
              CourseFigureFocus(8, trAc("Lomara (الحمرة) — figure de la Maison VII (mariage).")),
              CourseFigureFocus(16, trAc("Taliki (الطريق) — figure de la Maison IX (voyages), associée à Ibrahim.")),
              CourseFigureFocus(4, trAc("Moussa (الجماعة) — figure de la Maison XVI (fin), assimilée à Moïse.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "12.3.1",
                "Maisons I à IV : vie, chance, mère, père",
                "Maison I (vie) : Djanfa Almami symbolise la vie et la trahison ; il est assimilé à Issa (Jésus) trahi par les siens. " +
                  "Maison II (chance, hardiegé) : Adama, ancêtre des hommes, symbolise la procréation et la richesse en descendance. " +
                  "Maison III (mère, ba so) : Maleju / Madiou, envoyé pour exterminer les infidèles ; elle représente les enfants utérins et la fratrie de lait. " +
                  "Maison IV (père, fa so) : elle symbolise le lignage paternel, le clan, la terre des ancêtres et l'autorité du patriarche."
              ),
              acSection(
                "12.3.2",
                "Maisons V à VIII : enfants, maladie, mariage, mort",
                "La Maison V (enfants) est reliée à Ibrahima chez Ez Zenati ; son terme local est illisible dans l'OCR. " +
                  "Maison VI (maladie, dimi so) : gansa / Issa / Job (Yuba) incarne la souffrance et la patience ; " +
                  "la source rappelle l'histoire de Job guéri par le tamarinier. " +
                  "Maison VII (mariage, furu so) : Lomara (الحمرة), le rouge, lié au récit matrimonial ; elle est la maison des adversaires en astrologie. " +
                  "Maison VIII (mort, tombe) : Mangouchi / Bayada / Idrissa, associée à Jonas dans le ventre du poisson et à la tombe d'Idriss."
              ),
              acSection(
                "12.3.3",
                "Maisons IX à XII : voyages, pouvoir, amis, ennemis",
                "Maison IX (voyages, sira so) : Taliki (الطريق) ou Allah Taala / Kalalaw, liée au chemin spirituel et terrestre ; " +
                  "la figure devient Kalalaw, surnommé ainsi parce que les païens ne voulaient pas prononcer le nom de Mohamed. " +
                  "Maison X (pouvoir, mansaya so) : Mansa Solomani (Salomon) incarne la royauté, la force et la maîtrise des créatures. " +
                  "Maison XI (amis, jigi so) : Badara Ali, protecteur de l'islam, chevalier et défenseur du faible. " +
                  "Maison XII (ennemis, jugu so) : Nouhoun (النصرة الداخلة), victoire entrante, opposée au sens de la maison des ennemis ; " +
                  "l'article conserve cette tension et l'explique par le récit de Noé."
              ),
              acSection(
                "12.3.4",
                "Maisons XIII à XVI : époux, richesse, clarté, fin",
                "Maison XIII (époux, siyoro so) : sans signification astrologique ; les praticiens la disent liée aux épouses et aux secrets du foyer. " +
                  "Maison XIV (richesse, afalo so) : consacrée aux renseignements divers chez Ez enat, elle devient la maison de la richesse dans les systèmes ouest-africains ; " +
                  "la figure correspondante s'appelle Tontigi ou Djiné Moussa selon les régions. " +
                  "Maison XV (clarté, kéné so) : la clarté intellectuelle et l'esprit. " +
                  "Maison XVI (fin, laban so) : la fin et la récapitulation ; la figure est Moussa / Jamati Moussa, archétype des quinze autres figures."
              ),
            ),
        ),
        CourseModule(
          id = trAc("m12_4_sens_social_initiation"),
          moduleNumber = trAc("Module 12.4"),
          bookCitation = trAc("La Géomancie Ouest-Africaine — Bréhima Kassibo (Cahiers d'études africaines, 1992)"),
          chapterRef = trAc("Système au repos / système en activité ; initiation et interprétation (pp. 585–596)"),
          title = trAc("Du système au repos au système en activité : sens social et initiation"),
          summary =
            trAc(
              "Kassibo distingue le système au repos (ordre fixe des figures) du système en activité (figures en mouvement dans les maisons, " +
                "qui changent de signification). Il montre que l'interprétation est un savoir initiatique, " +
                "où la logique binaire se combine avec l'intuition et la fonction sociale du devin."
            ),
          classicalRules =
            listOf(
              trAc("Le système au repos, appris par cœur, ne suffit pas : en activité, la même figure peut prendre un sens différent selon la maison."),
              trAc("Les figures sont des vecteurs binaires de dimension 4 ; les procédés de production restent identiques d'un système à l'autre."),
              trAc("L'interprétation relève d'une part d'intuition et d'une part de méthode ; elle est transmise par initiation."),
              trAc("L'adaptation aux réalités sociales explique les variations des systèmes davantage que les prétendues « dégradations »."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(9, trAc("Bayada / Bayaro / Idrissa (البياض) — figure claire, dont le sens varie selon la maison en activité.")),
              CourseFigureFocus(13, trAc("Tontigui Garya (النقي الخد) — figure associée à la richesse (Maison XIV) selon les régions.")),
              CourseFigureFocus(6, trAc("Solomana (العقلة) — figure liée au pouvoir (Mansa Solomani).")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "12.4.1",
                "Système au repos et système en activité",
                "Le système au repos est la table des seize figures dans un ordre fixe ; il s'apprend aisément. " +
                  "Le système en activité met les figures en mouvement dans les maisons : leurs rapports multiples conditionnent l'interprétation. " +
                  "Kassibo reproche aux premiers observateurs (Delafosse, Mollien, Maubert, Labouret et Travélé) d'avoir décrit des systèmes en activité " +
                  "sans comprendre cette dynamique, d'où l'idée fausse de systèmes « confus » ou « tronqués »."
              ),
              acSection(
                "12.4.2",
                "Initiation et éthique du savoir",
                "La géomancie ne se réduit pas à une technique : elle s'inscrit dans une initiation où le savoir est réservé. " +
                  "Les maîtres gardent secrètes certaines méthodes (sakira) et ne livrent pas tout aux disciples. " +
                  "L'article discute les thèses de Griaule, Dieterlen et Zahan sur le caractère ésotérique et mystique de l'initiation. " +
                  "La production des signes est mécanique, mais l'interprétation fait une part à l'inspiration du géomancien."
              ),
              acSection(
                "12.4.3",
                "Fonction sociale de la consultation",
                "La consultation remplit des fonctions de thérapie, de protection, de défense et de conseil. " +
                  "Kassibo cite Binger (1892) observant une consultation, Mollien (1820) au Sénégal, Maubert (1928) chez les Gourounsi, " +
                  "et Labouret & Travélé (1927) sur les procédés bambara. " +
                  "La géomancie est un langage social : elle donne aux consultants une explication et un cadre d'action."
              ),
            ),
        ),
      ),
  )

// ============================================================================
// LIVRE 13 — Éducation arithmétique sous forme d'apprentissage — Jan Jansen (2011)
// ============================================================================

val jansenCourseBook: CourseBook =
  CourseBook(
    id = trAc("book_13_etudes_africaines"),
    orderIndex = 13,
    levelBadge = trAc("Cours N° 13 · Ethnomathématiques"),
    frenchTitle = trAc("Éducation arithmétique sous forme d'apprentissage — La Géomancie dans les Monts Mandingues"),
    arabicTitle = trAc("تعليم الحساب في علم الرمل بجبال مانديغ"),
    author = trAc("Jan Jansen"),
    editionOrManuscript = trAc("Cahiers d'études africaines, 201 | 2011, pp. 9–49 · DOI 10.4000/etudesafricaines.16581"),
    totalPagesOrFolios = trAc("41 pages (9–49) · article en français"),
    accentElement = Element.AIR,
    overview =
      trAc(
        "Étude de terrain à Farabako (zone de Sobara, Monts Mandingues, Mali) sur un système de géomancie à vingt-deux cases " +
          "et son enseignement arithmétique formalisé en six leçons. Jansen décrit les figures canoniques, le savoir-faire de l'expert Namagan, " +
          "les gestes et sacrifices de la consultation, et les procédés d'interprétation. " +
          "Les tableaux et schémas imprimés ne sont pas reproductibles dans la conversion."
      ),
    modules =
      listOf(
        CourseModule(
          id = trAc("m13_1_systeme_22_cases"),
          moduleNumber = trAc("Module 13.1"),
          bookCitation = trAc("Éducation arithmétique sous forme d'apprentissage — Jan Jansen (Cahiers d'études africaines, 2011)"),
          chapterRef = trAc("Introduction et remarques sur le savoir-faire (pp. 9–20)"),
          title = trAc("Le système des Monts Mandingues et ses vingt-deux cases"),
          summary =
            trAc(
              "Jansen présente le terrain de Farabako, la nature du système local à vingt-deux cases, " +
                "sa parenté avec le système classique à seize cases et les seize figures canoniques."
            ),
          classicalRules =
            listOf(
              trAc("Le système des Monts Mandingues est une variante locale du système classique à seize cases ; il utilise vingt-deux cases."),
              trAc("La production des signes obéit à l'arithmétique de la parité : les signes se combinent selon des règles fixes."),
              trAc("Les figures canoniques sont au nombre de seize, nommées selon la nomenclature ouest-africaine."),
              trAc("L'origine du système local n'est pas documentée ; il est décrit comme un système fragmenté local de géomancie."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(4, trAc("Moussa (الجماعة) — figure de clôture dans la liste des seize figures canoniques.")),
              CourseFigureFocus(16, trAc("Taliki (الطريق) — figure d'ouverture de la liste canonique.")),
              CourseFigureFocus(11, trAc("Nouhoun (النصرة الداخلة) — figure canonique présente dans les schémas locaux.")),
              CourseFigureFocus(10, trAc("Kalalaw (النصرة الخارجة) — figure canonique présente dans les schémas locaux.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "13.1.1",
                "Le terrain : Farabako et Sobara",
                "Farabako est un village d'environ quatre cents habitants, situé dans la zone de Sobara (arrondissement de Siby), au milieu des Monts Mandingues. " +
                  "Jansen y a mené ses recherches entre 1999 et 2007. " +
                  "Le système divinatoire pratiqué localement a une aire géographique limitée ; son origine n'est pas connue, " +
                  "mais il constitue une variation du système classique à seize cases."
              ),
              acSection(
                "13.1.2",
                "Un système à vingt-deux cases",
                "Le système local se compose de vingt-deux cases (schémas de signes). " +
                  "Les experts manipulent des signes combinés selon des règles arithmétiques précises. " +
                  "Jansen souligne que l'aspect binaire (I ou II) n'était pas le centre d'intérêt de Namagan et de ses collègues : " +
                  "ils cherchaient le sens au niveau des signes et de leurs relations mutuelles dans le schéma.",
                aids = listOf(trAc("Schémas des vingt-deux cases : [schéma non reproduit]")),
              ),
              acSection(
                "13.1.3",
                "Les seize figures canoniques",
                "La source énumère les seize figures du système sous leurs noms canoniques : " +
                  "Moussa (الجماعة), Taliki (الطريق), Nouhoun (النصرة الداخلة), Kalalaw (النصرة الخارجة), Adama (اللحيان), " +
                  "Inzan (القبض الخارج), Lawsana (العتبة الخارجة), Solomana (العقلة), Mangouchi (الإنكيس), Lomara (الحمرة), " +
                  "Bayada / Bayaro / Idrissa (البياض), Djanfa Almami (الجودلة), Tontigui Garya (النقي الخد), Badra Ali (الاجتماع), " +
                  "Ousmana (القبض الداخل), Malidjou (العتبة الداخلة).",
                table =
                  "1 Moussa · 2 Taliki · 3 Nouhoun · 4 Kalalaw · 5 Adama · 6 Inzan · 7 Lawsana · 8 Solomana · " +
                    "9 Mangouchi · 10 Lomara · 11 Bayada / Bayaro / Idrissa · 12 Djanfa Almami · 13 Tontigui Garya · " +
                    "14 Badra Ali · 15 Ousmana · 16 Malidjou",
              ),
            ),
        ),
        CourseModule(
          id = trAc("m13_2_six_lecons_arithmetique"),
          moduleNumber = trAc("Module 13.2"),
          bookCitation = trAc("Éducation arithmétique sous forme d'apprentissage — Jan Jansen (Cahiers d'études africaines, 2011)"),
          chapterRef = trAc("L'enseignement arithmétique en six leçons (pp. 20–32)"),
          title = trAc("Les six leçons et l'arithmétique de la géomancie"),
          summary =
            trAc(
              "Le système local est enseigné selon six leçons arithmétiques formalisées. " +
                "Jansen montre que cet enseignement standardisé existe dans une société où l'écriture sert surtout aux textes religieux " +
                "et non à l'organisation sociale. Les schémas étudiés se composent de vingt-deux signes ; certains sont jugu (mauvais)."
            ),
          classicalRules =
            listOf(
              trAc("L'apprentissage suit six leçons progressives, de la production des signes à la lecture des schémas de vingt-deux cases."),
              trAc("La deuxième étape, la plus simple, est la leçon 3, fréquemment utilisée ; le schéma de vingt-deux signes est dit jugu (mauvais)."),
              trAc("On prend le plus souvent la figure 24 comme point de départ ; la figure 23 est rarement choisie."),
              trAc("Le nombre total de schémas possibles est évalué à 1 792 (256 × 7) pour le système local."),
              trAc("Pour un schéma de seize cases, on prend les quatre derniers signes comme signes initiaux du schéma suivant ; le système local est plus subtil."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(1, trAc("Adama (اللحيان) — figure intervenant dans les schémas arithmétiques de base.")),
              CourseFigureFocus(7, trAc("Mangouchi (الإنكيس) — figure présente dans les schémas locaux à vingt-deux signes.")),
              CourseFigureFocus(14, trAc("Djanfa Almami (الجودلة) — figure des schémas initiaux et des combinaisons.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "13.2.1",
                "Les six leçons",
                "Jansen décrit un enseignement formalisé en six leçons arithmétiques. " +
                  "La progression part de la manipulation élémentaire des signes et conduit à la construction de schémas complexes. " +
                  "Cet enseignement est dispensé oralement et par la pratique, sans école ni manuel écrit. " +
                  "Le cours ne détaille pas le contenu de chaque leçon au-delà de ce que la source restitue : les développements manquants restent [illisible]."
              ),
              acSection(
                "13.2.2",
                "Parité, signes et schémas",
                "Les signes se produisent par la parité (pair/impair). " +
                  "Les gens utilisant le système n'ont pas conscience de ses racines transrégionales et islamiques selon van Binsbergen, cité par Jansen. " +
                  "L'arithmétique du système permet de combiner les signes de manière reproductible. " +
                  "Les schémas de vingt-deux signes sont dits jugu (mauvais) ; certains signes féminins ont un traitement particulier (tèrèmèsè retourné à 180 degrés).",
                aids = listOf(trAc("Schémas de leçons : [schéma non reproduit]")),
              ),
              acSection(
                "13.2.3",
                "Combinaisons et nombre de schémas",
                "Pour un système à seize cases, les quatre derniers signes servent de signes initiaux au schéma suivant. " +
                  "Le système local à vingt-deux cases est plus subtil et permet davantage de combinaisons. " +
                  "Jansen évoque 1 792 schémas (256 × 7) que le devin ne verra jamais tous dans sa vie. " +
                  "Des règles arithmétiques régissent la neutralité de certains signes initiaux (siké, nimisa, kumadisè, jubidisè)."
              ),
            ),
        ),
        CourseModule(
          id = trAc("m13_3_rituel_consultation"),
          moduleNumber = trAc("Module 13.3"),
          bookCitation = trAc("Éducation arithmétique sous forme d'apprentissage — Jan Jansen (Cahiers d'études africaines, 2011)"),
          chapterRef = trAc("La session de divination : gestes, parole et sacrifice (pp. 32–42)"),
          title = trAc("La consultation : gestes, parole et sacrifice"),
          summary =
            trAc(
              "La session de divination est un événement personnel et intense. Jansen décrit l'expert Namagan, les formules kirisi, " +
                "le crachat rituel, le sacrifice de la volaille, la position du corps et la relation au client."
            ),
          classicalRules =
            listOf(
              trAc("L'expert est assis sur le sol, jambes droites devant lui et corps légèrement tourné à droite vers le sable."),
              trAc("Pendant le sacrifice, il est accroupi, pieds à plat sur le sol ; il crache (tu) en prononçant une formule (kirisi/kilisi)."),
              trAc("Le crachat est composé de salive, parfois d'alcool ou de noix de cola mâchée ; il souligne la force du mot prononcé."),
              trAc("La durée des paroles dépend de l'importance de l'affaire et de l'intensité de la relation entre l'expert et le client."),
              trAc("Le sacrifice n'est pas absolu : son effet est temporaire, et le client doit faire sa part."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trAc("Taliki (الطريق) — figure de la parole efficace et de la voie à suivre.")),
              CourseFigureFocus(11, trAc("Nouhoun (النصرة الداخلة) — figure de chance et de protection invoquée dans la session.")),
              CourseFigureFocus(9, trAc("Bayada / Bayaro / Idrissa (البياض) — figure de clarté dans la lecture du schéma.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "13.3.1",
                "L'expert et le client",
                "Namagan est l'expert devin observé par Jansen à Farabako. " +
                  "La session de divination est un événement personnel, intensif et impressionnant pour le client, " +
                  "tiraillé entre tranquillité et action. " +
                  "Le devin rend un jugement sur des affaires controversées (sens du mot « expert »)."
              ),
              acSection(
                "13.3.2",
                "Kirisi, crachat et sacrifice",
                "Le sacrifice s'accompagne de formules (kirisiw) et de crachats. " +
                  "On choisit la couleur de la volaille, on lui tranche le cou, puis on observe la disposition de ses pattes. " +
                  "Le sacrifice peut être répété ; son effet reste temporaire. " +
                  "La parole du devin se manifeste dans les longues bénédictions et prières adressées au sable."
              ),
              acSection(
                "13.3.3",
                "Posture et clôture de la séance",
                "L'expert est assis, jambes devant lui, tourné vers le sable ; il crache sur le basi ou l'objet sacrifié. " +
                  "La séance se termine par un claquement de doigts à Farabako, ou un balancement de la main ailleurs. " +
                  "Le client repart avec des prescriptions (feuilles, potions) à appliquer."
              ),
            ),
        ),
        CourseModule(
          id = trAc("m13_4_transmission_savoir_faire"),
          moduleNumber = trAc("Module 13.4"),
          bookCitation = trAc("Éducation arithmétique sous forme d'apprentissage — Jan Jansen (Cahiers d'études africaines, 2011)"),
          chapterRef = trAc("Bamanaya, savoir-faire et conclusion (pp. 42–49)"),
          title = trAc("Bamanaya, transmission et limites de l'étude"),
          summary =
            trAc(
              "Jansen situe le savoir-faire géomantique dans la bamanaya et la vie sociale des Monts Mandingues. " +
                "Il présente son étude comme provisoire et rattache le système à la longue histoire des échanges transrégionaux."
            ),
          classicalRules =
            listOf(
              trAc("Le savoir-faire géomantique fait partie de la culture bamanaya ; il n'y a pas de frontière stricte entre technique et vie sociale."),
              trAc("L'enseignement arithmétique standardisé peut exister sans système mathématique savant ni alphabétisation étendue."),
              trAc("Le système des Monts Mandingues est un système fragmenté local, sans conscience de ses racines transrégionales."),
              trAc("Toute étude du savoir-faire doit rester modeste : « si tu l'as compris, tu ne l'as compris qu'un tout petit peu »."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(6, trAc("Solomana (العقلة) — figure de la maîtrise et du savoir-faire de l'expert.")),
              CourseFigureFocus(13, trAc("Tontigui Garya (النقي الخد) — figure de la finesse et de la lecture nuancée.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "13.4.1",
                "Le savoir-faire dans la bamanaya",
                "Jansen décrit le système d'enseignement arithmétique comme une forme de transmission culturelle. " +
                  "L'étude démontre, contre certaines théories, qu'un enseignement standardisé peut exister dans une société " +
                  "où l'écriture sert surtout à reproduire les textes religieux. " +
                  "Le système local porte la marque de son adaptation aux réalités sociales."
              ),
              acSection(
                "13.4.2",
                "Les limites de l'étude et la transmission",
                "Jansen reconnaît que son approche est « provisoire » et qu'il n'a pas pu tester systématiquement l'interprétation des schémas. " +
                  "Les chiens et les vaches occupent une place dans les récits et la vie économique locale. " +
                  "Certaines informations (formules kirisi) n'ont pas été publiées par respect de l'interdit de Namagan. " +
                  "Le système des vingt-deux cases reste à décrire plus complètement dans les travaux de Jansen et Kanté (2010)."
              ),
            ),
        ),
      ),
  )

// ============================================================================
// LIVRE 14 — Analyse structurale des géomancies comoriennes, malgaches et africaines — J. C. Hébert (1961)
// ============================================================================

val hebertCourseBook: CourseBook =
  CourseBook(
    id = trAc("book_14_analyse_structurale"),
    orderIndex = 14,
    levelBadge = trAc("Cours N° 14 · Étude structurale"),
    frenchTitle = trAc("Analyse structurale des géomancies comoriennes, malgaches et africaines"),
    arabicTitle = trAc("تحليل بنيوي لعلم الرمل في القمر وجزيرة مدغشقر وإفريقيا"),
    author = trAc("J. C. Hébert"),
    editionOrManuscript = trAc("Journal de la Société des Africanistes, 1961, tome 31, fascicule 2, pp. 115–208 · DOI 10.3406/jafr.1961.1934"),
    totalPagesOrFolios = trAc("93 pages (115–208) · articles, tableaux et documents"),
    accentElement = Element.FIRE,
    overview =
      trAc(
        "Étude comparative de géomancie selon une méthode structurale : symbolisme des seize figures, signification des seize maisons, " +
          "classements-types (zodiacal, pair/impair, mâle/femelle, quatre éléments, prophètes), correspondances corporelles, " +
          "systèmes simplifiés, origine arabe ou grecque, et évolution des géomancies africaines jusqu'à la géomancie comme système d'écriture. " +
          "Les tableaux comparatifs imprimés sont signalés [schéma non reproduit] ; seules les données lisibles sont exposées."
      ),
    modules =
      listOf(
        CourseModule(
          id = trAc("m14_1_introduction_ecritures"),
          moduleNumber = trAc("Module 14.1"),
          bookCitation = trAc("Analyse structurale des géomancies comoriennes, malgaches et africaines — J. C. Hébert (1961)"),
          chapterRef = trAc("Introduction : généralités (pp. 115–120)"),
          title = trAc("La géomancie, fille de l'astromancie, et ses écritures"),
          summary =
            trAc(
              "Hébert définit la géomancie comme une astromancie simplifiée fondée sur le hasard, " +
                "rappelle l'origine du mot (raml, sable) et le Kitab al-Fasl fi usul ilm al-raml d'al-Zanati, " +
                "puis classe les procédés d'écriture des figures."
            ),
          classicalRules =
            listOf(
              trAc("La géomancie remplace les astres par des groupes de points obtenus par un procédé analogue au pile ou face."),
              trAc("Le nombre de points par groupe est limité à huit, organisé en lignes géométriques ; les figures ont quatre rangs."),
              trAc("Le mot géomancie vient de l'arabe raml (sable) ; khatt al-raml désigne l'écriture sur le sable."),
              trAc("Hébert distingue écriture en points, en points et tirets, en bâtons, en longs bâtons, en bâtonnets et crochets."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trAc("Taliki (الطريق) — figure la plus simple (quatre points en ligne ou un trait), signifiant la voie.")),
              CourseFigureFocus(4, trAc("Moussa (الجماعة) — figure la plus chargée (huit points), signifiant l'assemblée.")),
              CourseFigureFocus(1, trAc("Adama (اللحيان) — figure de la mâchoire et de la joie, selon le classement méthodique.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "14.1.1",
                "La géomancie comme astromancie simplifiée",
                "La géomancie est une fille puînée de l'astromancie. " +
                  "L'astrologie judiciaire exigeait des calculs astronomiques pour établir un thème de naissance ; " +
                  "les géomanciens ont remplacé les astres par des groupes de points tirés au hasard. " +
                  "Elle sert à prédire l'avenir, connaître les dangers, retrouver les objets perdus ou volés, prévoir les tabous et les remèdes. " +
                  "Hébert y voit « un code de déontologie que l'on consulte quand on est embarrassé dans l'existence »."
              ),
              acSection(
                "14.1.2",
                "Ram, raml et Tomtom al-Hindi",
                "Hébert discute l'origine du mot et du livre : Kitab al-Fasl fi usul ilm al-raml du cheikh Muhammad al-Zanati, " +
                  "dit l'astrologue, Berbère de la tribu des Zenata. " +
                  "Un manuscrit arabe attribue sa science à Khalaf le Berbère, qui l'aurait ramenée des Indes dans le livre de Tomtom al-Hindi. " +
                  "La racine raml (sable) se retrouve au Soudan (ramouli) et aux Comores (ramli). " +
                  "Les Grecs byzantins connaissaient le ramplion ou rabolion. " +
                  "Le sable reste le support privilégié, avec le papier, les graines, les noix et le chapelet."
              ),
              acSection(
                "14.1.3",
                "Les systèmes d'écriture",
                "Hébert classe les procédés d'écriture des figures : points en lignes, hachures, ondes sinusoïdales, " +
                  "points et tirets (Maroc), points et bâtons (Mauritanie, Touareg, Madagascar), longs bâtons (Gourma, kala-dian de Sissoko), " +
                  "bâtonnets sur deux ou trois lignes (cercle culturel d'Ifa, Sara), bâtonnets et crochets (Mohéli). " +
                  "Il en tire une carte possible des aires culturelles d'écriture.",
                aids = listOf(trAc("Tableaux d'écritures comparées : [schéma non reproduit]")),
              ),
            ),
        ),
        CourseModule(
          id = trAc("m14_2_seize_figures_symbolisme"),
          moduleNumber = trAc("Module 14.2"),
          bookCitation = trAc("Analyse structurale des géomancies comoriennes, malgaches et africaines — J. C. Hébert (1961)"),
          chapterRef = trAc("Section I · Les seize figures et leur symbolisme (pp. 120–130)"),
          title = trAc("Les seize figures et leur symbolisme"),
          summary =
            trAc(
              "Hébert expose le symbolisme des seize figures et compare le classement méthodique arabe " +
                "(Muhammad ibn Omar el-Tounisy) aux appellations latines, en montrant comment le dessin de chaque figure " +
                "explique sa signification. Il discute aussi la restitution des figures du sikidy malgache par Flacourt."
            ),
          classicalRules =
            listOf(
              trAc("Chaque figure est une combinaison de quatre rangs de points uniques ou doubles ; il existe 2^4 = 16 figures."),
              trAc("Le sens découle en partie de l'idéogramme (forme du dessin), en partie de la position dans les maisons et des correspondances."),
              trAc("Le symbolisme de la figure n'est pas immuable : il dépend de la région, des correspondances zodiacales ou prophétiques et de la maison occupée."),
              trAc("Flacourt a transposé aux figures malgaches les valeurs de la géomancie européenne ; il a interverti les appellations des figures 9 et 10."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trAc("Taliki (الطريق) — figure de la voie ; voyage réussi et retour des absents, mais grand voyage de la mort pour le malade.")),
              CourseFigureFocus(4, trAc("Moussa (الجماعة) — figure de la réunion et de l'assemblée ; deuil pour le malade.")),
              CourseFigureFocus(1, trAc("Adama (اللحيان) — figure de la mâchoire et du barbu ; joie dans la géomancie européenne, tristesse sous forme renversée.")),
              CourseFigureFocus(3, trAc("Inzan (القبض الخارج) — figure de la poignée sortante : perte, fuite, mais libération des prisonniers.")),
              CourseFigureFocus(11, trAc("Nouhoun (النصرة الداخلة) — figure de la victoire entrante : succès et abondance.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "14.2.1",
                "Le symbolisme des figures 1 à 4",
                "Taliki (الطريق, la voie) est la figure la plus simple : quatre points en ligne ou quatre traits verticaux. " +
                  "Elle signifie voyage réussi et retour des absents ; pour le malade, le grand voyage vers l'au-delà. " +
                  "Moussa (الجماعة, l'assemblée) compte huit points : elle annonce réunion des amis et, pour le malade, convoi mortuaire. " +
                  "Le couple suivant (Adama, la mâchoire, et Mangouchi, le renversé) se lit par la forme des points : la joie et la tristesse. " +
                  "Hébert montre que le dessin de la figure explique son sens : la mâchoire rit, la figure renversée s'attriste."
              ),
              acSection(
                "14.2.2",
                "Le symbolisme des figures 5 à 10",
                "Badra Ali (الاجتماع, l'union) est le signe de la rencontre : bonne nouvelle. " +
                  "Solomana (العقلة, le cercle ou croc-en-jambes) symbolise la prison : malheur et grossesse possible. " +
                  "Malidjou et Lawsana (العتبة الداخلة et العتبة الخارجة) sont seuil intérieur / seuil extérieur, tête et queue du dragon : " +
                  "arrivée d'un ami et richesses d'un côté, départ, mort du malade, divorce et embarras de l'autre. " +
                  "Ousmana et Inzan (القبض الداخل et القبض الخارج) sont poignée d'entrée et de sortie : " +
                  "gain et héritage, ou perte et évasion. " +
                  "Hébert note que Flacourt a interverti les appellations des figures qu'il numérote 9 et 10."
              ),
              acSection(
                "14.2.3",
                "Le symbolisme des figures 11 à 16",
                "Bayada / Bayaro / Idrissa (البياض, le blanc) est en général bon présage ; pour le malade, il annonce le linceul. " +
                  "Lomara (الحمرة, le rouge) annonce effusion de sang, mort violente ou accouchement, ou encore arrivée d'habits rouges de dignité. " +
                  "Djanfa Almami (الجودلة, le solide / le jeune homme) et Tontigui Garya (النقي الخد, la joue sans poils / la jeune fille) " +
                  "forment un couple : le premier est de bon présage, la seconde de mauvais (dot à verser, ennuis domestiques). " +
                  "Nouhoun (النصرة الداخلة, la victoire entrante) annonce la victoire, l'abondance et le succès. " +
                  "Kalalaw (النصرة الخارجة, la victoire sortante) porte le même symbolisme, mais le succès y est moindre."
              ),
              acSection(
                "14.2.4",
                "Le témoignage de Flacourt et des Malgaches",
                "Hébert compare les noms malgaches (mpisikidy) et la nomenclature arabe. " +
                  "Flacourt, au XVIIe siècle, a donné des significations des termes employés par les mpisikidy " +
                  "d'après les correspondances avec la géomancie européenne, non par traduction directe. " +
                  "Hébert restitue le dessin des seize figures du sikidy tel que Flacourt a pu le connaître. " +
                  "Le sens d'une figure reste fonction de son emplacement dans les maisons.",
                aids = listOf(trAc("Tableaux 1 et 2 : [schéma non reproduit]")),
              ),
            ),
        ),
        CourseModule(
          id = trAc("m14_3_seize_maisons"),
          moduleNumber = trAc("Module 14.3"),
          bookCitation = trAc("Analyse structurale des géomancies comoriennes, malgaches et africaines — J. C. Hébert (1961)"),
          chapterRef = trAc("Section II · Les seize maisons et leurs attributs (pp. 130–148)"),
          title = trAc("Les seize maisons, leur généalogie et leur ordre"),
          summary =
            trAc(
              "Hébert décrit les douze maisons astrologiques, les quatre maisons ajoutées par la géomancie, " +
                "les significations comoriennes, malgaches et soudanaises, les trois groupes de quatre maisons (les pieux), " +
                "la construction des seize figures et les variantes d'ordre à Madagascar."
            ),
          classicalRules =
            listOf(
              trAc("La géomancie a conservé les douze maisons de l'astrologie et leur a ajouté quatre maisons (XIII à XVI) pour correspondre aux seize figures."),
              trAc("Les trois premiers groupes de quatre maisons sont les pieux (al-awtad), ce qui touche aux pieux (ma'ali al-awtad), et la fin des pieux (zawal al-awtad) ; les maisons XIII–XVI n'y sont pas classées."),
              trAc("Les quatre dernières maisons forment un tribunal : XIII et XIV = renseignements divers / témoins, XV = Juge, XVI = Sentence."),
              trAc("Les mères (4) donnent les filles (4) par lecture horizontale (têtes, cous, ventres, pieds), les nièces (4) par addition binaire, les témoins (2), le Juge (15) et la 16e figure."),
              trAc("Le Juge doit nécessairement avoir un nombre total de points pair ; un nombre impair signale une erreur de calcul."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trAc("Taliki (الطريق) — figure maîtresse du tableau ; la 16e figure complète le Juge.")),
              CourseFigureFocus(4, trAc("Moussa (الجماعة) — figure de la 16e maison (fin) dans la géomancie comorienne.")),
              CourseFigureFocus(13, trAc("Tontigui Garya (النقي الخد) — figure associée à la Maison XIV (sorcier, richesses, ancêtres).")),
              CourseFigureFocus(11, trAc("Nouhoun (النصرة الداخلة) — figure de la victoire, dans les maisons comoriennes et malgaches.")),
              CourseFigureFocus(8, trAc("Lomara (الحمرة) — figure rouge figurant dans la table malgache (maison des ennemis ou des amis selon la région).")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "14.3.1",
                "Les douze maisons astrologiques",
                "Les maisons I à XII reprennent les significations de l'astrologie : vie, richesses, frères, parents, enfants, santé, " +
                  "mariage, mort, religion, dignités, amis, ennemis. " +
                  "Hébert précise que la Maison I désigne le postulant (nafoussi) et non l'âme elle-même. " +
                  "Les maisons forment trois groupes de quatre : les pieux (I, IV, VII, X), les succédantes et les cadentes. " +
                  "Les figures favorables dans les maisons des pieux ont plus de poids."
              ),
              acSection(
                "14.3.2",
                "Les maisons XIII à XVI",
                "Hébert montre que les quatre dernières maisons n'existaient pas dans le système primitif. " +
                  "Les auteurs arabes y voient un tribunal : les maisons XIII et XIV apportent des renseignements divers et jouent le rôle des témoins, " +
                  "la maison XV est le Juge (arbitre), la maison XVI correspond aux nouvelles de toute nature. " +
                  "Aux Comores, la 16e maison est « fin » (mouhisso) ; à Madagascar, la 15e est le Juge (Haky, Andriamanitra), la 16e la maison. " +
                  "Chez Fily Dabo Sissoko, au Soudan, les quatre dernières maisons reçoivent d'autres significations (case à coucher, fortune, esclave, seuil, fin).",
                table =
                  "XIII : ce qui est dans la maison · XIV : sorcier-devin · XV : juge / arbitre · XVI : fin / nouvelles " +
                    "(Comores, Madagascar et Soudan : variantes selon les tableaux 4, 4 bis, 5)",
              ),
              acSection(
                "14.3.3",
                "La construction des seize figures",
                "Le devin trace d'abord les quatre mères, de droite à gauche. " +
                  "Il lit ensuite horizontalement les têtes, les cous, les ventres et les pieds : il obtient les quatre filles (figures 5 à 8). " +
                  "Il additionne deux figures voisines par rangée (pair + pair = pair, pair + impair = impair) : " +
                  "1 + 2 = 9, 3 + 4 = 10, 5 + 6 = 11, 7 + 8 = 12. " +
                  "Puis 9 + 10 = 13, 11 + 12 = 14, 13 + 14 = 15 (le Juge), et 15 + 1 = 16. " +
                  "Le Juge doit avoir un nombre total de points pair.",
                table =
                  "Mères 1–4 · Filles 5–8 (têtes, cous, ventres, pieds) · Nièces 9=1⊕2, 10=3⊕4, 11=5⊕6, 12=7⊕8 · " +
                    "Témoins 13=9⊕10, 14=11⊕12 · Juge 15=13⊕14 · 16=15⊕1",
              ),
              acSection(
                "14.3.4",
                "Variantes d'ordre à Madagascar et ailleurs",
                "À Madagascar, les huit dernières maisons sont disposées en une lignée parallèle aux huit premières, " +
                  "ce qui trouble l'ordre de lecture. Decary et Berthier ont décrit des ordres différents. " +
                  "Le tableau malgache peut dépasser seize figures : on produit des maisons 17 à 24 (pintade, chien, vanneries de dot, mauvais parents, " +
                  "enfants à naître, femme ayant ses menstrues, autre femme, hache), puis jusqu'à 32 figures supplémentaires. " +
                  "Au Soudan, Fily Dabo Sissoko décrit trois thèmes successifs (prâti-folo, dibito-kongo, koanté gamo) : " +
                  "les figures 13 à 16 du premier servent de mères au second.",
                aids = listOf(trAc("Tableaux 6, 7, 8 et 9 : [schéma non reproduit]")),
              ),
            ),
        ),
        CourseModule(
          id = trAc("m14_4_classements_types"),
          moduleNumber = trAc("Module 14.4"),
          bookCitation = trAc("Analyse structurale des géomancies comoriennes, malgaches et africaines — J. C. Hébert (1961)"),
          chapterRef = trAc("Section III · Les classements-types des figures (pp. 148–178)"),
          title = trAc("Classements-types : zodiaque, parité, sexe, éléments et prophètes"),
          summary =
            trAc(
              "Hébert passe en revue les classements utilisés par les géomanciens pour lire les figures : " +
                "classement zodiacal aux Comores, classements pair/impair (nobles/esclaves, paix/force, humains/djinns, individus/bêtes), " +
                "mâle/femelle, classement mathématique, quatre éléments et points cardinaux, classement par les prophètes de l'islam."
            ),
          classicalRules =
            listOf(
              trAc("Lire un tableau, c'est approprier les figures aux cases, les rapprocher entre elles, étudier leurs mouvements et calculer leurs points selon la question."),
              trAc("Classement zodiacal comorien : chaque figure reçoit un signe du zodiaque, comparé au système malgache."),
              trAc("Classements pair/impair : Madagascar (nobles/esclaves), Sara (paix/force), Soudan (êtres humains/djinns), Mauritanie (individus/bêtes)."),
              trAc("Classement mâle/femelle et classement selon les quatre éléments ou les quatre points cardinaux."),
              trAc("Classement par les prophètes de l'islam : chaque figure porte le nom d'un prophète ou d'un calife."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trAc("Taliki (الطريق) — figure classée parmi les figures de la voie, du voyage et de la parole.")),
              CourseFigureFocus(4, trAc("Moussa (الجماعة) — figure de l'assemblée, souvent classée parmi les figures massives ou fixes.")),
              CourseFigureFocus(8, trAc("Lomara (الحمرة) — figure rouge, intervenant dans les classements par éléments et par parité.")),
              CourseFigureFocus(14, trAc("Djanfa Almami (الجودلة) — figure de jugement, classée parmi les figures à dominante chaude.")),
              CourseFigureFocus(9, trAc("Bayada / Bayaro / Idrissa (البياض) — figure blanche, associée à la clarté et à la parole.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "14.4.1",
                "Le classement zodiacal aux Comores",
                "Hébert examine le lien entre figures géomantiques et signes du zodiaque. " +
                  "Il doute que les symboles traditionnels des constellations aient un rapport avec leur configuration réelle, " +
                  "mais admet que les figures géomantiques arabes peuvent entretenir un rapport avec les signes zodiacaux. " +
                  "Aux Comores, le système primitif est partiellement conservé dans ce classement. " +
                  "Il compare avec le système malgache (sikidy).",
                aids = listOf(trAc("Tableau du classement zodiacal : [schéma non reproduit]")),
              ),
              acSection(
                "14.4.2",
                "Classements pairs-impairs et mâle-femelle",
                "Le classement pair/impair oppose deux catégories : à Madagascar, nobles et esclaves ; " +
                  "chez les Sara de la Mésopotamie tchadienne, paix et force ; au Soudan, êtres humains et djinns ; " +
                  "en Mauritanie, individus et bêtes ou autres objets. " +
                  "Le classement mâle/femelle distingue des figures masculines et féminines. " +
                  "Ces oppositions binaires servent à orienter la lecture du thème.",
              ),
              acSection(
                "14.4.3",
                "Classement mathématique, éléments et points cardinaux",
                "Hébert expose un classement « mathématique savant » qui répartit les seize figures selon leur nombre de points ou leur structure. " +
                  "Le classement selon les quatre éléments (feu, air, eau, terre) et les quatre points cardinaux associe chaque figure " +
                  "à une direction et à un règne. " +
                  "Ces classements sont explicités dans les tableaux de la source, partiellement illisibles."
              ),
              acSection(
                "14.4.4",
                "Le classement par les prophètes de l'islam",
                "Dans de nombreux systèmes ouest-africains, chaque figure porte le nom d'un prophète ou d'un calife, " +
                  "et son histoire sert de support mnémotechnique. " +
                  "Hébert rattache ce procédé à l'usage arabophone des noms prophétiques. " +
                  "Il montre que le nom de la figure et celui de la maison se confondent fréquemment."
              ),
            ),
        ),
        CourseModule(
          id = trAc("m14_5_corps_systemes_evolution"),
          moduleNumber = trAc("Module 14.5"),
          bookCitation = trAc("Analyse structurale des géomancies comoriennes, malgaches et africaines — J. C. Hébert (1961)"),
          chapterRef = trAc("Sections IV–VII, conclusion et documents (pp. 178–208)"),
          title = trAc("Corps humain, systèmes simplifiés, origine et évolution"),
          summary =
            trAc(
              "Hébert expose les correspondances avec les parties du corps, les systèmes simplifiés (Sara, cercle d'Ifa, Touareg, Madagascar), " +
                "la question de l'origine arabe ou grecque, puis l'évolution structurale des géomancies africaines " +
                "et sa conclusion : la géomancie comme système d'écriture."
            ),
          classicalRules =
            listOf(
              trAc("Chaque figure peut correspondre à une partie du corps humain ; ces correspondances varient selon les régions."),
              trAc("Les systèmes simplifiés (Sara, Ifa, Touareg, Madagascar) réduisent le nombre de figures ou de maisons sans rompre avec le modèle classique."),
              trAc("L'origine de la géomancie est discutée : arabe, perse, indienne, grecque ou mésopotamienne ; Hébert penche pour une origine orientale."),
              trAc("L'évolution des géomancies africaines combine philosophie, astrologie, idéographie et mathématiques ; la géomancie est un système d'écriture."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(1, trAc("Adama (اللحيان) — figure citée dans les correspondances avec le corps humain.")),
              CourseFigureFocus(2, trAc("Ousmana (القبض الداخل) — figure citée dans les correspondances avec le corps humain.")),
              CourseFigureFocus(6, trAc("Solomana (العقلة) — figure de la retenue et de la prison, citée dans les classements.")),
              CourseFigureFocus(15, trAc("Badra Ali (الاجتماع) — figure de l'union dans les systèmes simplifiés.")),
            ),
          detailedLessons =
            listOf(
              acSection(
                "14.5.1",
                "Les correspondances corporelles",
                "La Section IV dresse la liste des correspondances entre les seize figures et les parties du corps humain. " +
                  "Ces correspondances sont utilisées pour les questions de santé et pour situer une douleur ou un mal. " +
                  "Hébert souligne leur diversité selon les régions et les traditions.",
                aids = listOf(trAc("Tableau des parties du corps : [schéma non reproduit]")),
              ),
              acSection(
                "14.5.2",
                "Les systèmes simplifiés",
                "Hébert décrit quatre systèmes simplifiés : la géomancie sara, la géomancie simplifiée du cercle d'Ifa, " +
                  "celle des Touareg et celle de Madagascar. " +
                  "Ces systèmes réduisent le nombre de figures ou de maisons, ou utilisent des objets rituels particuliers (cauris, cordelettes). " +
                  "Ils témoignent de la variété des adaptations locales du modèle classique."
              ),
              acSection(
                "14.5.3",
                "Origine arabe ou grecque ; évolution et conclusion",
                "La Section VI discute l'origine de la géomancie : arabe, perse, indienne, grecque ou mésopotamienne. " +
                  "La Section VII analyse l'évolution structurale : géomancie et philosophie, géomancie et astrologie, " +
                  "géomancie et idéographie, géomancie et mathématiques. " +
                  "La conclusion voit dans la géomancie un système d'écriture original, " +
                  "expression d'une pensée symbolique et mathématique. " +
                  "Les documents annexes donnent la dénomination des figures et leur rang dans l'aire africaine orientale, " +
                  "l'inventaire des tableaux et la bibliographie.",
                table = trAc("Documents : dénominations comparées (Dar Four, côte swahilie, Comores, Madagascar, etc.) [schéma non reproduit]"),
              ),
            ),
        ),
      ),
  )
