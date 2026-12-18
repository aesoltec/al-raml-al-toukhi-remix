package com.example.geomancy

/**
 * Cours N° 10 et N° 11 — traductions françaises « FR-Complet » du traité du Doctor Salernus
 * et du manuel L'Aide à la Géomancie.
 * Nomenclature projet : noms ouest-africains canoniques (Nom Ouest-Africain (Nom Arabe)).
 */
private fun trFr(text: String): String = HumanTranslationLayer.humanizeCourseText(text)

private fun frSection(
  ref: String,
  heading: String,
  body: String,
  arabic: String = "",
  table: String = "",
  aids: List<String> = emptyList(),
): CourseLessonSection =
  CourseLessonSection(
    lessonRef = trFr(ref),
    heading = trFr(heading),
    arabicTerms = trFr(arabic),
    body = trFr(body),
    keyFormulaOrTable = trFr(table),
    visualAids = aids.map { trFr(it) },
  )

// ============================================================================
// LIVRE 10 — La Géomancie — Doctor Salernus
// ============================================================================

val salernusCourseBook: CourseBook =
  CourseBook(
    id = trFr("book_10_salernus"),
    orderIndex = 10,
    levelBadge = trFr("Cours N° 10 · Traité européen"),
    frenchTitle = trFr("La Géomancie — Docteur Salernus"),
    arabicTitle = trFr("الجيومانسيا"),
    author = trFr("Doctor Salernus (attribué)"),
    editionOrManuscript = trFr("geomancie/doc pdf/La-Geomancie-Doctor-Salernus-164p.pdf, 164 pages · OCR b3299414x.md · daté M. DC. I.XXXVII [sic]"),
    totalPagesOrFolios = trFr("164 pages · 4 parties imprimées [note source]"),
    accentElement = Element.EARTH,
    overview =
      trFr(
        "Traité déjà en français, attribué au Docteur Salernus, réunissant quatre parties : " +
          "la Géomancie des Anciens, la Géomancie Astronomique, la Nomancie Cabalistique et l'Heure du Berger. " +
          "La numérisation OCR est fortement bruitée ; le cours ne restitue que les éléments recouvrables, " +
          "signale les passages illisibles et transpose les noms classiques vers la nomenclature ouest-africaine canonique."
      ),
    modules =
      listOf(
        CourseModule(
          id = trFr("m10_1_anciens_origine_figures"),
          moduleNumber = trFr("Module 10.1"),
          bookCitation = trFr("La Géomancie — Doctor Salernus (La-Geomancie-Doctor-Salernus-164p.pdf, 164 p., OCR b3299414x.md)"),
          chapterRef = trFr("Partie I · La Géomancie des Anciens (pp. 1–60 de l'OCR)"),
          title = trFr("La Géomancie des Anciens : origine et figures"),
          summary =
            trFr(
              "La première partie rappelle l'ancienneté de la géomancie, son lien avec l'écriture du sable, " +
                "et présente les seize figures formées de quatre rangs pairs ou impairs. " +
                "Les développements historiques et les attributions d'auteurs sont partiellement illisibles dans l'OCR."
            ),
          classicalRules =
            listOf(
              trFr("Chaque figure se compose de quatre rangs de points ou de traits, lus de haut en bas ; pair = 2, impair = 1."),
              trFr("Les seize figures combinatoires (2^4) portent des noms classiques latins transposés dans la nomenclature ouest-africaine."),
              trFr("La source est déjà en français ; les passages illisibles sont marqués [illisible] et ne sont jamais complétés par conjecture."),
              trFr("La consultation se fait par tracé de seize lignes ou par tirage, puis lecture du thème selon les maisons."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trFr("Taliki (الطريق) — figure de la voie et du voyage, ouverte aux développements.")),
              CourseFigureFocus(4, trFr("Moussa (الجماعة) — figure de l'assemblée et de la réunion.")),
              CourseFigureFocus(11, trFr("Nouhoun (النصرة الداخلة) — victoire entrante, réussite.")),
              CourseFigureFocus(1, trFr("Adama (اللحيان) — figure de la joie et de la chance.")),
            ),
          detailedLessons =
            listOf(
              frSection(
                "10.1.1",
                "Origine et transmission de la géomancie",
                "Le traité s'ouvre sur une adresse au lecteur et une généalogie des Anciens. " +
                  "La géomancie y est présentée comme un art ancien transmis par les livres ; " +
                  "la date imprimée M. DC. I.XXXVII [sic] est conservée telle quelle. " +
                  "L'OCR mélange titres et corps de page ; les noms d'auteurs et les citations restituables sont laissés dans leur ordre d'origine."
              ),
              frSection(
                "10.1.2",
                "Les seize figures et leurs codes",
                "Chaque figure est un tétragramme de quatre rangs. Le rang impair vaut 1 point, le rang pair vaut 2 points. " +
                  "Les seize possibilités vont de 1111 à 2222. " +
                  "Le cours les nomme uniquement avec la nomenclature ouest-africaine canonique : " +
                  "Adama (اللحيان), Ousmana (القبض الداخل), Inzan (القبض الخارج), Moussa (الجماعة), " +
                  "Lawsana (العتبة الخارجة), Solomana (العقلة), Mangouchi (الإنكيس), Lomara (الحمرة), " +
                  "Bayada / Bayaro / Idrissa (البياض), Kalalaw (النصرة الخارجة), Nouhoun (النصرة الداخلة), " +
                  "Malidjou (العتبة الداخلة), Tontigui Garya (النقي الخد), Djanfa Almami (الجودلة), " +
                  "Badra Ali (الاجتماع), Taliki (الطريق).",
                table =
                  "1 Adama 1222 · 2 Ousmana 2121 · 3 Inzan 1212 · 4 Moussa 2222 · " +
                    "5 Lawsana 1112 · 6 Solomana 1221 · 7 Mangouchi 2221 · 8 Lomara 2122 · " +
                    "9 Bayada / Bayaro / Idrissa 2212 · 10 Kalalaw 1122 · 11 Nouhoun 2211 · 12 Malidjou 2111 · " +
                    "13 Tontigui Garya 1211 · 14 Djanfa Almami 1121 · 15 Badra Ali 2112 · 16 Taliki 1111",
              ),
              frSection(
                "10.1.3",
                "Tirage et consultation",
                "Le thème se construit en traçant les quatre figures mères, puis en dérivant les autres figures par lecture et addition. " +
                  "La source décrit aussi le tracé à même le sable ou sur papier. " +
                  "Les schémas et tableaux gravés ne sont pas reproductibles dans le volume OCR : ils sont signalés [schéma non reproduit]."
              ),
            ),
          visualAids =
            listOf(
              trFr("Planches et figures gravées du traité : [schéma non reproduit]"),
              trFr("Table des seize figures : code binaire et nom canonique"),
            ),
        ),
        CourseModule(
          id = trFr("m10_2_astronomique"),
          moduleNumber = trFr("Module 10.2"),
          bookCitation = trFr("La Géomancie — Doctor Salernus (La-Geomancie-Doctor-Salernus-164p.pdf, 164 p., OCR b3299414x.md)"),
          chapterRef = trFr("Partie II · La Géomancie Astronomique (pp. 60–105 de l'OCR)"),
          title = trFr("La Géomancie Astronomique : maisons, signes et planètes"),
          summary =
            trFr(
              "La deuxième partie relie les seize figures aux douze maisons astrologiques, aux signes du zodiaque et aux planètes. " +
                "Elle montre comment lire un thème géomantique comme un horoscope simplifié."
            ),
          classicalRules =
            listOf(
              trFr("Les douze premières maisons reprennent le sens de l'astrologie judiciaire ; les quatre dernières s'ajoutent pour former le tribunal géomantique."),
              trFr("Chaque maison reçoit une figure ; la signification combine le sens de la maison et la nature de la figure."),
              trFr("Les correspondances avec les signes et les planètes sont lues dans les tableaux imprimés de la source, partiellement illisibles."),
              trFr("L'heure et le jour de la consultation orientent la lecture sans jamais remplacer l'examen des figures."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trFr("Taliki (الطريق) — figure des déplacements, associée aux voyages et aux mutations.")),
              CourseFigureFocus(9, trFr("Bayada / Bayaro / Idrissa (البياض) — figure claire, liée à la parole et au dévoilement.")),
              CourseFigureFocus(10, trFr("Kalalaw (النصرة الخارجة) — victoire sortante, liée aux dégagements et aux issues.")),
              CourseFigureFocus(14, trFr("Djanfa Almami (الجودلة) — figure du jugement et des retournements.")),
            ),
          detailedLessons =
            listOf(
              frSection(
                "10.2.1",
                "Maisons astrologiques et figures",
                "Les maisons sont numérotées de I à XII comme en astrologie : vie, biens, proches, parents, enfants, santé, " +
                  "mariage, mort, voyages, dignités, amis, ennemis. " +
                  "Les quatre maisons supplémentaires (XIII à XVI) reçoivent des renseignements divers, le Juge et la Sentence. " +
                  "La source transposée emploie les noms canoniques ouest-africains des figures."
              ),
              frSection(
                "10.2.2",
                "Signes, planètes et heures",
                "Le traité associe les figures aux planètes et aux signes du zodiaque. " +
                  "Les tableaux imprimés mêlent chiffres, noms et symboles ; l'OCR en restitue des fragments (par exemple des séries de nombres 1 à 12) " +
                  "sans permettre de reconstituer chaque ligne avec certitude. " +
                  "Les cases illisibles sont conservées comme [illisible].",
                aids = listOf(trFr("Tableaux planétaires et zodiacaux de la source : [illisible]")),
              ),
              frSection(
                "10.2.3",
                "Lecture d'un thème astronomique",
                "On repère d'abord la maison de la question, puis la figure qui l'occupe. " +
                  "On examine ensuite les aspects et les maisons voisines, avant de conclure par le Juge. " +
                  "Une figure favorable dans une maison de demande ne compense pas un Juge contraire."
              ),
            ),
          visualAids = listOf(trFr("Roue des douze maisons et tableau des planètes [schéma non reproduit]")),
        ),
        CourseModule(
          id = trFr("m10_3_nomancie_cabalistique"),
          moduleNumber = trFr("Module 10.3"),
          bookCitation = trFr("La Géomancie — Doctor Salernus (La-Geomancie-Doctor-Salernus-164p.pdf, 164 p., OCR b3299414x.md)"),
          chapterRef = trFr("Partie III · La Nomancie Cabalistique (pp. 105–145 de l'OCR)"),
          title = trFr("La Nomancie Cabalistique : lettres, nombres et tables"),
          summary =
            trFr(
              "La troisième partie unit géomancie et kabbale pratique : tables de nombres, lettres, " +
                "noms de personnes et d'anges, calculs appliqués aux figures. " +
                "L'OCR est particulièrement dégradé dans les tableaux ; seules les règles générales sont exposées."
            ),
          classicalRules =
            listOf(
              trFr("La nomancie (onomancie) associe les lettres d'un nom à des nombres pour en tirer un pronostic."),
              trFr("Les tables numériques imprimées portent la mention « Les nombres cy dessous sont bons » (source OCR) ; leur contenu détaillé est illisible."),
              trFr("Les calculs cabalistiques se combinent aux figures géomantiques sans modifier la règle du Juge."),
              trFr("Aucune valeur numérique n'est inventée lorsque la table est illisible."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(4, trFr("Moussa (الجماعة) — figure de l'assemblée, employée dans les correspondances de noms.")),
              CourseFigureFocus(15, trFr("Badra Ali (الاجتماع) — figure de l'union et de la protection.")),
              CourseFigureFocus(12, trFr("Malidjou (العتبة الداخلة) — figure du seuil intérieur, liée aux entrées et aux alliances.")),
            ),
          detailedLessons =
            listOf(
              frSection(
                "10.3.1",
                "Nomancie et kabbale",
                "La Nomancie Cabalistique applique aux noms propres le calcul des lettres, selon la tradition des Anciens. " +
                  "La source indique que les nombres obtenus sont « bons » ou défavorables, et les rapporte aux figures. " +
                  "Les développements sur les anges et les noms sont en grande partie illisibles dans l'OCR."
              ),
              frSection(
                "10.3.2",
                "Tables numériques",
                "Les tables imprimées présentent des séries de nombres et de lettres. " +
                  "L'OCR restitue des fragments épars (nombres, symboles, colonnes) sans permettre une lecture ligne à ligne. " +
                  "Le cours renvoie au fac-similé pour toute valeur exacte.",
                table = trFr("Tables de la Nomancie : [illisible] — fac-similé La-Geomancie-Doctor-Salernus-164p.pdf requis"),
              ),
              frSection(
                "10.3.3",
                "Usage des correspondances",
                "Les correspondances nomancie/géomancie servent à préciser un nom, une origine ou une qualité. " +
                  "Elles s'ajoutent aux seize figures sans les remplacer : le Juge demeure le verdict principal."
              ),
            ),
        ),
        CourseModule(
          id = trFr("m10_4_heure_berger"),
          moduleNumber = trFr("Module 10.4"),
          bookCitation = trFr("La Géomancie — Doctor Salernus (La-Geomancie-Doctor-Salernus-164p.pdf, 164 p., OCR b3299414x.md)"),
          chapterRef = trFr("Partie IV · L'Heure du Berger, dite Heure du Pasteur (pp. 145–164 de l'OCR)"),
          title = trFr("L'Heure du Berger : heure de sympathie et exemple"),
          summary =
            trFr(
              "La dernière partie, intitulée L'Heure du Berger (ou Heure du Pasteur), enseigne une méthode fondée sur l'heure " +
                "et la sympathie entre les figures. Elle donne un exemple complet « pour les richesses », puis des tableaux et un errata."
            ),
          classicalRules =
            listOf(
              trFr("L'Heure du Berger est une heure de sympathie : on l'interroge pour connaître l'issue d'une affaire."),
              trFr("L'exemple imprimé porte sur une question de richesses ; il est conservé comme cas d'école, sans réécriture."),
              trFr("Les tableaux horaires imprimés sont partiellement illisibles ; les lignes indéchiffrables restent [illisible]."),
              trFr("L'errata imprimé est signalé comme provenance, non corrigé silencieusement."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(2, trFr("Ousmana (القبض الداخل) — figure de la prise, de l'avoir et de la journée.")),
              CourseFigureFocus(13, trFr("Tontigui Garya (النقي الخد) — figure de la jeune fille, liée aux questions de famille et de parure.")),
              CourseFigureFocus(14, trFr("Djanfa Almami (الجودلة) — figure du jugement, présente dans l'exemple.")),
            ),
          detailedLessons =
            listOf(
              frSection(
                "10.4.1",
                "L'Heure du Berger ou Heure du Pasteur",
                "Le traité définit cette heure comme une heure de sympathie vulgairement appelée « Heure du Berger » ou « Heure du Pasteur ». " +
                  "Elle sert à poser une question précise et à lire la réponse dans un petit thème. " +
                  "La source est déjà en français ; le bruit OCR conduit à ne retenir que les règles clairement lisibles."
              ),
              frSection(
                "10.4.2",
                "Exemple pour les richesses",
                "L'exemple imprimé demande si les richesses seront acquises. " +
                  "Le thème se lit selon les mêmes principes que la géomancie des Anciens : figures mères, dérivées et Juge. " +
                  "Les valeurs numériques exactes du cas sont illisibles dans l'OCR et ne sont pas inventées.",
                aids = listOf(trFr("Exemple « Pour les richesses » : [illisible]")),
              ),
              frSection(
                "10.4.3",
                "Tableaux de l'heure et errata",
                "La fin du volume donne des tableaux horaires et un court errata. " +
                  "Les tableaux sont signalés [schéma non reproduit] ; l'errata est mentionné comme élément de provenance.",
                table = trFr("Tableaux horaires : [illisible]"),
              ),
            ),
        ),
      ),
  )

// ============================================================================
// LIVRE 11 — L'Aide à la Géomancie
// ============================================================================

val aideGeomancieCourseBook: CourseBook =
  CourseBook(
    id = trFr("book_11_aide"),
    orderIndex = 11,
    levelBadge = trFr("Cours N° 11 · Manuel pratique"),
    frenchTitle = trFr("L'Aide à la Géomancie — Fondements, Tirage et Interprétation"),
    arabicTitle = trFr("الإعانة في علم الرمل"),
    author = trFr("Manuel pratique anonyme (Aide-a-la-Geomancie.pdf)"),
    editionOrManuscript = trFr("Aide-a-la-Geomancie.pdf, 45 pages · noms classiques latins transposés"),
    totalPagesOrFolios = trFr("45 pages · 7 parties + Annexes A–B"),
    accentElement = Element.WATER,
    overview =
      trFr(
        "Manuel français complet couvrant l'histoire, la procédure de tirage, le mode d'emploi des maisons, " +
          "la table des seize figures, les aspects, les passations, la réaction mutuelle, la Part de Fortune, " +
          "le Point de l'Intention, la Voie du Point, la confirmation du tirage et les types de questions. " +
          "Les noms classiques imprimés sont remplacés par la nomenclature ouest-africaine canonique."
      ),
    modules =
      listOf(
        CourseModule(
          id = trFr("m11_1_histoire_tirage"),
          moduleNumber = trFr("Module 11.1"),
          bookCitation = trFr("L'Aide à la Géomancie — Aide-a-la-Geomancie.pdf (45 p.)"),
          chapterRef = trFr("Parties 1–2 · Histoire et procédure de tirage (pp. 2–9)"),
          title = trFr("Histoire et procédure du tirage"),
          summary =
            trFr(
              "Après un rappel historique, le manuel détaille le tirage de seize lignes en quatre groupes de quatre, " +
                "la réduction par paires, la formation des quatre Mères, des quatre Filles, des quatre Nièces, " +
                "des deux Témoins, du Juge et de la Sentence. Il énonce aussi les cas d'annulation."
            ),
          classicalRules =
            listOf(
              trFr("Tracer seize lignes réparties en quatre groupes de quatre ; chaque ligne comporte 7 à 22 traits."),
              trFr("Compter les traits : nombre pair = 2 étoiles, nombre impair = 1 étoile. La figure obtenue est la Mère."),
              trFr("Les quatre premières Mères sont M1 à M4. Les quatre Filles M5 à M8 se lisent horizontalement : Têtes, Cœurs, Ventres, Pieds."),
              trFr("Les Nièces M9 à M12 sont l'addition binaire (XOR) deux à deux : M9 = M1 + M2, M10 = M3 + M4, M11 = M5 + M6, M12 = M7 + M8."),
              trFr("Les Témoins : M13 (Droit, Passé) = M9 + M10 ; M14 (Gauche, Futur) = M11 + M12."),
              trFr("Le Juge M15 = M13 + M14 ; la Sentence M16 (al-ʿĀqiba) = M15 + M1, ajoutée par convention du projet."),
              trFr("Le Juge doit obligatoirement compter un nombre pair de points impairs ; sinon le thème est invalide ou la question est annulée."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(1, trFr("Adama (اللحيان) — exemple de figure mère et de la Maison II (chance, biens).")),
              CourseFigureFocus(4, trFr("Moussa (الجماعة) — figure de la réunion, utilisée dans les exemples de filiation.")),
              CourseFigureFocus(11, trFr("Nouhoun (النصرة الداخلة) — figure d'appui favorable.")),
              CourseFigureFocus(16, trFr("Taliki (الطريق) — figure du voyage, employée dans les questions de déplacement.")),
            ),
          detailedLessons =
            listOf(
              frSection(
                "11.1.1",
                "Histoire de la géomancie",
                "Le manuel rappelle que la géomancie, ou divination par la terre, se pratique par le tracé de points sur le sable ou sur papier. " +
                  "Il cite notamment Hadji Khamballah et Béquart & Max Duval parmi ses références. " +
                  "L'histoire sert de cadre : la méthode enseignée reste celle du tirage de seize lignes."
              ),
              frSection(
                "11.1.2",
                "Le tirage : seize lignes en quatre groupes",
                "On trace seize lignes à l'aveugle, groupées en quatre paquets de quatre. " +
                  "Chaque ligne peut comporter de 7 à 22 traits. On barre ensuite les traits deux par deux ; " +
                  "un dernier trait seul donne 1 étoile (impair), aucun trait restant ou deux traits donnent 2 étoiles (pair). " +
                  "On obtient ainsi les quatre Mères, une par paquet.",
                table = trFr("Lignes 1–4 : M1–M4 (Mères) · pairs = 2 étoiles · impairs = 1 étoile"),
              ),
              frSection(
                "11.1.3",
                "Mères, Filles, Nièces, Témoins, Juge et Sentence",
                "Les Mères se disposent de droite à gauche. En lisant horizontalement les quatre rangs des Mères — Têtes, Cœurs, Ventres, Pieds — " +
                  "on obtient les Filles M5 à M8. On additionne ensuite deux figures voisines par XOR : pair + pair = pair, impair + impair = pair, " +
                  "pair + impair = impair. M9 = M1 + M2, M10 = M3 + M4, M11 = M5 + M6, M12 = M7 + M8. " +
                  "Les Témoins sont M13 = M9 + M10 et M14 = M11 + M12. Le Juge est M15 = M13 + M14. " +
                  "La Sentence M16 = M15 + M1 est ajoutée par convention du projet pour prolonger la lecture.",
                table =
                  "M1–M4 Mères · M5–M8 Filles (Têtes, Cœurs, Ventres, Pieds) · " +
                    "M9=M1⊕M2 · M10=M3⊕M4 · M11=M5⊕M6 · M12=M7⊕M8 · " +
                    "M13=M9⊕M10 (Droit/Passé) · M14=M11⊕M12 (Gauche/Futur) · M15=M13⊕M14 (Juge) · M16=M15⊕M1 (Sentence)",
              ),
              frSection(
                "11.1.4",
                "Annulation, astrologie et maisons M1–M12",
                "Certains géomanciens annulent un tirage lorsque le Juge est impair ou lorsque la question a été posée dans de mauvaises conditions : " +
                  "il faut alors recommencer. Le manuel rattache ensuite les douze premières maisons au sens astrologique classique " +
                  "(I vie, II biens, III proches, IV parents, V enfants, VI santé, VII mariage, VIII mort, IX voyages, X dignités, XI amis, XII ennemis). " +
                  "Les maisons XIII à XVI servent de tribunal (témoins, juge, sentence)."
              ),
            ),
        ),
        CourseModule(
          id = trFr("m11_2_mode_emploi"),
          moduleNumber = trFr("Module 11.2"),
          bookCitation = trFr("L'Aide à la Géomancie — Aide-a-la-Geomancie.pdf (45 p.)"),
          chapterRef = trFr("Partie 3 · Le tirage géomantique mode d'emploi (3-1 à 3-3)"),
          title = trFr("Le mode d'emploi : poser la question et choisir les maisons"),
          summary =
            trFr(
              "Le manuel insiste sur la formulation d'une question précise, sur l'identification du questionneur en Maison I " +
                "et sur le choix de la maison ou des maisons concernées par le sujet."
            ),
          classicalRules =
            listOf(
              trFr("Écrire une question précise, une seule à la fois, avec un délai clair dans l'esprit."),
              trFr("Le questionneur est représenté par la Maison I ; les autres personnes se lisent dans les maisons correspondantes."),
              trFr("Choisir la maison du sujet (par exemple VII pour le mariage, X pour la carrière, VI pour la maladie)."),
              trFr("Lire ensemble la maison de la question et ses figures, sans isoler un seul signe."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(1, trFr("Adama (اللحيان) — figure du questionneur en Maison I dans les exemples du manuel.")),
              CourseFigureFocus(7, trFr("Mangouchi (الإنكيس) — figure servant d'exemple dans les tirages de situation.")),
              CourseFigureFocus(9, trFr("Bayada / Bayaro / Idrissa (البياض) — figure de clarté, utile pour les questions de vérité.")),
            ),
          detailedLessons =
            listOf(
              frSection(
                "11.2.1",
                "Écrire une question précise",
                "Une question trop générale (« que va-t-il se passer ? ») ne donne rien de lisible. " +
                  "Le manuel demande de préciser le sujet, la personne concernée et l'échéance envisagée. " +
                  "La question doit être posée une seule fois par tirage."
              ),
              frSection(
                "11.2.2",
                "Définir le questionneur",
                "Le questionneur est rattaché à la Maison I. Si la question porte sur une autre personne, on précise laquelle " +
                  "et on la cherche dans la maison correspondante (conjoint en VII, enfant en V, associé en VII, ennemi en XII)."
              ),
              frSection(
                "11.2.3",
                "Trouver les maisons de la question",
                "Le manuel donne des exemples par sujet : mariage (VII et III), maladie (VI et VIII), voyage (IX), travail (X et VI), " +
                  "argent (II et VIII), famille (III, IV, V). " +
                  "On lit la figure de la maison principale, puis les maisons qui la soutiennent ou la contredisent."
              ),
              frSection(
                "11.2.4",
                "Exemples par thème",
                "Pour une question sentimentale, la Maison VII représente le partenaire et la Maison I le demandeur ; " +
                  "l'aspect entre les figures des deux maisons indique l'accord ou le conflit. " +
                  "Pour une question de travail, la Maison X et la Maison VI sont examinées conjointement ; " +
                  "le Juge départage les indications contraires."
              ),
            ),
        ),
        CourseModule(
          id = trFr("m11_3_figures_aspects"),
          moduleNumber = trFr("Module 11.3"),
          bookCitation = trFr("L'Aide à la Géomancie — Aide-a-la-Geomancie.pdf (45 p.)"),
          chapterRef = trFr("Partie 4 (4-1 à 4-4) · Figures, aspects, passations et réaction mutuelle"),
          title = trFr("Seize figures, aspects, passations et réaction mutuelle"),
          summary =
            trFr(
              "Le manuel donne la table des seize figures (codes de 1111 à 2222, élément, mouvement, qualité), " +
                "la règle des maisons actives et passives, les aspects entre maisons, les passations " +
                "et la réaction mutuelle de deux figures."
            ),
          classicalRules =
            listOf(
              trFr("Chaque figure est codée par quatre chiffres : 1 = impair, 2 = pair ; de 1111 (Taliki) à 2222 (Moussa)."),
              trFr("Les maisons impaires sont actives, les maisons paires passives ; les figures complémentaires se répondent deux à deux."),
              trFr("Aspects : Compagnie, Opposition (intervalle 5), Trigone (intervalle 3), Carré (intervalle 2), Sextile (intervalle 1)."),
              trFr("Passation simple : une figure se répète dans deux maisons ; passation avec répétition : elle revient plusieurs fois."),
              trFr("Réaction mutuelle : deux figures mises en présence réagissent selon leur élément, leur qualité et leur parenté planétaire ; exemple retenu : Tontigui + Lomara → Taliki."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(13, trFr("Tontigui Garya (النقي الخد) — entre dans l'exemple de réaction mutuelle avec Lomara.")),
              CourseFigureFocus(8, trFr("Lomara (الحمرة) — réagit avec Tontigui pour produire Taliki.")),
              CourseFigureFocus(16, trFr("Taliki (الطريق) — figure résultant de l'exemple de réaction mutuelle.")),
              CourseFigureFocus(5, trFr("Lawsana (العتبة الخارجة) — figure citée pour les passations et les aspects.")),
            ),
          detailedLessons =
            listOf(
              frSection(
                "11.3.1",
                "Table des seize figures",
                "Chaque figure reçoit un code de quatre rangs (de haut en bas Feu, Air, Eau, Terre), un élément, un mouvement " +
                  "(entrant, sortant, fixe, mobile) et une qualité. Les noms classiques de la source sont transposés : " +
                  "Taliki, Moussa, Nouhoun, Kalalaw, Adama, Inzan, Lawsana, Solomana, Mangouchi, Lomara, " +
                  "Bayada / Bayaro / Idrissa, Djanfa Almami, Tontigui Garya, Badra Ali, Ousmana, Malidjou.",
                table =
                  "1111 Taliki · 2112 Badra Ali · 1211 Tontigui Garya · 1121 Djanfa Almami · " +
                    "1112 Lawsana · 2111 Malidjou · 2211 Nouhoun · 1122 Kalalaw · " +
                    "2212 Bayada / Bayaro / Idrissa · 2122 Lomara · 2221 Mangouchi · 1221 Solomana · " +
                    "1212 Inzan · 2121 Ousmana · 1222 Adama · 2222 Moussa",
              ),
              frSection(
                "11.3.2",
                "Maisons actives, passives et figures complémentaires",
                "Les maisons impaires (I, III, V, VII, IX, XI, XIII, XV) sont actives ; les maisons paires sont passives. " +
                  "Chaque figure possède une complémentaire obtenue par inversion des rangs ou par parité opposée. " +
                  "La présence d'une figure et de sa complémentaire dans deux maisons liées signale une tension à lire."
              ),
              frSection(
                "11.3.3",
                "Les aspects entre maisons",
                "Le manuel calcule l'aspect d'après l'écart entre les numéros des maisons : " +
                  "Sextile (1), Carré (2), Trigone (3), Opposition (5) ; la Compagnie désigne deux figures qui se répondent dans un même voisinage. " +
                  "Un aspect harmonieux (Trigone, Sextile) favorise l'échange ; un aspect tendu (Carré, Opposition) signale un obstacle.",
                table = trFr("Sextile = 1 · Carré = 2 · Trigone = 3 · Opposition = 5 · Compagnie = voisinage direct"),
              ),
              frSection(
                "11.3.4",
                "Passations et réaction mutuelle",
                "La passation simple répète une figure dans deux maisons ; la passation avec répétition la fait revenir trois fois ou plus, " +
                  "ce qui insiste sur son thème. " +
                  "La réaction mutuelle étudie deux figures voisines : éléments compatibles ou hostiles, qualités, planètes. " +
                  "L'exemple du manuel combine Tontigui (jeune fille) et Lomara (le rouge) pour produire Taliki (la voie).",
                table = trFr("Tontigui (1211) + Lomara (2122) → Taliki (1111) [exemple du manuel]"),
              ),
            ),
        ),
        CourseModule(
          id = trFr("m11_4_part_point_voie"),
          moduleNumber = trFr("Module 11.4"),
          bookCitation = trFr("L'Aide à la Géomancie — Aide-a-la-Geomancie.pdf (45 p.)"),
          chapterRef = trFr("Partie 4 (4-5 à 4-7) · Part de Fortune, Point de l'Intention, Voie du Point"),
          title = trFr("Part de Fortune, Point de l'Intention et Voie du Point"),
          summary =
            trFr(
              "Trois procédés complémentaires sont enseignés : la Part de Fortune (somme des seize lignes modulo 12), " +
                "le Point de l'Intention (somme des points impairs des douze figures) et la Voie du Point " +
                "selon Hadji Khamballah et Max Duval."
            ),
          classicalRules =
            listOf(
              trFr("Part de Fortune : additionner le total des seize lignes, réduire modulo 12 ; le reste désigne une maison (0 = XII)."),
              trFr("Max Duval n'utilise pas la Part de Fortune dans sa méthode ; la source le signale explicitement."),
              trFr("Point de l'Intention : additionner les points impairs des douze premières figures, réduire modulo 12."),
              trFr("Voie du Point : lecture selon Hadji Khamballah ; formes bicéphale et quadricéphale ; Max Duval distingue Voie Normale, Indécise et Réduite."),
              trFr("En cas de conflit, l'ordre de priorité du manuel est respecté : Témoins et Juge d'abord, puis Point de l'Intention, Part de Fortune, Voie du Point."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(16, trFr("Taliki (الطريق) — figure de la voie, en résonance avec la Voie du Point.")),
              CourseFigureFocus(4, trFr("Moussa (الجماعة) — figure de synthèse pour le calcul de la Part de Fortune.")),
              CourseFigureFocus(10, trFr("Kalalaw (النصرة الخارجة) — figure de sortie, utilisée dans les exemples de Point de l'Intention.")),
            ),
          detailedLessons =
            listOf(
              frSection(
                "11.4.1",
                "La Part de Fortune",
                "On totalise les seize lignes du tirage, puis on divise par 12. " +
                  "Le reste indique la maison de la Part de Fortune (PF) ; un reste nul correspond à la Maison XII. " +
                  "La figure présente dans cette maison éclaire la chance et la part de réussite du demandeur. " +
                  "Le manuel précise que Max Duval n'emploie pas ce procédé.",
                table = trFr("PF = (somme des 16 lignes) mod 12 ; reste 0 → Maison XII"),
              ),
              frSection(
                "11.4.2",
                "Le Point de l'Intention",
                "On additionne les points impairs (les 1) des douze premières figures, puis on réduit modulo 12. " +
                  "Le résultat désigne la maison où se concentre l'intention profonde du consultant. " +
                  "Cette maison est lue avec sa figure et ses aspects.",
                table = trFr("PI = (nombre de rangs impairs de M1 à M12) mod 12"),
              ),
              frSection(
                "11.4.3",
                "La Voie du Point",
                "La Voie du Point suit la définition de Hadji Khamballah. " +
                  "On appelle bicéphale une voie qui se partage en deux directions, quadricéphale celle qui se partage en quatre. " +
                  "Max Duval distingue trois cas : Voie Normale, Voie Indécise, Voie Réduite. " +
                  "Le manuel donne l'ordre de priorité à suivre lorsqu'elles divergent."
              ),
              frSection(
                "11.4.4",
                "Ordre de lecture",
                "Le manuel organise l'examen ainsi : 1) Juge et Témoins ; 2) maison de la question ; 3) figures complémentaires ; " +
                  "4) aspects et passations ; 5) Point de l'Intention ; 6) Part de Fortune ; 7) Voie du Point. " +
                  "Chaque indicateur nuance le verdict sans l'annuler."
              ),
            ),
        ),
        CourseModule(
          id = trFr("m11_5_interpretation_confirmation"),
          moduleNumber = trFr("Module 11.5"),
          bookCitation = trFr("L'Aide à la Géomancie — Aide-a-la-Geomancie.pdf (45 p.)"),
          chapterRef = trFr("Parties 5–6 · Témoins, Juge, annulation, confirmation et organisation (pp. 25–31)"),
          title = trFr("Interpréter les Témoins et le Juge ; confirmer le tirage"),
          summary =
            trFr(
              "Le manuel expose les règles de lecture du Juge et des deux Témoins (droit = passé, gauche = futur), " +
                "les critères d'annulation, la confirmation par les angles et les planètes du jour, " +
                "puis l'organisation de l'interprétation en six points."
            ),
          classicalRules =
            listOf(
              trFr("Le Témoin droit (M13) représente le passé ; le Témoin gauche (M14) représente le futur ou l'aboutissement."),
              trFr("Un bon Juge avec deux Témoins favorables annonce une issue favorable ; un mauvais Juge avec deux Témoins défavorables annonce l'échec."),
              trFr("Un Juge favorable mais des Témoins contraires nuance le verdict : il faut examiner la maison de la question."),
              trFr("Confirmation : la figure d'un angle (I, IV, VII, X) correspondant à la figure du jour de la semaine confirme le tirage."),
              trFr("Table des jours : Lundi Moussa/Taliki, Mardi …, Mercredi …, Jeudi …, Vendredi …, Samedi …, Dimanche Nouhoun/Kalalaw (selon la source)."),
              trFr("L'interprétation complète suit six points : question, Juge, Témoins, maison, aspects, conseil final."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(4, trFr("Moussa (الجماعة) — figure de confirmation citée pour le lundi.")),
              CourseFigureFocus(16, trFr("Taliki (الطريق) — figure de confirmation citée pour le lundi.")),
              CourseFigureFocus(11, trFr("Nouhoun (النصرة الداخلة) — figure de confirmation citée pour le dimanche.")),
              CourseFigureFocus(10, trFr("Kalalaw (النصرة الخارجة) — figure de confirmation citée pour le dimanche.")),
            ),
          detailedLessons =
            listOf(
              frSection(
                "11.5.1",
                "Lire les Témoins et le Juge",
                "Le Juge (M15) est le verdict du thème. Les Témoins (M13 droit, M14 gauche) en sont les deux appuis. " +
                  "Un Juge favorable entouré de deux Témoins favorables donne une réponse claire. " +
                  "Un Juge défavorable avec des Témoins contraires invite à renoncer ou à différer. " +
                  "En cas de désaccord, la maison de la question et les aspects départagent."
              ),
              frSection(
                "11.5.2",
                "Confirmation d'un tirage",
                "Pour confirmer un tirage, on regarde si une figure d'angle (Maison I, IV, VII ou X) correspond à la figure du jour. " +
                  "La table du manuel associe le lundi à Moussa/Taliki, le dimanche à Nouhoun/Kalalaw, et les autres jours à d'autres couples. " +
                  "On vérifie aussi la Part de Fortune, le Point de l'Intention et les passations.",
                table = trFr("Lundi : Moussa / Taliki · Dimanche : Nouhoun / Kalalaw · autres jours : voir tableau du manuel (partiellement [illisible])"),
              ),
              frSection(
                "11.5.3",
                "Organiser l'interprétation en six points",
                "Le manuel propose l'ordre suivant : 1) reformuler la question ; 2) lire le Juge ; 3) lire les Témoins ; " +
                  "4) examiner la maison de la question et sa figure ; 5) relever aspects, passations et indicateurs (PF, PI, Voie) ; " +
                  "6) formuler un conseil pratique et un délai. " +
                  "Cet ordre évite de se perdre dans les détails."
              ),
            ),
        ),
        CourseModule(
          id = trFr("m11_6_questions_annexes"),
          moduleNumber = trFr("Module 11.6"),
          bookCitation = trFr("L'Aide à la Géomancie — Aide-a-la-Geomancie.pdf (45 p.)"),
          chapterRef = trFr("Partie 7 + Annexes A–B · Types de questions et tables (pp. 32–45)"),
          title = trFr("Types de questions, figures complémentaires et tables"),
          summary =
            trFr(
              "La dernière partie classe les questions (générales, particulières, spéciales), expose les figures complémentaires " +
                "16e à 18e, la dualité M1/M7, la recherche d'objet caché par direction, la période déterminée, le déménagement " +
                "et les parties du corps. Les annexes donnent les conventions et la table des codes. "
              ),
          classicalRules =
            listOf(
              trFr("Questions générales : ambiance, élément dominant, planète dominante, symboles numériques, douze figures, passations, aspects, synthèse."),
              trFr("Questions particulières : problème précis (mariage, travail, maladie, voyage)."),
              trFr("Questions spéciales : dualité M1/M7, objet caché, période déterminée, déménagement, parties du corps."),
              trFr("Figures complémentaires : 16e = Sentence (M15 + M1), 17e = Judex2, 18e = figure dérivée supplémentaire selon la source."),
              trFr("Objet caché : la direction vient de l'élément dominant — Feu = Sud, Terre = Ouest, Eau = Nord, Air = Est."),
              trFr("Rangs des figures selon Fludd (1 à 16) : Ousmana, Inzan, Adama, Mangouchi, Malidjou, Lawsana, Bayada, Lomara, Tontigui, Djanfa, Nouhoun, Kalalaw, Moussa, Taliki, Badra Ali, Solomana."),
              trFr("Parties du corps : M1 tête, puis de maison en maison jusqu'à M12 pieds (table du manuel)."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(14, trFr("Djanfa Almami (الجودلة) — figure de la 10e position dans le classement de Fludd cité par le manuel.")),
              CourseFigureFocus(1, trFr("Adama (اللحيان) — figure associée à la tête dans les correspondances corporelles.")),
              CourseFigureFocus(2, trFr("Ousmana (القبض الداخل) — première figure du classement de Fludd (rang 1).")),
              CourseFigureFocus(7, trFr("Mangouchi (الإنكيس) — figure de la direction et des objets cachés.")),
            ),
          detailedLessons =
            listOf(
              frSection(
                "11.6.1",
                "Questions générales",
                "Pour une question générale, on procède en huit points : ambiance générale du thème, élément dominant, planète dominante, " +
                  "symboles numériques, examen des douze figures, passations, aspects, synthèse finale. " +
                  "Chaque point est noté avant la conclusion."
              ),
              frSection(
                "11.6.2",
                "Questions particulières et spéciales",
                "Les questions particulières portent sur un sujet déterminé ; on choisit la maison correspondante et on lit le Juge. " +
                  "Les questions spéciales ajoutent des procédés : dualité entre M1 et M7, recherche d'un objet caché, " +
                  "détermination d'une période, déménagement, correspondance des parties du corps."
              ),
              frSection(
                "11.6.3",
                "Figures complémentaires 16e à 18e",
                "La 16e figure est la Sentence (M15 + M1). La 17e figure, dite Judex2, prolonge le Juge. " +
                  "Une 18e figure est ajoutée dans certains cas selon la source. " +
                  "Ces figures complémentaires servent à confirmer ou nuancer la réponse."
              ),
              frSection(
                "11.6.4",
                "Recherche d'objet caché et directions",
                "La direction de l'objet caché est donnée par l'élément dominant : Feu = Sud, Terre = Ouest, Eau = Nord, Air = Est. " +
                  "On combine cette direction avec la maison où se trouve la figure significative.",
                table = trFr("Feu → Sud · Terre → Ouest · Eau → Nord · Air → Est"),
              ),
              frSection(
                "11.6.5",
                "Périodes, déménagement et parties du corps",
                "Pour une période déterminée, on lit les douze maisons et le mouvement des figures significatives. " +
                  "Pour un déménagement, on compare la Maison I (lieu actuel) et la Maison IV (nouveau foyer). " +
                  "Les parties du corps se lisent de la Maison I (tête) à la Maison XII (pieds).",
                table = trFr("M1 tête · M2 … · M12 pieds (table du manuel)"),
              ),
              frSection(
                "11.6.6",
                "Annexes A et B",
                "L'Annexe A rappelle les conventions employées (réduction par paires, XOR, rangs, maisons). " +
                  "L'Annexe B donne les seize figures avec leur code binaire et leur nom canonique ouest-africain.",
                table = trFr("Annexe B : 1111 Taliki · 2222 Moussa · 1222 Adama · 2121 Ousmana · 1212 Inzan · 1112 Lawsana · 1221 Solomana · 2221 Mangouchi · 2122 Lomara · 2212 Bayada / Bayaro / Idrissa · 1122 Kalalaw · 2211 Nouhoun · 2111 Malidjou · 1211 Tontigui Garya · 1121 Djanfa Almami · 2112 Badra Ali"),
              ),
            ),
          visualAids =
            listOf(
              trFr("Table des seize figures (Annexe B)"),
              trFr("Table des jours pour la confirmation (fragment [illisible])"),
            ),
        ),
      ),
  )
