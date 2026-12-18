package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.geomancy.AlTourabFigures
import com.example.geomancy.GeomanticFigure
import com.example.ui.components.GeomanticFigureGlyph
import com.example.ui.theme.AlRamlColors
import com.example.ui.theme.LiquidGlassCard

@Composable
fun GlossaryScreen(
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
  onGoToCast: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var query by remember { mutableStateOf("") }

  Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier = Modifier.fillMaxSize().widthIn(max = 740.dp).padding(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      LiquidGlassCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevated = true,
      ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Rounded.AutoAwesome,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(20.dp),
            )
            Text(
              text = stringResource(R.string.glossary_title),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.primary,
            )
          }
          Text(
            text = stringResource(R.string.glossary_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      OutlinedTextField(
        value = query,
        onValueChange = { query = it },
        label = { Text(stringResource(R.string.glossary_search)) },
        leadingIcon = {
          androidx.compose.material3.Icon(
            imageVector = Icons.Rounded.Search,
            contentDescription = null,
          )
        },
        modifier = Modifier.fillMaxWidth().testTag("glossary_search_field"),
        singleLine = true,
      )

      val filtered = GLOSSARY_ENTRIES.filter {
        query.isEmpty() ||
          it.term.lowercase().contains(query.lowercase()) ||
          it.definition.lowercase().contains(query.lowercase())
      }

      if (filtered.isEmpty() && query.isNotEmpty()) {
        Text(
          text = "Aucune entrée ne correspond à « $query »",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.padding(top = 8.dp),
        )
      }

      LazyColumn(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        items(items = filtered, key = { it.term }) { entry ->
          GlossaryEntryCard(
            entry = entry,
            onOpenFigureDetail = onOpenFigureDetail,
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))
    }
  }
}

private data class GlossaryEntry(
  val term: String,
  val arabic: String?,
  val definition: String,
  val figureId: Int?,
)

private val GLOSSARY_ENTRIES = listOf(
  GlossaryEntry(
    term = "Tars",
    arabic = "الطَّرْس",
    definition = "Terme désignant le tirage ou le marquage des points dans le sable lors de la constitution du thème géomantique.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "N’Toro",
    arabic = null,
    definition = "Notion ouest-africaine renvoyant à la force spirituelle ou au souffle animant la figure géomantique lors de l’interprétation.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Figures mères",
    arabic = "الأمهات",
    definition = "Les quatre premières maisons (M1–M4) du Takht, générées directement par le tirage des 16 lignes de points.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Figures filles",
    arabic = "البنات",
    definition = "Les quatre maisons M5–M8, extraites horizontalement des quatre mères (Feu de M1 à M4, puis Air, Eau, Terre).",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Nièces",
    arabic = "الخلائف",
    definition = "Les maisons M9–M12, obtenues par copulation (addition binaire) des paires de mères et de filles.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Témoins",
    arabic = "الشاهدان",
    definition = "Les maisons M13 (témoin droit) et M14 (témoin gauche), issues de la copulation des nièces.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Juge",
    arabic = "القاضي / الميزان",
    definition = "La maison M15, issue de la copulation des deux témoins. Elle synthétise le verdict du thème.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Figure finale (F)",
    arabic = "العاقبة",
    definition = "La maison M16, issue de la copulation du Juge avec le Consultant (M1). Elle indique l’issue de l’affaire.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Consultant",
    arabic = "السائل",
    definition = "La personne qui pose la question, représentée par la Maison 1.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Significateur",
    arabic = "المدلول عليه",
    definition = "La figure occupant la maison primaire du domaine de la question (ex. M7 pour le mariage).",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Signe qui parle",
    arabic = "الشكل الناطق",
    definition = "Figure résultant des opérations de sakira, révélant la tendance dominante de l’affaire.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Ḍamīr",
    arabic = "الضمير",
    definition = "La pensée cachée ou intention intime du consultant, extraite par l’Istikhraj al-Damir.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Sakira",
    arabic = "السائرة",
    definition = "Procédé de détection du signe qui parle par regroupement des maisons éligibles (p. 582-583 du corpus).",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Taskīn",
    arabic = "التسكين",
    definition = "Ordonnancement fixe des 16 figures dans les 16 maisons (ex. Taskīn al-Zanātī, Taskīn al-Ṭabīʿa).",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Saraka / Sacrifice",
    arabic = "الصدقة",
    definition = "Offrande ou acte prescrit par le thème pour orienter favorablement l’issue d’une situation.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Djab / Copulation",
    arabic = "الجمع",
    definition = "Opération binaire combinant deux figures pour en produire une troisième (nièces, témoins, juge, finale).",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Shakla / Chaquila",
    arabic = "شكل / Shakla",
    definition = "Combinaison ou regroupement de maisons et de figures utilisé pour lire l’évolution, la durée et l’orientation du remède.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Takht",
    arabic = "الطَّخْت",
    definition = "Le tableau géomantique complet à 16 maisons (4 mères, 4 filles, 4 nièces, 2 témoins, juge, conséquence).",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Ṣidq al-Raml",
    arabic = "صدق الرمل",
    definition = "Sincérité et validité du thème géomantique, vérifiée par la figure-sceau d’Al-Fulk al-Mashḥūn.",
    figureId = null,
  ),
  GlossaryEntry(
    term = "Mawāzīn",
    arabic = "الموازين",
    definition = "Les quatre balances du thème (M12, M14, M15, M16) servant à l’arbitrage dans les duels.",
    figureId = null,
  ),
)

@Composable
private fun GlossaryEntryCard(
  entry: GlossaryEntry,
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
) {
  val extColors = AlRamlColors.extended
  LiquidGlassCard(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
  ) {
    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = entry.term,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.primary,
          fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.width(4.dp))
        if (entry.arabic != null) {
          Text(
            text = entry.arabic,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        Spacer(modifier = Modifier.weight(1f))
      }
      Text(
        text = entry.definition,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      entry.figureId?.let { figureId ->
        val figure = AlTourabFigures.all.firstOrNull { it.id == figureId }
        if (figure != null) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text(
              text = "Figure associée : ",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            GeomanticFigureGlyph(
              figure = figure,
              size = 28.dp,
              useElementColors = true,
              modifier = Modifier.clickable { onOpenFigureDetail(figure) },
            )
            Text(
              text = figure.westAfricanName,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.primary,
            )
          }
        }
      }
    }
  }
}