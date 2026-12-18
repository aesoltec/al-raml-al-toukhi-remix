package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.geomancy.DoctrineId
import com.example.geomancy.Element
import com.example.geomancy.GeomancyDoctrines
import com.example.geomancy.GeomanticFigure
import com.example.geomancy.TakhtLayout
import com.example.ui.theme.AlRamlColors

/**
 * Une case du Takht : maison, figure qui l'occupe, rang de repos (R) et élément
 * de la maison au repos (utilisé pour le fond à 28 % d'opacité).
 */
data class TakhtChartCell(
  val houseNumber: Int,
  val figure: GeomanticFigure,
  val arabicHouseName: String = "",
  val restHouseNumber: Int? = null,
  val restElement: Element? = null,
  val isSelected: Boolean = false,
)

/**
 * Disposition traditionnelle du Takht en 8 / 4 / 2 / 2 :
 *
 * ```
 * M8  M7  M6  M5  M4  M3  M2  M1
 *   M12    M11      M10     M9
 *       M14           M13
 *             M15      M16
 * ```
 *
 * Composable unique à utiliser dès qu'un thème géomantique complet est affiché
 * (Takht, aperçus de cours, exercices, thèmes enregistrés).
 */
@Composable
fun TakhtChartLayout(
  cells: List<TakhtChartCell>,
  onHouseClick: (Int) -> Unit,
  modifier: Modifier = Modifier,
  compact: Boolean = false,
  elementDoctrine: DoctrineId = GeomancyDoctrines.defaultElementDoctrine.id,
  testTagPrefix: String = "takht_chart",
) {
  require(cells.size == 16) { "Un thème géomantique contient exactement 16 maisons, reçu ${cells.size}" }
  val byNumber = remember(cells) { cells.associateBy { it.houseNumber } }
  val gap = if (compact) 3.dp else 4.dp

  fun RowScope.cell(number: Int, weight: Float, fill: Float = 1f): (@Composable () -> Unit) = {
    val cell = byNumber.getValue(number)
    Box(modifier = Modifier.weight(weight), contentAlignment = Alignment.Center) {
      TakhtHouseCell(
        cell = cell,
        compact = compact,
        elementDoctrine = elementDoctrine,
        modifier = Modifier.fillMaxWidth(fill).testTag("${testTagPrefix}_house_$number"),
        onClick = { onHouseClick(number) },
      )
    }
  }

  Column(
    modifier = modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(gap),
  ) {
    TakhtLayout.rows.forEachIndexed { rowIndex, numbers ->
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(gap)) {
        when (rowIndex) {
          0, 1 -> numbers.forEach { number -> cell(number, 1f)() }
          2 -> {
            Spacer(modifier = Modifier.weight(0.5f))
            cell(numbers[0], 3f)()
            cell(numbers[1], 3f)()
            Spacer(modifier = Modifier.weight(0.5f))
          }
          else -> {
            Spacer(modifier = Modifier.weight(3f))
            cell(numbers[0], 2f)()
            Spacer(modifier = Modifier.weight(1f))
            cell(numbers[1], 2f)()
          }
        }
      }
    }
  }
}

@Composable
private fun TakhtHouseCell(
  cell: TakhtChartCell,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  compact: Boolean,
  elementDoctrine: DoctrineId,
) {
  val extColors = AlRamlColors.extended
  val polarityColor = extColors.forPolarity(cell.figure.polarity)
  // Couleur de la figure qui occupe actuellement la maison (Feu=orange, Eau=bleu, ...).
  val figureColor = extColors.forElement(GeomancyDoctrines.elementFor(cell.figure, elementDoctrine))
  // Couleur de la maison au repos selon le taskīn, à 28 % d'opacité.
  val houseColor = cell.restElement?.let { extColors.forElement(it).copy(alpha = 0.28f) }
    ?: MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)

  AnimatedVisibility(
    visible = true,
    enter = fadeIn(animationSpec = tween(250 + (cell.houseNumber * 25))),
  ) {
    Surface(
      modifier = modifier.clickable(onClick = onClick),
      shape = RoundedCornerShape(if (compact) 8.dp else 12.dp),
      color = houseColor,
      border = BorderStroke(
        width = if (cell.isSelected) 1.5.dp else 0.9.dp,
        color = if (cell.isSelected) MaterialTheme.colorScheme.primary else figureColor.copy(alpha = 0.55f),
      ),
    ) {
    Column(
      modifier = Modifier.padding(horizontal = 2.dp, vertical = if (compact) 4.dp else 6.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(if (compact) 1.dp else 2.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "M${cell.houseNumber}",
          style = MaterialTheme.typography.labelSmall.copy(fontSize = if (compact) 9.sp else 10.sp),
          fontWeight = FontWeight.Bold,
          color = polarityColor,
          maxLines = 1,
        )
        if (cell.restHouseNumber != null) {
          Text(
            text = " R${cell.restHouseNumber}",
            style = MaterialTheme.typography.labelSmall.copy(fontSize = if (compact) 8.sp else 9.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
          )
        }
      }
      if (cell.arabicHouseName.isNotEmpty() && !compact) {
        Text(
          text = cell.arabicHouseName,
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          textAlign = TextAlign.Center,
        )
      }
      GeomanticFigureGlyph(
        figure = cell.figure,
        size = if (compact) 22.dp else 28.dp,
        dotColor = figureColor,
        useElementColors = false,
      )
      Text(
        text = cell.figure.westAfricanName,
        style = MaterialTheme.typography.labelSmall.copy(fontSize = if (compact) 8.sp else 9.sp),
        color = figureColor,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Center,
      )
    }
  }
}
}
