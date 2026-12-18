package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.geomancy.AlTourabHouses
import com.example.geomancy.AlTourabTaskins
import com.example.geomancy.GeomanticFigure
import com.example.geomancy.GeomancyDoctrines
import com.example.geomancy.MandingAliases
import com.example.geomancy.TaskinWeighting
import com.example.geomancy.TaskinType
import com.example.ui.components.TakhtChartCell
import com.example.ui.components.TakhtChartLayout
import com.example.ui.theme.AlRamlColors
import com.example.ui.theme.LiquidGlassCard

/**
 * Référence pédagogique des taskīn : pour chaque grille, les 16 figures dans leur
 * maison de repos, la source manuscrite et le niveau de fiabilité.
 */
@Composable
fun TaskinReferenceScreen(
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extColors = AlRamlColors.extended
  // L'écran de référence documente TOUS les taskīn, y compris ceux qui ne sont
  // pas sélectionnables (grille invalide comme AYQAGH).
  val all = TaskinType.entries

  LazyColumn(
    modifier = modifier.fillMaxSize().widthIn(max = 760.dp).testTag("taskin_reference_list"),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    item {
      LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = "Grilles de repos des taskīn",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = "[A] lu directement sur le manuscrit · [B] alias ou lecture partielle · [C] grille neutre, source non trouvée",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }

    item {
      LiquidGlassCard(
        modifier = Modifier.fillMaxWidth().testTag("doctrines_reference_card"),
      ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "Doctrines de classement des figures",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
          )
          GeomancyDoctrines.all.forEach { doctrine ->
            val defaut = doctrine.id == GeomancyDoctrines.defaultElementDoctrine.id ||
              doctrine.id == GeomancyDoctrines.defaultMotionDoctrine.id
            Text(
              text = "${doctrine.name} [${doctrine.reliability}]${if (defaut) " · défaut" else ""}\n" +
                "${doctrine.description}\nSource : ${doctrine.source}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }
    }

    all.forEach { taskin ->
      item(key = taskin.name) {
        val reference = AlTourabTaskins.references.getValue(taskin)
        val cells = remember(taskin) {
          AlTourabTaskins.restTheme(taskin).map { rest ->
            TakhtChartCell(
              houseNumber = rest.houseNumber,
              figure = rest.figure,
              arabicHouseName = AlTourabHouses.findByNumber(rest.houseNumber).arabicName,
              restElement = rest.figure.elementalClass,
            )
          }
        }
        val reliabilityColor =
          when (reference.reliability) {
            'A' -> extColors.fortunate
            'B' -> extColors.mixed
            else -> extColors.unfortunate
          }

        LiquidGlassCard(
          modifier = Modifier.fillMaxWidth().testTag("taskin_reference_card_${taskin.name}"),
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = "${reference.arabicName} [${reference.reliability}]",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = reliabilityColor,
            )
            Text(
              text = if (reference.source.isEmpty()) {
                "Livre et page : source non trouvée (grille neutre)"
              } else {
                "Livre et page : ${reference.source}"
              },
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.testTag("taskin_ref_source_${taskin.name}"),
            )
            if (reference.note.isNotEmpty()) {
              Text(
                text = reference.note,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
            Text(
              text = AlTourabTaskins.restTheme(taskin).joinToString(" · ") { rest ->
                "M${rest.houseNumber} ${MandingAliases.label(rest.figure)} (${rest.figure.code})"
              },
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.testTag("taskin_ref_houses_${taskin.name}"),
            )
            if (taskin == TaskinType.ABDAAH || taskin == TaskinType.BAZDAA) {
              val rows = if (taskin == TaskinType.ABDAAH) {
                TaskinWeighting.abdaTable()
              } else {
                TaskinWeighting.bazdaTable()
              }
              rows.forEach { row ->
                Text(
                  text = "M${row.house} · ${MandingAliases.label(row.figure)} · ${row.code} · ${row.calculation}",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.testTag("taskin_calc_${taskin.name}_${row.house}"),
                )
              }
            }
            TakhtChartLayout(
              cells = cells,
              onHouseClick = { number ->
                onOpenFigureDetail(cells[number - 1].figure)
              },
              compact = true,
              testTagPrefix = "taskin_ref_${taskin.name}",
            )
          }
        }
      }
    }
  }
}

