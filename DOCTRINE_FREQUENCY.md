# Fréquence des doctrines dans le corpus

Comptage automatique (`tools/count_doctrines.py`) sur les PDF de `geomancie/doc pdf`.
Le texte est normalisé (diacritiques et espaces retirés) et lu dans les deux sens, car plusieurs manuscrits ont une couche texte inversée par l'OCR.
Un livre est compté une fois par doctrine dès qu'une page contient les marqueurs de cette doctrine.

| Doctrine | Livres | Pages | Défaut |
|---|---:|---:|---|
| Éléments par rangs 1+2 (Ṭabīʿa / Sakzaj) | 4 | 47 | oui |
| Éléments par rangs extrêmes | 0 | 0 | non |
| Mouvement par rangs extrêmes (أدح / الأضداد) | 2 | 28 | oui |
| Mouvement par la paire al-Qabḍ | 1 | 71 | non |
| Figures fixes palindrome (الأشكال الثوابت) | 1 | 3 | non |

## Détail par ouvrage

### Éléments par rangs 1+2 (Ṭabīʿa / Sakzaj)
- __الفلك المشحون في علم الرمل المصون_.pdf : pages 21, 36, 39, 40, 41, 42, 46, 47, 57, 58, 59, 75, 80, 97, 109, 143, 186, 198, 202, 214, 298, 306, 321, 324, 326, 327, 330, 331, 332, 334
- ldpd_13892499_000.pdf : pages 48
- wasilalwulilsh00nabhuoft.pdf : pages 157, 206
- ‎⁨ مخطوطة في علم الرمل⁩.pdf : pages 143

### Éléments par rangs extrêmes
_Aucune occurrence dans les textes exploitables._

### Mouvement par rangs extrêmes (أدح / الأضداد)
- __الفلك المشحون في علم الرمل المصون_.pdf : pages 35, 107, 126, 138, 148, 151, 152, 155, 169, 178, 180, 181, 182, 183, 187, 195, 196, 199, 202, 205, 235
- __القول-الجامع-في-علم-الرمل-28-10_.pdf : pages 13, 14, 31, 39, 44, 48, 49

### Mouvement par la paire al-Qabḍ
- __الفلك المشحون في علم الرمل المصون_.pdf : pages 22, 23, 24, 38, 44, 45, 47, 49, 50, 51, 52, 56, 62, 71, 72, 79, 90, 100, 101, 103, 104, 114, 115, 116, 122, 127, 139, 146, 148, 151

### Figures fixes palindrome (الأشكال الثوابت)
- __الفلك المشحون في علم الرمل المصون_.pdf : pages 39, 344, 349
