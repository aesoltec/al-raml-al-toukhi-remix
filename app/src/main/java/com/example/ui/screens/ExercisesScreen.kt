package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.geomancy.AlTourabTaskins
import com.example.geomancy.ExercisesData
import com.example.geomancy.TaskinType
import com.example.geomancy.ThemeExample
import com.example.geomancy.ThemeExamplesData
import com.example.ui.components.TakhtChartCell
import com.example.ui.components.TakhtChartLayout
import com.example.ui.theme.LiquidGlassCard

@Composable
fun ExercisesScreen(
  modifier: Modifier = Modifier,
) {
  var expandedExerciseId by remember { mutableStateOf<String?>(null) }
  val exercises = ExercisesData.getAllExercises()

  LazyColumn(
    modifier = modifier.fillMaxSize().widthIn(max = 760.dp).testTag("exercises_screen_list"),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    item {
      Text(
        text = "Exercices Pratiques",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
      )
    }
    item {
      Text(
        text = " exercices avec corrections détaillées",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
    item {
      Text(
        text = "Thèmes d'application · disposition M8→M1 / M12→M9 / M14–M13 / M15–M16",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
      )
    }
    items(ThemeExamplesData.getAllExamples()) { example ->
      ThemeExampleCard(example = example)
    }
    item {
      Text(
        text = "Exercices avec corrections",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
      )
    }
    items(exercises) { exercise ->
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        onClick = {
          expandedExerciseId = if (expandedExerciseId == exercise.id) null else exercise.id
        },
      ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Row(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Rounded.Edit,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
              )
              Text(
                text = exercise.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
              )
            }
            Text(
              text = "Niveau ",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Text(
            text = exercise.arabicTitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          if (expandedExerciseId == exercise.id) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
              text = "Question :",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
              text = exercise.question,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            if (exercise.hint.isNotEmpty()) {
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = "Indice : ",
                style = MaterialTheme.typography.bodySmall,
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
              text = "Correction :",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = exercise.correction,
              style = MaterialTheme.typography.bodyMedium,
              fontFamily = FontFamily.Monospace,
              color = MaterialTheme.colorScheme.onSurface,
            )
            if (exercise.figureCodes.isNotEmpty()) {
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = "Figures : ",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }
    }
  }
}

/** Un thème complet d'application, affiché dans la disposition canonique 8/4/2/2. */
@Composable
private fun ThemeExampleCard(example: ThemeExample) {
  val figures = remember(example) { ThemeExamplesData.figuresFor(example) }
  val cells = figures.mapIndexed { index, figure ->
    TakhtChartCell(
      houseNumber = index + 1,
      figure = figure,
      arabicHouseName = com.example.geomancy.AlTourabHouses.findByNumber(index + 1).arabicName,
      restElement = AlTourabTaskins.restElementalClassFor(index + 1, TaskinType.ZANATI),
    )
  }

  LiquidGlassCard(
    modifier = Modifier.fillMaxWidth().testTag("theme_example_${example.id}"),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Text(
        text = "${example.title} (${example.arabicTitle})",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
      )
      Text(
        text = example.question,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Text(
        text = if (example.sourceRef.isEmpty()) {
          "Livre et page : exemple pédagogique du projet, sans référence imprimée."
        } else {
          "Livre et page : ${example.sourceRef}"
        },
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      TakhtChartLayout(
        cells = cells,
        onHouseClick = {},
        compact = true,
        testTagPrefix = "theme_example_${example.id}",
      )
      Text(
        text = example.interpretation,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = "Remède : ${example.remedy}",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.tertiary,
      )
    }
  }
}
