package com.example.geomancy

/**
 * Cours comparatif des doctrines : chaque livre est expose fidelement, et les
 * contradictions sont presentees cote a cote. Aucune regle n'est ecartee.
 */
val comparativeDoctrinesCourseBook: CourseBook =
  CourseBook(
    id = HumanTranslationLayer.humanizeCourseText("book_9_doctrines_comparees"),
    orderIndex = 9,
    levelBadge = HumanTranslationLayer.humanizeCourseText("Cours N° 9 · Géomancien universel"),
    frenchTitle = HumanTranslationLayer.humanizeCourseText("Doctrines comparees des taskīn et des classements"),
    arabicTitle = HumanTranslationLayer.humanizeCourseText("مقارنة التساكين والمناهب"),
    author = HumanTranslationLayer.humanizeCourseText("Synthèse fidèle des traités du corpus (al-Baḥrī, Ibn Sās, al-Ṭūkhī, Manbaʿ)"),
    editionOrManuscript = HumanTranslationLayer.humanizeCourseText("Sources : Al-Fulk al-Mashḥūn, Al-Qawl al-Jāmīʿ, Manbaʿ Uṣūl al-Raml, cours al-Ṭūkhī"),
    totalPagesOrFolios = HumanTranslationLayer.humanizeCourseText("Tables retradcuites page par page"),
    accentElement = Element.AIR,
    overview =
      HumanTranslationLayer.humanizeCourseText(
        "Ce cours rassemble TOUTES les méthodes présentes dans les livres, y compris lorsqu'elles se contredisent. " +
          "Chaque tableau indique son ouvrage, sa page et son niveau de fiabilité. L'app conserve chaque règle : " +
          "à l'utilisateur de choisir sa doctrine dans les Paramètres."
      ),
    modules =
      listOf(
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m9_1_al_fulk_taskins"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 9.1"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Al-Fulk al-Mashḥūn fī ʿIlm al-Raml al-Maṣūn — Cheikh al-Baḥrī"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("Tables des taskīn, pp. 34–57 (PDF 36–59)"),
          title = HumanTranslationLayer.humanizeCourseText("Les taskīn d'Al-Fulk al-Mashḥūn : grilles attestées"),
          summary =
            HumanTranslationLayer.humanizeCourseText(
              "Neuf grilles de repos ont été relevées directement dans les tableaux du manuscrit. " +
                "Chaque figure est désignée par son code à quatre rangs (1 = impair, 2 = pair)."
            ),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("Taskīn al-Ṭabīʿa, p. 34 imprimée (PDF 36) : « أولها تسكين الطبيعة » — ordre naturel, généré depuis les quatre Mères ; déplacer une figure rompt la génération sans répétition."),
              HumanTranslationLayer.humanizeCourseText("Taskīn al-Ḥurūf, p. 35 imprimée (PDF 37) : lettres attribuées aux figures ; الأحيان est « nari » et الأنكيس « bārid »."),
              HumanTranslationLayer.humanizeCourseText("Taskīn al-Aḍdād, p. 51 imprimée (PDF 53) : chaque figure est opposée à sa contraire par inversion des quatre rangs."),
              HumanTranslationLayer.humanizeCourseText("Taskīn al-Suknā, p. 51 imprimée (PDF 53) : second taskīn attribué à al-Zanātī."),
              HumanTranslationLayer.humanizeCourseText("Grille AYQAGH (المراتب, p. 53 imprimée) : invalide — النقي الخد répété en M10 et M13 ; conservée mais non sélectionnable."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(14, HumanTranslationLayer.humanizeCourseText("Al-Jūdla — première figure de Bazdaḥ (M1)")),
              CourseFigureFocus(1, HumanTranslationLayer.humanizeCourseText("Al-Laḥyān — deuxième figure de Bazdaḥ (M2)")),
              CourseFigureFocus(16, HumanTranslationLayer.humanizeCourseText("Al-Ṭarīq — figure finale de plusieurs taskīn")),
            ),
          detailedLessons =
            listOf(
              CourseLessonSection(
                lessonRef = HumanTranslationLayer.humanizeCourseText("9.1.1"),
                heading = HumanTranslationLayer.humanizeCourseText("Tableau des grilles confirmées [A]"),
                arabicTerms = HumanTranslationLayer.humanizeCourseText("التساكين المعتبرة"),
                body =
                  HumanTranslationLayer.humanizeCourseText(
                    "Chaque ligne donne les 16 figures de repos, de la maison 1 à la maison 16. " +
                      "Le code est relu de haut en bas : Feu, Air, Eau, Terre."
                  ),
                keyFormulaOrTable =
                  listOf(
                    TaskinType.BAZDAA, TaskinType.ABDAAH, TaskinType.TABIIA, TaskinType.MIZAJ,
                    TaskinType.ABJAD, TaskinType.ALURUF, TaskinType.SUKNA, TaskinType.DAIRA,
                    TaskinType.ADHDAD,
                  ).joinToString("\n") { taskin ->
                    "${taskin.name} : " + AlTourabTaskins.allFiguresFor(taskin)
                      .map { AlTourabFigures.findById(it).code }.joinToString(" ")
                  },
                visualAids = listOf(HumanTranslationLayer.humanizeCourseText("M1 → M16 : maisons de repos · [A] lu directement sur le manuscrit")),
              ),
              CourseLessonSection(
                lessonRef = HumanTranslationLayer.humanizeCourseText("9.1.2"),
                heading = HumanTranslationLayer.humanizeCourseText("Abdaḥ et Bazdaḥ : les deux calculs numériques"),
                arabicTerms = HumanTranslationLayer.humanizeCourseText("أبدح 1-2-4-8 · بزدح 2-7-4-8"),
                body =
                  HumanTranslationLayer.humanizeCourseText(
                    "Abdaḥ (أبدح, Khalaf al-Barbarī) additionne les poids 1, 2, 4, 8 des rangs marqués 1 ; " +
                      "si aucun rang n'est à 1, 2222 vaut 16. Bazdaḥ (بزدح, al-Zanātī) utilise 2, 7, 4, 8 ; " +
                      "si le total dépasse 16, on retranche 16 ; si le total est 0, 2222 vaut 16. " +
                      "Cf. Al-Fulk, p. 55 imprimée (PDF 57)."
                  ),
                keyFormulaOrTable =
                  (0 until 16).joinToString("\n") { i ->
                    val a = TaskinWeighting.abdaTable()[i]
                    val b = TaskinWeighting.bazdaTable()[i]
                    "M${i + 1} | ${MandingAliases.label(a.figure)} ${a.code} ${a.calculation} | " +
                      "${MandingAliases.label(b.figure)} ${b.code} ${b.calculation}"
                  },
                visualAids = listOf(HumanTranslationLayer.humanizeCourseText("Poids Abdaḥ = 1, 2, 4, 8 · Poids Bazdaḥ = 2, 7, 4, 8")),
              ),
            ),
        ),
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m9_2_al_qawl_motions"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 9.2"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Al-Qawl al-Jāmīʿ fī ʿIlm al-Raml — Shaykh Muḥammad Sās"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("pp. 14, 31 (table تسكين الأشكال الأربعة / أدح)"),
          title = HumanTranslationLayer.humanizeCourseText("Le mouvement des figures selon Al-Qawl al-Jāmīʿ"),
          summary =
            HumanTranslationLayer.humanizeCourseText(
              "Le manuscrit répartit les 16 figures en quatre groupes : خارج (sortante), داخل (entrante), " +
                "منقلب (mobile) et ثابت (fixe), d'après les rangs 1 et 4."
            ),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("1xx2 = خارج (sortante) : أحيان، نصرة خارجة، قبض خارج، عتبة خارجة."),
              HumanTranslationLayer.humanizeCourseText("2xx1 = داخل (entrante) : نصرة داخلة، عتبة داخلة، أنكيس، قبض داخل."),
              HumanTranslationLayer.humanizeCourseText("1xx1 = منقلب (mobile) : نقي الخد، طريق، عقلة، جودلة."),
              HumanTranslationLayer.humanizeCourseText("2xx2 = ثابت (fixe) : حمرة، بياض، اجتماع، الجماعة."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(1, HumanTranslationLayer.humanizeCourseText("Al-Laḥyān — sortante selon Al-Qawl")),
              CourseFigureFocus(3, HumanTranslationLayer.humanizeCourseText("Al-Qabḍ al-Khārij — sortante canonique")),
              CourseFigureFocus(2, HumanTranslationLayer.humanizeCourseText("Al-Qabḍ al-Dākhil — entrante canonique")),
              CourseFigureFocus(4, HumanTranslationLayer.humanizeCourseText("Al-Jamāʿa — fixe canonique")),
            ),
          detailedLessons =
            listOf(
              CourseLessonSection(
                lessonRef = HumanTranslationLayer.humanizeCourseText("9.2.1"),
                heading = HumanTranslationLayer.humanizeCourseText("Table des quatre mouvements [A]"),
                arabicTerms = HumanTranslationLayer.humanizeCourseText("خارج · داخل · منقلب · ثابت"),
                body = HumanTranslationLayer.humanizeCourseText("Règle des rangs extrêmes, relevée pp. 14 et 31 du manuscrit."),
                keyFormulaOrTable =
                  FigureMotion.entries.joinToString("\n") { motion ->
                    motion.label + " : " + AlTourabFigures.all
                      .filter { GeomancyDoctrines.motionFor(it, DoctrineId.MOTION_EXTREMES) == motion }
                      .joinToString(", ") { "${it.westAfricanName} ${it.code}" }
                  },
                visualAids = listOf(HumanTranslationLayer.humanizeCourseText("1xx2 = Sortante · 2xx1 = Entrante · 1xx1 = Mobile · 2xx2 = Fixe")),
              ),
              CourseLessonSection(
                lessonRef = HumanTranslationLayer.humanizeCourseText("9.2.2"),
                heading = HumanTranslationLayer.humanizeCourseText("Contradiction conservée avec l'encyclopédie"),
                arabicTerms = HumanTranslationLayer.humanizeCourseText("اختلاف المناهب"),
                body =
                  HumanTranslationLayer.humanizeCourseText(
                    "L'encyclopédie du projet attribue un mouvement différent à certaines figures. " +
                      "L'application ne choisit pas : les deux méthodes restent sélectionnables."
                  ),
                keyFormulaOrTable =
                  AlTourabFigures.all.filter {
                    GeomancyDoctrines.motionFor(it, DoctrineId.MOTION_EXTREMES) !=
                      GeomancyDoctrines.motionFor(it, DoctrineId.ENCYCLOPEDIA_MOTION)
                  }.joinToString("\n") {
                    "${it.code} ${it.westAfricanName} : Al-Qawl = " +
                      "${GeomancyDoctrines.motionFor(it, DoctrineId.MOTION_EXTREMES).label} ; " +
                      "Encyclopédie = ${it.motion.label}"
                  },
              ),
            ),
        ),
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m9_3_figures_fixes"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 9.3"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Al-Fulk al-Mashḥūn, p. 37 imprimée (PDF 39) · Al-Qawl al-Jāmīʿ, pp. 14 et 31"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("باب تسكين الحروف · الأشكال الثوابت"),
          title = HumanTranslationLayer.humanizeCourseText("Les quatre figures fixes : deux doctrines attestées"),
          summary =
            HumanTranslationLayer.humanizeCourseText(
              "Al-Fulk appelle les formes quatre الأواخر (les quatre dernières figures du taskīn des Lettres) " +
                "les formes الثوابت. Al-Qawl, lui, classe deux d'entre elles comme mobiles. Les deux règles sont conservées."
            ),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("Al-Fulk p. 37 : « ومن عجيب الإتفاق أن هذه الأشكال الأربعة هي الأشكال الثوابت » — م/2222, ن/1221, س/2112, ع/1111."),
              HumanTranslationLayer.humanizeCourseText("Al-Qawl p. 14 et p. 31 : عقلة (1221) et طريق (1111) figurent dans les منقلبة (mobiles)."),
              HumanTranslationLayer.humanizeCourseText("Propriété mathématique : ces quatre codes sont les seuls invariants par renversement des quatre rangs."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(4, HumanTranslationLayer.humanizeCourseText("Moussa / الجماعة — 2222, fixe dans les deux livres")),
              CourseFigureFocus(6, HumanTranslationLayer.humanizeCourseText("Solomana / العقلة — 1221, fixe pour Al-Fulk, mobile pour Al-Qawl")),
              CourseFigureFocus(15, HumanTranslationLayer.humanizeCourseText("Ali / الاجتماع — 2112, fixe dans les deux livres")),
              CourseFigureFocus(16, HumanTranslationLayer.humanizeCourseText("Taliki / الطريق — 1111, fixe pour Al-Fulk, mobile pour Al-Qawl")),
            ),
          detailedLessons =
            listOf(
              CourseLessonSection(
                lessonRef = HumanTranslationLayer.humanizeCourseText("9.3.1"),
                heading = HumanTranslationLayer.humanizeCourseText("Les quatre figures palindromes [A]"),
                arabicTerms = HumanTranslationLayer.humanizeCourseText("الأشكال الثوابت"),
                body = HumanTranslationLayer.humanizeCourseText("Citation littérale du manuscrit et identification des figures par le taskīn des Lettres."),
                keyFormulaOrTable =
                  listOf("2222", "1221", "2112", "1111").joinToString("\n") { code ->
                    val figure = AlTourabFigures.all.first { it.code == code }
                    "$code · ${MandingAliases.label(figure)} · ${figure.arabicName} · " +
                      "renversé = ${GeomancyDoctrines.reversedCode(figure)}"
                  },
                visualAids = listOf(HumanTranslationLayer.humanizeCourseText("Même lecture de haut en bas et de bas en haut")),
              ),
            ),
        ),
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m9_4_elements_doctrines"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 9.4"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Al-Fulk / Manbaʿ (rangs 1+2) · règle des extrémités · encyclopédie du projet"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("Tableaux comparatifs des éléments"),
          title = HumanTranslationLayer.humanizeCourseText("Trois classements élémentaires côte à côte"),
          summary =
            HumanTranslationLayer.humanizeCourseText(
              "Le même code peut recevoir trois éléments différents selon la méthode. " +
                "Aucune n'est supprimée : le défaut est la méthode la plus citée (rangs 1+2), " +
                "suivie de celle d'al-Ṭūkhī."
            ),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("Rangs 1+2 [A] : 11 = Feu, 12 = Air, 21 = Eau, 22 = Terre (Ṭabīʿa / Sakzaj)."),
              HumanTranslationLayer.humanizeCourseText("Rangs 1+4 [C] : 1xx2 = Feu, 1xx1 = Air, 2xx1 = Eau, 2xx2 = Terre."),
              HumanTranslationLayer.humanizeCourseText("Encyclopédie [B] : élément attribué figure par figure."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(1, HumanTranslationLayer.humanizeCourseText("Adama : Air par les rangs 1+2, Feu dans l'encyclopédie")),
              CourseFigureFocus(8, HumanTranslationLayer.humanizeCourseText("Lomara : Eau par les rangs 1+2, Feu dans l'encyclopédie")),
              CourseFigureFocus(12, HumanTranslationLayer.humanizeCourseText("Malidjou : Eau par les rangs 1+2, Terre dans l'encyclopédie")),
              CourseFigureFocus(16, HumanTranslationLayer.humanizeCourseText("Taliki : Feu par les rangs 1+2, Eau dans l'encyclopédie")),
            ),
          detailedLessons =
            listOf(
              CourseLessonSection(
                lessonRef = HumanTranslationLayer.humanizeCourseText("9.4.1"),
                heading = HumanTranslationLayer.humanizeCourseText("Tableau des divergences élémentaires"),
                arabicTerms = HumanTranslationLayer.humanizeCourseText("العناصر · اختلافها"),
                body = HumanTranslationLayer.humanizeCourseText("Comparaison des 16 figures selon les trois méthodes conservées par l'application."),
                keyFormulaOrTable =
                  AlTourabFigures.all.sortedBy { it.id }.joinToString("\n") { figure ->
                    "${figure.code} ${MandingAliases.label(figure)} : " +
                      "rangs1+2 = ${GeomancyDoctrines.elementFor(figure, DoctrineId.ELEMENT_FIRST_TWO)} ; " +
                      "extrémités = ${GeomancyDoctrines.elementFor(figure, DoctrineId.ELEMENT_EXTREMES)} ; " +
                      "encyclopédie = ${GeomancyDoctrines.elementFor(figure, DoctrineId.ENCYCLOPEDIA_ELEMENT)}"
                  },
              ),
            ),
        ),
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m9_5_toukhi_variants"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 9.5"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Cheikh ʿAbd al-Fattāḥ al-Sayyid al-Ṭūkhī — Bulūgh al-Amal & Manbaʿ Uṣūl al-Raml"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("Cours Fondements, tableau M1–M16 · Leçons 21–30 des Tasākīn"),
          title = HumanTranslationLayer.humanizeCourseText("La variante de Cheikh al-Ṭūkhī"),
          summary =
            HumanTranslationLayer.humanizeCourseText(
              "Le cours de référence du projet donne une grille de repos M1–M16 où chaque maison porte " +
                "un élément et un mouvement. Cette variante est conservée aux côtés des tables d'Al-Fulk et d'Al-Qawl."
            ),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("M1 Djanfa Almamy 1121 — Feu, Mobile ; M2 Adama 1222 — Air, Fixe."),
              HumanTranslationLayer.humanizeCourseText("M3 Malidjou 2111 — Eau, Entrante ; M4 Bayaro 2212 — Terre, Sortante."),
              HumanTranslationLayer.humanizeCourseText("Manbaʿ, leçon 25 : تسكين سكذج وتسكين الطبائع — regroupement par quatuors élémentaires."),
              HumanTranslationLayer.humanizeCourseText("Les tasākīn Ḥadbaʾ, ʿAlkhad et Sakzaj sont documentés dans les leçons 23–25, mais leurs grilles restent [C]."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(14, HumanTranslationLayer.humanizeCourseText("Djanfa Almamy — M1 dans la variante al-Ṭūkhī")),
              CourseFigureFocus(1, HumanTranslationLayer.humanizeCourseText("Adama — M2 dans la variante al-Ṭūkhī")),
              CourseFigureFocus(12, HumanTranslationLayer.humanizeCourseText("Malidjou — M3 dans la variante al-Ṭūkhī")),
              CourseFigureFocus(9, HumanTranslationLayer.humanizeCourseText("Bayaro — M4 dans la variante al-Ṭūkhī")),
            ),
          detailedLessons =
            listOf(
              CourseLessonSection(
                lessonRef = HumanTranslationLayer.humanizeCourseText("9.5.1"),
                heading = HumanTranslationLayer.humanizeCourseText("Grille M1–M16 d'al-Ṭūkhī [B]"),
                arabicTerms = HumanTranslationLayer.humanizeCourseText("تسكين الشيخ الطوخي"),
                body = HumanTranslationLayer.humanizeCourseText("Tableau du cours Fondements, confronté à la grille Bazdaḥ d'Al-Fulk."),
                keyFormulaOrTable =
                  "Bazdaḥ (Al-Fulk) : " + AlTourabTaskins.allFiguresFor(TaskinType.BAZDAA)
                    .map { AlTourabFigures.findById(it).code }.joinToString(" ") +
                    "\nṬūkhī (Fondements) : " + listOf(
                    "1121", "1222", "2111", "2212", "1111", "1212", "2122", "2221",
                    "1122", "1221", "2112", "2211", "1112", "1211", "2121", "2222",
                  ).joinToString(" "),
              ),
            ),
        ),
        CourseModule(
          id = HumanTranslationLayer.humanizeCourseText("m9_6_unconfirmed_grids"),
          moduleNumber = HumanTranslationLayer.humanizeCourseText("Module 9.6"),
          bookCitation = HumanTranslationLayer.humanizeCourseText("Manbaʿ Uṣūl al-Raml et manuscrits scannés du corpus"),
          chapterRef = HumanTranslationLayer.humanizeCourseText("Leçons 23–26 · taskīn Ḥadbaʾ / ʿAlkhad / Sakzaj / Sakzaj des Éléments"),
          title = HumanTranslationLayer.humanizeCourseText("Les grilles non confirmées : honnêteté documentaire"),
          summary =
            HumanTranslationLayer.humanizeCourseText(
              "Neuf taskīns restent sans tableau exploitable dans les sources lues. " +
                "L'application affiche pour eux une grille neutre et le marqueur [C] : " +
                "elle ne les présente jamais comme attestés."
            ),
          classicalRules =
            listOf(
              HumanTranslationLayer.humanizeCourseText("[C] TUSI, SHUSHTARI, HABASHI, FIFTH, FULK_MASHHUN, HADBAA, ALKHAD, SAKZAJ, ALBAIYA : grille neutre."),
              HumanTranslationLayer.humanizeCourseText("[C] AYQAGH : grille du manuscrit invalide (النقي الخد dupliqué), conservée mais non sélectionnable."),
              HumanTranslationLayer.humanizeCourseText("La règle la plus citée est active par défaut ; l'utilisateur peut choisir toute autre doctrine."),
            ),
          featuredFigures =
            listOf(
              CourseFigureFocus(1, HumanTranslationLayer.humanizeCourseText("Adama — figure de référence pour vérifier une grille")),
              CourseFigureFocus(2, HumanTranslationLayer.humanizeCourseText("Ousmana — paire canonique du القبض الداخل")),
              CourseFigureFocus(3, HumanTranslationLayer.humanizeCourseText("Inzan — paire canonique du القبض الخارج")),
              CourseFigureFocus(4, HumanTranslationLayer.humanizeCourseText("Moussa — figure fixe canonique")),
            ),
          detailedLessons =
            listOf(
              CourseLessonSection(
                lessonRef = HumanTranslationLayer.humanizeCourseText("9.6.1"),
                heading = HumanTranslationLayer.humanizeCourseText("Lire les marqueurs de fiabilité"),
                arabicTerms = HumanTranslationLayer.humanizeCourseText("درجات الوثاقة"),
                body =
                  HumanTranslationLayer.humanizeCourseText(
                    "[A] = lu directement sur le manuscrit ; [B] = alias ou synthèse ; " +
                      "[C] = non confirmé ou invalide. L'échelle propre aux taskīn est distincte de celle du moteur."
                  ),
                keyFormulaOrTable = "[A] 9 grilles · [B] 3 alias/synthèses · [C] 10 grilles non confirmées ou invalides",
              ),
            ),
        ),
      ),
  )
