package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.geomancy.ChartHouse
import com.example.geomancy.GeomanticFigure
import com.example.geomancy.TakhtReading
import com.example.ui.components.GeomanticFigureGlyph
import com.example.ui.theme.AlRamlColors
import com.example.ui.theme.LiquidGlassCard

@Composable
fun ShaklasCalculatorScreen(
  reading: TakhtReading?,
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
  onGoToCast: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.TopCenter,
  ) {
    if (reading == null) {
      EmptyShaklasState(onGoToCast = onGoToCast)
    } else {
      val houses = reading.houses
      val extColors = AlRamlColors.extended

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
                text = stringResource(R.string.shaklas_title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
              )
            }
            Text(
              text = stringResource(R.string.shaklas_subtitle),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        ShaklaSection(
          title = stringResource(R.string.shaklas_mothers),
          houses = houses.subList(0, 4),
          onOpenFigureDetail = onOpenFigureDetail,
        )

        ShaklaSection(
          title = stringResource(R.string.shaklas_daughters),
          houses = houses.subList(4, 8),
          onOpenFigureDetail = onOpenFigureDetail,
        )

        ShaklaSection(
          title = stringResource(R.string.shaklas_nièces),
          houses = houses.subList(8, 12),
          onOpenFigureDetail = onOpenFigureDetail,
        )

        LiquidGlassCard(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          elevated = true,
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = stringResource(R.string.shaklas_witnesses),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
              )
              Spacer(modifier = Modifier.weight(1f))
            }
            ShaklaFiguresRow(
              houses = houses.subList(12, 14),
              onOpenFigureDetail = onOpenFigureDetail,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = stringResource(R.string.shaklas_judge),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
              )
              Spacer(modifier = Modifier.weight(1f))
            }
            ShaklaFiguresRow(
              houses = houses.subList(14, 15),
              onOpenFigureDetail = onOpenFigureDetail,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = stringResource(R.string.shaklas_final),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
              )
              Spacer(modifier = Modifier.weight(1f))
            }
            val finalHouse = houses[15]
            ShaklaFiguresRow(
              houses = listOf(finalHouse),
              onOpenFigureDetail = onOpenFigureDetail,
              highlight = true,
            )
            Text(
              text = "F = ${finalHouse.figure.westAfricanName} (${finalHouse.figure.transliteration}) — ${finalHouse.figure.generalMeaning}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        LiquidGlassCard(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
              text = "Interprétation rapide",
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.primary,
            )
            val judge = houses[14].figure
            val outcome = houses[15].figure
            Text(
              text = "Le Juge ${judge.westAfricanName} (M15) synthétise les Témoins M13 et M14. La figure finale F (M16, ${outcome.westAfricanName}) indique l'issue de l'affaire.",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "Relation Juge → Finale : ${if (judge.id == outcome.id) "conservation (même figure)" else "transformation (${judge.westAfricanName} devient ${outcome.westAfricanName})"}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
              text = stringResource(R.string.sakira_note_method),
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        Spacer(modifier = Modifier.height(12.dp))
      }
    }
  }
}

@Composable
private fun ShaklaSection(
  title: String,
  houses: List<ChartHouse>,
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
) {
  LiquidGlassCard(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    elevated = true,
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.primary,
        )
        Spacer(modifier = Modifier.weight(1f))
      }
      ShaklaFiguresRow(houses = houses, onOpenFigureDetail = onOpenFigureDetail)
    }
  }
}

@Composable
private fun ShaklaFiguresRow(
  houses: List<ChartHouse>,
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
  highlight: Boolean = false,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(6.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    houses.forEach { house ->
      Column(
        modifier = Modifier.weight(1f),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
      ) {
        GeomanticFigureGlyph(
          figure = house.figure,
          size = if (highlight) 36.dp else 30.dp,
          useElementColors = true,
          modifier = Modifier.clickable { onOpenFigureDetail(house.figure) },
        )
        Text(
          text = "M${house.info.number}",
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp, fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.primary,
        )
        Text(
          text = house.figure.westAfricanName,
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          textAlign = TextAlign.Center,
        )
      }
    }
  }
}

@Composable
private fun EmptyShaklasState(onGoToCast: () -> Unit) {
  Box(
    modifier = Modifier.fillMaxSize().padding(24.dp),
    contentAlignment = Alignment.Center,
  ) {
    LiquidGlassCard(
      modifier = Modifier.widthIn(max = 400.dp),
      shape = RoundedCornerShape(22.dp),
      elevated = true,
    ) {
      Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.AutoAwesome,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(42.dp),
        )
        Text(
          text = stringResource(R.string.shaklas_empty_title),
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.primary,
          textAlign = TextAlign.Center,
        )
        Text(
          text = stringResource(R.string.shaklas_empty_desc),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
      }
    }
  }
}