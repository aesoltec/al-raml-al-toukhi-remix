package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.geomancy.AlTourabTaskins
import com.example.geomancy.CourseTakhtExample
import com.example.geomancy.GeomanticFigure
import com.example.geomancy.TaskinType
import com.example.ui.theme.AlRamlColors

/**
 * Aperçu interactif du Takht à 16 maisons dans un module de cours, respectant la disposition
 * traditionnelle M8..M1 / M12..M9 / M14..M13 / M15..M16.
 */
@Composable
fun CourseTakhtPreview(
  moduleId: String,
  example: CourseTakhtExample,
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
  onOpenTakhtExample: (CourseTakhtExample) -> Unit,
  modifier: Modifier = Modifier,
) {
  val reading = remember(example) { example.computeReading() }
  val extColors = AlRamlColors.extended

  Surface(
    modifier = modifier.fillMaxWidth().testTag("course_takht_preview_$moduleId"),
    shape = RoundedCornerShape(14.dp),
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
    border = BorderStroke(1.dp, extColors.cardBorder),
  ) {
    Column(
      modifier = Modifier.padding(12.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.GridView,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(18.dp),
        )
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = example.title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = "Source : ${example.sourceRef}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      TakhtChartLayout(
        cells = remember(reading) {
          (1..16).map { number ->
            val house = reading.house(number)
            TakhtChartCell(
              houseNumber = number,
              figure = house.figure,
              arabicHouseName = house.info.arabicName,
              restElement = AlTourabTaskins.restElementalClassFor(number, TaskinType.ZANATI),
            )
          }
        },
        onHouseClick = { number -> onOpenFigureDetail(reading.house(number).figure) },
        compact = true,
        testTagPrefix = "course_takht_preview",
      )

      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        example.interpretationSteps.forEach { step ->
          Text(
            text = "• $step",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
      }

      Button(
        onClick = { onOpenTakhtExample(example) },
        modifier =
          Modifier.fillMaxWidth()
            .minimumInteractiveComponentSize()
            .testTag("course_open_takht_$moduleId"),
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
          contentDescription = null,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text("Ouvrir dans le Takht complet")
      }
    }
  }
}
