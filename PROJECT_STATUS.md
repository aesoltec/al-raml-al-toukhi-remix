# 📋 Cahier des charges général — Projet Al-Raml Al-Toukhi Remix

> **But de ce fichier :** permettre à n'importe quel LLM (ou développeur humain) de reprendre ce projet à zéro, sans perdre le contexte, les conventions, l'état d'avancement et les tâches restantes.  
> **Ce fichier doit être mis à jour à chaque session de travail** (ajout de tâches complétées, modification du statut, ajouts de nouveaux fichiers, etc.).

---

## 1. Vue d'ensemble du projet

| Champ | Valeur |
|-------|--------|
| **Nom de l'application** | Al-Raml Al-Toukhi Remix |
| **Package / ApplicationId** | `com.example.remix` |
| **Nom du projet root** | `al-raml-al-toukhi-remix` |
| **Domaine** | Géomancie (ʿIlm al-Raml) — application Android éducative et prédictive |
| **Public cible** | Débutants complets ("enfants de maternelle") |
| **GitHub (public)** | https://github.com/aesoltec/al-raml-al-toukhi-remix |
| **Dernier commit connu** | `9cc8faa` (feat: humanize course texts, add UI tests, fix test file names) |
| **APK généré** | `apk/Al-Raml-Al-Toukhi-Remix-debug.apk` (18.7 MB) |
| **DOCX généré** | `cours_complet_geomancie.docx` (~147 000 mots, ~294 pages) |
| **Répertoire de travail** | `C:\Users\pro\Documents\dev opencode\Geomancie\al-raml-al-toukhi-23-nov-2026-11-41-30` |

### Philosophie pédagogique
- Tous les textes doivent être compréhensibles par un débutant total.
- Terminologie unifiée : **Nom Ouest-Africain (Nom Arabe)**.
- Les figures sont représentées par des **points (• et ••)**, jamais par du code binaire seul.
- Aucun pas, aucune leçon, aucun écran ne doit rester incomplet.

---

## 2. Stack technique

| Couche | Technologie | Version / Détail |
|--------|-------------|------------------|
| Langage | Kotlin | Natif |
| Framework UI | Jetpack Compose | Material 3 |
| Injection de dépendances | — | Non utilisé (objets / singletons) |
| Base de données | Room | Version 2 avec `MIGRATION_1_2` explicite |
| Navigation | Compose Navigation | Routes déclarées dans `MainActivity.kt` |
| Build | Gradle | 9.3.1 |
| JDK | Android Studio JBR | `C:\Program Files\Android\Android Studio\jbr` |
| Android SDK | `C:\Users\pro\AppData\Local\Android\Sdk` |
| Tests | JUnit + Compose UI tests | 62 tests unitaires (module `geomancy`) |
| API externe | RouterOS API 8728 | Intégration système (non liée au cœur géomancie) |

---

## 3. Structure des dossiers (racine du projet)

