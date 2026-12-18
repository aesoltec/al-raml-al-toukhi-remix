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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.geomancy.AlTourabFigures
import com.example.geomancy.Element
import com.example.geomancy.GeomanticFigure
import com.example.ui.components.ElementTag
import com.example.ui.components.GeomanticFigureGlyph
import com.example.ui.theme.AlRamlColors
import com.example.ui.theme.LiquidGlassCard

@Composable
fun LearningPathScreen(
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
  onGoToCast: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val figures = AlTourabFigures.all
  var currentIndex by remember { mutableStateOf(0) }
  val currentFigure = figures[currentIndex]
  val completed = remember { mutableStateOf<BooleanArray>(BooleanArray(figures.size)) }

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
              text = stringResource(R.string.quiz_title),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.primary,
            )
          }
          Text(
            text = "Apprentissage guidé des 16 figures de géomancie ouest-africaine",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Text(
            text = "Figure ${currentIndex + 1} / ${figures.size}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      LiquidGlassCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        elevated = true,
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          GeomanticFigureGlyph(
            figure = currentFigure,
            size = 64.dp,
            useElementColors = true,
            modifier = Modifier.clickable { onOpenFigureDetail(currentFigure) },
          )
          Text(
            text = currentFigure.westAfricanName,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold,
          )
          Text(
            text = "${currentFigure.transliteration} · ${currentFigure.arabicName}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          ElementTag(element = currentFigure.dominantElement)
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Planète : ${currentFigure.planet.englishName}",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "Élément : ${currentFigure.dominantElement.englishName}",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.primary,
            )
          }
          Text(
            text = currentFigure.generalMeaning,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
          )
          Text(
            text = "Code binaire : ${currentFigure.code}  |  Mouvement : ${currentFigure.motion.label}  |  Polarité : ${currentFigure.polarity.label}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
          )
        }
      }

      val progress = if (figures.isEmpty()) 0f else (currentIndex + 1) / figures.size.toFloat()
      Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
      ) {
        LinearProgressIndicator(
          progress = { progress },
          color = MaterialTheme.colorScheme.primary,
          modifier = Modifier.padding(horizontal = 4.dp).height(6.dp),
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        TextButton(
          onClick = { if (currentIndex > 0) currentIndex -= 1 },
          enabled = currentIndex > 0,
        ) {
          Text(text = "Précédente")
        }
        Spacer(modifier = Modifier.weight(1f))
        TextButton(
          onClick = {
            completed.value[currentIndex] = true
            if (currentIndex < figures.size - 1) currentIndex += 1
          },
          enabled = currentIndex < figures.size - 1,
        ) {
          Text(text = if (currentIndex == figures.size - 1) "Terminer" else "Suivante")
        }
      }

      if (currentIndex == figures.size - 1) {
        Text(
          text = "Toutes les figures ont été présentées. Retournez au Quiz pour tester vos connaissances !",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
      }

      Spacer(modifier = Modifier.height(12.dp))
    }
  }
}