```
al-raml-al-toukhi-23-nov-2026-11-41-30/
├── apk/
│   └── Al-Raml-Al-Toukhi-Remix-debug.apk
├── cours_complet_geomancie.docx
├── PROJECT_STATUS.md  <-- ce fichier
├── geomancy/            # Module bibliothèque (métier géomancie)
│   └── src/main/java/com/example/geomancy/
│       ├── AlTourabFigures.kt              # 16 figures, codes, noms, visuels
│       ├── AlTourabHouses.kt               # 16 maisons, taskinRulerId, taskinFigureId, dignités, 15 taskīn
│       ├── AlTourabTaskins.kt              # 21 taskīn (9 grilles confirmées [A], 2 partielles [B], 10 temporaires [C]) + TaskinReference
│       ├── AlTourabGeomancyEngine.kt       # Moteur de prédiction principal (80k+ lignes)
│       ├── GeomancyModels.kt               # HouseInfo, ChartHouse, TakhtReading, etc.
│       ├── GeomancyCourseModels.kt         # CourseFigureFocus, CourseTakhtExample, etc.
│       ├── GeomanticFigureEncyclopedia.kt  # Encyclopédie 16 figures
│       ├── HumanTranslationLayer.kt        # humanizeCourseText() pour débutants
│       ├── NonSourcedPredictions.kt        # Fonctions [D] non sourcées
│       ├── ReliabilityMarkers.kt           # Niveaux [A]/[B]/[C]/[D]
│       ├── ReliabilityAnnotation.kt        # @Reliability annotation
│       ├── InteractiveLessonsData.kt       # 10 leçons interactives
│       ├── InteractiveLessonsExtra.kt      # Leçons Manba', Bahri, Qawl, Manuscrits
│       ├── ExercisesData.kt                # 26 exercices avec corrections
│       ├── PedagogicalContent.kt           # 10 concepts débutants
│       ├── ThemeExamplesData.kt            # 4 exemples de thèmes complets
│       ├── ComprehensiveEnrichmentLessons.kt # 10 leçons supplémentaires
│       ├── TourabCourseData.kt
│       ├── TourabManbaCourseDataPart1.kt
│       ├── TourabManbaCourseDataPart2.kt
│       ├── BahriAndQawlCourseData.kt
│       ├── ManuscriptsCourseData.kt
│       ├── FoundationsCourseData.kt
│       ├── FondementsCourseData.kt
│       └── ... (autres fichiers de cours)
│   └── src/test/java/com/example/geomancy/
│       ├── AlTourabGeomancyEngineTest.kt
│       └── GeomancyCoursesCatalogTest.kt
├── app/                 # Module application (UI)
│   └── src/main/java/com/example/
│       ├── MainActivity.kt                 # Routes ROUTE_LESSONS, ROUTE_EXERCISES, etc.
│       ├── ui/screens/
│       │   ├── CoursesScreen.kt
│       │   ├── EncyclopediaScreen.kt
│       │   ├── InteractiveLessonsScreen.kt
│       │   ├── ExercisesScreen.kt
│       │   └── CastScreen.kt (écran principal)
│       ├── ui/components/
│       │   └── AppDrawerContent.kt
│       └── data/
│           ├── FigureEncyclopediaDatabase.kt  # Room DB v2 + MIGRATION_1_2
│           ├── FigureEncyclopediaMigration.kt
│           ├── GeomanticFigureDao.kt          # clearAll()
│           └── FigureEncyclopediaRepository.kt # reseedWithEncyclopedia()
└── ...
```

---

## 4. Règles de codage et conventions (obligatoires)

1. **Terminologie** : Toujours `Nom Ouest-Africain (Nom Arabe)` — jamais l'inverse, jamais de doublons (ex: "Bayada (Bayaro (Al-Bayāḍ))" → "Bayaro (Al-BayāḂ)").
2. **Figures** : Représentation visuelle avec `•` et `••` (champs `visualRepresentation`). Ne pas utiliser uniquement le code binaire.
3. **Fiabilité** : Marquer les fonctions de prédiction non sourcées avec `@Reliability(level = ReliabilityLevel.D)` et les isoler dans `NonSourcedPredictions.kt`.
4. **Base de données** : Utiliser `MIGRATION_1_2` explicite, **jamais** `fallbackToDestructiveMigration`.
5. **Aucun placeholder** : Interdiction de laisser `// TODO`, `// FIXME` ou `print()` de test.
6. **Nommage interne** : Préfixe `AlTourab` (pas `AlToukhi` dans le code). Préserver "Cheikh al-Ṭūkhī" uniquement comme référence historique/source.
7. **Tests** : Tout nouveau code doit être couvert par des tests unitaires ou UI. Ne pas casser les 62 tests existants.
8. **Fichiers de cours** : Utiliser `humanizeCourseText()` sur `classicalRules` et `summary`. Ajouter `visualAids` partout où possible.
9. **Git** : Commits descriptifs en français ou anglais, préfixés par `feat:`, `fix:`, `refactor:`, etc.

---

## 5. État d'avancement (Fait / En cours / Bloqué)

### ✅ Complété
- Renommage app/projet/package vers "Remix" (`rootProject.name`, `app_name`, `applicationId = com.example.remix`)
- Création de `GeomanticFigureEncyclopedia.kt` (16 figures, noms unifiés, visuels, significations)
- Création de `HumanTranslationLayer.kt` avec `humanizeCourseText()`
- Création de `ReliabilityMarkers.kt` et `ReliabilityAnnotation.kt` (@Reliability)
- Création de `InteractiveLessonsData.kt` (10 leçons) + `InteractiveLessonsExtra.kt` (Manba', Bahri, Qawl, Manuscrits)
- Création de `ExercisesData.kt` (26 exercices avec corrections)
- Création de `PedagogicalContent.kt` (10 concepts débutants)
- Création de `ThemeExamplesData.kt` (4 exemples de thèmes)
- Création de `ComprehensiveEnrichmentLessons.kt` (10 leçons supplémentaires)
- Intégration encyclopédie dans Room DB (version 2, `MIGRATION_1_2`, `clearAll()`, `reseedWithEncyclopedia()`)
- Unification terminologique dans tous les fichiers de cours
- Correction des doublons de termes unifiés
- Génération DOCX cours complet (~294 pages)
- Compilation APK réussie (`Al-Raml-Al-Toukhi-Remix-debug.apk`, 18.7 MB)
- Création repo GitHub public et push du code
- `FiguresCatalogScreen.kt`, `CoursesScreen.kt`, `EncyclopediaScreen.kt`, `InteractiveLessonsScreen.kt`, `ExercisesScreen.kt`
- `AppDrawerContent.kt` mis à jour (Leçons Interactives, Exercices Pratiques)
- Tous les fichiers de cours ont des `visualAids`
- Ajout du champ `taskinFigureId` à `HouseInfo` (Grille Taskīn zanāti M1→M16)
- Création de `AlTourabTaskins.kt` — support des 15 taskīn (ZANATI, TUSI, SHUSHTARI, HABASHI, FIFTH, FULK_MASHHUN, HADBAA, ALKHAD, SAKZAJ, ABDAAH, ALBAIYA, ALURUF, ABJAD, BAZDAA, KHALAFBARBAR)
- Ajout des fonctions `taskinFigureIdFor()`, `allTaskinFiguresFor()`, `isFigureAtRestIn()`, `restHouseFor()`, `allTaskinTypes` dans `AlTourabHouses.kt`
- `TaskinType` enum ajouté à `GeomancyModels.kt` (inclut FULK_MASHHUN, HADBAA, ALKHAD, SAKZAJ, ABDAAH, ALBAIYA, ALURUF, ABJAD, BAZDAA, KHALAFBARBAR)
- Taskīn zanāti rempli avec certitude (figure n dans maison n)
- Taskīn FULK_MASHHUN : grille historique [1, 2, 3, 4, 14, 13, 7, 8, 9, 10, 11, 12, 5, 6, 16, 15] initialement attribuée à la page 36. Audit du 03/12 : aucun tableau 16 maisons explicite retrouvé à cette page → fiabilité dégradée à **[C]** (grille conservée pour compatibilité, non confirmée).
- Taskīns HADBAA, ALKHAD, SAKZAJ, ABDAAH, ALBAIYA, ALURUF, ABJAD, BAZDAA, KHALAFBARBAR ajoutés à l'enum (grilles temporaires = zanati)
- Taskīn TUSI, SHUSHTARI, HABASHI, FIFTH : structure créée, permutations à confirmer depuis sources manuscrites
- Sélecteur de taskin intégré dans `TakhtScreen` (FilterChips) ; état `taskinType` dans `GeomancyUiState` et méthode `updateTaskinType` dans ViewModel
- 9 grilles confirmées [A] relevées dans `__الفلك المشحون في علم الرمل المصون_.pdf` (dossier `doc pdf`), page par page :
  - ABJAD (pp. 42–43 / PDF 44–45), ABDAAH (p. 54 / PDF 56), ALURUF = الحروف (p. 35 / PDF 37), BAZDAA = يزدح / العدد والمدد (pp. 46–47 / PDF 48–49), TABIIA (p. 56 / PDF 58), MIZAJ (p. 46 / PDF 48), SUKNA (p. 51 / PDF 53), DAIRA / الأصل (p. 49 / PDF 51), ADHDAD (p. 51 / PDF 53)
  - AYQAGH [B] : le manuscrit répète النقي الخد en maisons 10 et 13 (lecture à revérifier)
  - KHALAFBARBAR [B] : alias de ABDAAH (« تسكين ابدح للشيخ خلف البربري »)
- `TaskinReference` (nom arabe, source, fiabilité A/B/C, grille, note) ajouté dans `AlTourabTaskins.kt` ; libellés du sélecteur enrichis
- Restent [C] (grille neutre, non confirmée) : TUSI, SHUSHTARI, HABASHI, FIFTH, FULK_MASHHUN, HADBAA, ALKHAD, SAKZAJ, ALBAIYA
- **À compléter plus tard (recherche infructueuse, 04/12/2026)** : SAKZAJ et les 8 autres grilles `[C]`. `mnba asol alrml.pdf` (leçon 25) = prose sans tableau ; planches-contact des 368 et 170 pages du Manbaʿ = aucun tableau 16 cases ; mot سكذج absent des couches texte. Reprendre avec des captures d'écran fournies par l'utilisateur.
- Tests : 45 tests unitaires passent (dont 6 nouveaux `AlTourabTaskinsTest`)
- Compilation Gradle réussie (`:geomancy:test`, `:app:compileDebugKotlin`)

### 🔲 En cours / À faire immédiatement (Next Move)
1. Appliquer `humanizeCourseText()` aux fichiers de cours restants (`BahriAndQawlCourseData.kt`, `ManuscriptsCourseData.kt`, etc.)
2. Ajouter `visualAids` aux modules de cours qui en manquent encore
3. Ajouter des tests UI (Compose) pour `FiguresCatalogScreen`, `CoursesScreen`, `EncyclopediaScreen`
4. Régénérer l'APK et le pousser dans `apk/`
5. Marquer les fonctions [D] restantes du moteur avec `@Reliability` annotation
6. Compléter les 4 taskīn restants (TUSI, SHUSHTARI, HABASHI, FIFTH) depuis les sources manuscrites
7. Pousser sur GitHub après chaque modification significative

### 🔲 Bloqués / À faire plus tard (nécessitent beaucoup de temps)
- "Compléter les cours pour chaque source" — centaines de lignes à étendre dans les fichiers Kotlin
- "Créer des leçons interactives pour chaque source" — génériques faites, spécifiques par source incomplètes
- "Ajouter les représentations visuelles dans les cours textuels" — partie faite, reste à généraliser
- "Améliorer la pédagogie" — réécriture complète des textes techniques via `humanizeCourseText`

---

## 6. Workflow pour le prochain LLM (instructions d'usage)

À chaque nouvelle session, le LLM doit :

1. **Lire `PROJECT_STATUS.md`** en entier pour comprendre l'état du projet.
2. **Vérifier Git** : `git status`, `git log --oneline -5` pour voir les derniers changements.
3. **Lire les fichiers modifiés récemment** si besoin pour reprendre le contexte.
4. **Choisir une tâche dans la section "À faire immédiatement"**.
5. **Implémenter** en respectant les règles de la section 4.
6. **Tester** : lancer `./gradlew :geomancy:test` et `./gradlew :app:assembleDebug`.
7. **Mettre à jour `PROJECT_STATUS.md`** : déplacer la tâche de "À faire" vers "Fait", ajouter les nouveaux fichiers créés, ajuster le statut.
8. **Commiter et pusher** sur GitHub avec un message descriptif.
9. **Si le contexte est trop long / tokens atteints** : résumer la session dans ce fichier puis transmettre `PROJECT_STATUS.md` au prochain LLM.

### Commandes utiles

```powershell
# Se placer dans le projet
cd "C:\Users\pro\Documents\dev opencode\Geomancie\al-raml-al-toukhi-23-nov-2026-11-41-30"

# Variables d'environnement (Windows PowerShell)
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
$env:ANDROID_HOME = "C:\Users\pro\AppData\Local\Android\Sdk"
$env:PATH = "$env:JAVA_HOME\bin;$env:ANDROID_HOME\platform-tools;$env:PATH"

# Compiler le module geomancy
.\.gradle\wrapper\dists\gradle-9.3.1-bin\*\gradle-9.3.1\bin\gradle.bat :geomancy:compileDebugKotlin

# Lancer les tests unitaires
.\.gradle\wrapper\dists\gradle-9.3.1-bin\*\gradle-9.3.1\bin\gradle.bat :geomancy:test

# Générer l'APK debug
.\.gradle\wrapper\dists\gradle-9.3.1-bin\*\gradle-9.3.1\bin\gradle.bat :app:assembleDebug

# Voir le statut git
git status
git log --oneline -10
```

---

## 7. Liens et ressources

- **GitHub repo** : https://github.com/aesoltec/al-raml-al-toukhi-remix (public)
- **APK** : `apk/Al-Raml-Al-Toukhi-Remix-debug.apk`
- **DOCX cours** : `cours_complet_geomancie.docx`
- **PDFs OCR sources** : `C:\Users\pro\Documents\devqoder\geomancie\ocr-indra\full\` (76 fichiers, 17 525 pages)
- **Dernier commit** : `9cc8faa`

---

## 8. Historique des mises à jour de ce fichier

| Date | Version | Modification | Auteur |
|------|---------|--------------|--------|
| 02/12/2026 | 1.0 | Création initiale du cahier des charges | LLM (session actuelle) |
| 02/12/2026 | 1.1 | Ajout des 5 taskīn (ZANATI, TUSI, SHUSHTARI, HABASHI, FIFTH), fichier AlTourabTaskins.kt, enum TaskinType, fonctions d'accès dans AlTourabHouses.kt | LLM (session actuelle) |
| 02/12/2026 | 1.2 | Ajout du taskīn FULK_MASHHUN avec la grille ([1,2,3,4,14,13,7,8,9,10,11,12,5,6,16,15]) initialement dite « page 36 », passage à 6 taskīn — attribution infirmée par l'audit du 03/12, grille désormais [C] | LLM (session actuelle) |
| 02/12/2026 | 1.3 | Ajout des taskins HADBAA, ALKHAD, SAKZAJ, ABDAAH, ALBAIYA, ALURUF, ABJAD, BAZDAA, KHALAFBARBAR — passage à 15 taskīn (grilles temporaires = zanati) | LLM (session actuelle) |
| 02/12/2026 | 1.4 | Intégration du sélecteur de taskin dans TakhtScreen (FilterChips, 15 taskins) ; état taskinType dans GeomancyUiState et méthode updateTaskinType dans ViewModel | LLM (session actuelle) |
| 02/12/2026 | 1.5 | Confirmation de 9 grilles de taskīn depuis Al-Fulk al-Mashḥūn (PDF + captures d'écran) ; ajout de TABIIA, MIZAJ, SUKNA, DAIRA, ADHDAD, AYQAGH ; métadonnées TaskinReference [A]/[B]/[C] ; 6 tests de validation des grilles | LLM (session actuelle) |
| 02/12/2026 | 1.6 | Recompilation `:app:assembleDebug` (BUILD SUCCESSFUL) et mise à jour de `apk/Al-Raml-Al-Toukhi-Remix-debug.apk` | LLM (session actuelle) |
| 02/12/2026 | 1.7 | Thème au repos complet des 16 figures affiché dans TakhtScreen (grille 4×4, points •/••, noms unifiés, source et fiabilité) ; `RestHouseFigure` et `AlTourabTaskins.restTheme()` ; 46 tests unitaires | LLM (session actuelle) |
| 02/12/2026 | 1.8 | Disposition canonique 8/4/2/2 imposée partout : `TakhtLayout` (geomancy) partagé par le nouveau composable `TakhtChartLayout` (TakhtScreen, thème au repos, aperçus de cours du Guide) et l'export PDF des cours ; cases avec M, nom arabe, R (maison de repos), glyphe •/•• et nom unifié ; 48 tests unitaires | LLM (session actuelle) |
| 03/12/2026 | 1.9 | Audit & correction de la suite de tests app : renommage `AlToukhi*`→`AlTourab*`, `CastScreenTest` réécrit (API actuelle + Robolectric), tests Takht/Cours déplacés vers `performScrollToNode` (robustes à l'ajout d'items), fuite de coroutines Room isolée dans `SavedThemeRepositoryTest.tearDown()` ; 78 tests verts (48 geomancy + 30 app) | LLM (session actuelle) |
| 03/12/2026 | 2.0 | Fouille des autres PDF du dossier `doc pdf` : aucune grille exploitable pour les 9 taskīn [C] (manuscrits concernés sans couche texte fiable). Ajout de l'écran « Grilles des Taskīn & Sources » (route `taskins`, item dans le tiroir) affichant pour chaque taskīn sa grille 8/4/2/2, sa source, sa fiabilité et sa note ; correction de l'imbrication des routes `lessons`/`exercises` dans MainActivity ; 79 tests verts | LLM (session actuelle) |
| 03/12/2026 | 2.1 | Correction des 5 points de l'audit : avertissement visuel [B]/[C] dans le sélecteur et le Takht (icône + texte, tests dédiés), documentation FULK_MASHHUN alignée sur [C], second test CastScreenTest restauré, annulation explicite des viewModelScope dans les 2 tests Room au lieu de laisser la base ouverte, rangs 4/2 centrés dans l'export PDF ; 82 tests verts | LLM (session actuelle) |
| 03/12/2026 | 2.2 | Codification couleur des maisons : fond = élément de la figure au repos selon le taskīn (alpha 28 %), figure = couleur de son propre élément (ex. feu dans maison eau → fond bleu 28 %, points orange) ; `restElementFor()` + tests. Ajout des 4 thèmes d'application `ThemeExamplesData` aux Exercices avec la disposition 8/4/2/2. Isolation JVM des classes de tests Robolectric (`forkEvery = 1`) | LLM (session actuelle) |
| 03/12/2026 | 2.3 | Correction des caractères spéciaux mojibakés (UTF‑8 doublement encodé : `Ã©`, `â€™`, `Ø§…`) dans `InteractiveLessonsData.kt` (515 occurrences) et test de non-régression ; correction des listes Exemples/Exercices qui n'affichaient que la puce sans le texte dans `InteractiveLessonsScreen.kt` | LLM (session actuelle) |
| 03/12/2026 | 2.4 | Alignement de la codification couleur sur le classement élémentaire `11=Feu, 12=Air, 21=Eau, 22=Terre` (taskīn al-Ṭabīʿa / Sakzaj ; cycle appliqué par Bazdaḥ) : `GeomanticFigure.elementalClass`, `AlTourabTaskins.restElementalClassFor()`, fond maison 28 % et points figure selon cette classe, légende affichée dans le Takht ; 3 tests dédiés (dont le cycle Bazdaḥ) | LLM (session actuelle) |
| 03/12/2026 | 2.5 | Audit AYQAGH : relecture du manuscrit à 400 dpi confirmant le doublon النقي الخد en M10/M13 et l'absence de الحمرة. Grille classée [C] « invalide », retirée du sélecteur mais conservée et documentée dans l'écran de référence ; échelle A/B/C des taskīn explicitement distinguée de `ReliabilityLevel` dans la documentation | LLM (session actuelle) |
| 04/12/2026 | 3.0 | Modèle multi-doctrines `GeomancyDoctrines` : 7 méthodes conservées même quand elles se contredisent (éléments par rangs 1+2 / par extrémités / encyclopédie ; mouvements par extrémités / par القبض / palindrome / encyclopédie), chacune avec source, page, fiabilité et règle pure. Règle palindrome vérifiée : seules 1221, 2112, 1111, 2222 sont Fixes. Défaut = méthode la plus citée du corpus (éléments rangs 1+2, mouvements extrémités). Sélecteurs persistés dans les Paramètres + accès rapide dans le Takht ; couleurs des maisons/figures pilotées par la doctrine d'élément active ; chapitre « Doctrines » ajouté à la référence. 96 tests verts | LLM (session actuelle) |
| 04/12/2026 | 3.1 | Rectification après lecture attentive d'Al-Fulk pp. 36–42 (PDF) : p. 39 (imprimée 37), « الأشكال الأربعة الأواخر … هي الأشكال الثوابت » désigne précisément م/2222, ن/1221, س/2112, ع/1111 — la règle palindrome est donc bien **attestée [A]** dans ce livre, et non « non sourcée » comme je l'avais dit. Doctrine MOTION_PALINDROME élevée à [A] avec la citation et un test d'appariement avec le taskīn des Lettres ; la contradiction avec Al-Qawl pp. 14/31 reste documentée | LLM (session actuelle) |
| 04/12/2026 | 3.2 | Calculs numériques des taskīns : `TaskinWeighting` (Abdaḥ 1-2-4-8, total 0 → 16 ; Bazdaḥ 2-7-4-8, total mod 16, 0 → 16) avec tableaux complets M1→M16, dont les codes correspondent exactement aux grilles ABDAAH et BAZDAA déjà enregistrées. Registre `MandingAliases` (Oumar, Allah Taala, Djitigui Alba, Idrissa, Youssouf, Mahdi, Mori Zoumana, Taliki Brahima, Massa Solomana…) et affichage des calculs dans l'écran de référence | LLM (session actuelle) |
| 04/12/2026 | 3.3 | Cours comparatif livre par livre : nouveau `comparativeDoctrinesCourseBook` (9ᵉ livre, 6 modules) — grilles attestées d'Al-Fulk, calculs Abdaḥ/Bazdaḥ, mouvements d'Al-Qawl, quatre figures fixes (deux attestations conservées), trois classements élémentaires côte à côte, variante al-Ṭūkhī, grilles [C] et lecture des fiabilités ; tables générées depuis les objets du domaine ; 5 tests dédiés | LLM (session actuelle) |
| 04/12/2026 | 3.4 | (1) Comptage automatique du corpus (`tools/count_doctrines.py`, rapport `DOCTRINE_FREQUENCY.md`) : éléments rangs 1+2 = 4 livres / 47 pages (défaut confirmé), mouvements extrêmes = 2 livres / 28 pages (défaut confirmé), Qabḍ = 1 livre, palindrome = 1 livre, éléments extrêmes = 0 ; mesures injectées dans `Doctrine` et utilisées pour les défauts. (2) Tentative SAKZAJ : `mnba asol alrml.pdf` examiné (leçons 23–27 en prose, pas de tableau 16 maisons) → grille toujours [C], rien d'inventé. (3) APK **release signé** généré (`apk/Al-Raml-Al-Toukhi-Remix-release.apk`, certificat SHA-256 417121e8…), keystore local non versionné (`*.jks` ignoré) ; aucun appareil `adb` branché → contrôle visuel sur appareil non réalisable ici | LLM (session actuelle) |

> *À remplir à chaque session : ajouter une ligne avec la date, la version, les changements et l'auteur (LLM ou humain).*

---

**Fin du cahier des charges.** Ce fichier est le point d'entrée unique pour toute reprise du projet. Ne le supprimez pas, ne le déplacez pas, mettez-le à jour à chaque modification significative.