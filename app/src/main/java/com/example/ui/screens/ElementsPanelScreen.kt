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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.LinearProgressIndicator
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
import com.example.geomancy.Element
import com.example.geomancy.GeomancyDoctrines
import com.example.geomancy.TakhtReading
import com.example.geomancy.DoctrineId
import com.example.ui.components.ElementTag
import com.example.ui.components.GeomanticFigureGlyph
import com.example.ui.theme.AlRamlColors
import com.example.ui.theme.LiquidGlassCard

@Composable
fun ElementsPanelScreen(
  reading: TakhtReading?,
  elementDoctrine: DoctrineId,
  onOpenFigureDetail: (com.example.geomancy.GeomanticFigure) -> Unit,
  onGoToCast: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.TopCenter,
  ) {
    if (reading == null) {
      EmptyElementsState(onGoToCast = onGoToCast)
    } else {
      val houses = reading.houses
      val extColors = AlRamlColors.extended

      Column(
        modifier = Modifier.fillMaxSize().widthIn(max = 740.dp).padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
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
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
              )
              Text(
                text = stringResource(R.string.elements_title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
              )
            }
            Text(
              text = stringResource(R.string.elements_subtitle),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Element.entries.forEach { element ->
            Surface(
              modifier = Modifier.weight(1f),
              shape = RoundedCornerShape(8.dp),
              color = extColors.forElement(element).copy(alpha = 0.14f),
              border = BorderStroke(1.dp, extColors.forElement(element).copy(alpha = 0.4f)),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = element.englishName,
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                  color = extColors.forElement(element),
                  maxLines = 1,
                )
              }
            }
          }
        }

        Column(
          modifier = Modifier.fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          (1..16).chunked(4).forEach { chunk ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(6.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              chunk.forEach { houseNum ->
                val house = houses[houseNum - 1]
                val houseElement = house.info.element
                val figureElement = GeomancyDoctrines.elementFor(house.figure, elementDoctrine)
                val match = houseElement == figureElement
                val houseColor = extColors.forElement(houseElement)
                val figureColor = extColors.forElement(figureElement)

                Surface(
                  modifier = Modifier.weight(1f).clickable { onOpenFigureDetail(house.figure) },
                  shape = RoundedCornerShape(14.dp),
                  color = houseColor.copy(alpha = 0.18f),
                  border = BorderStroke(
                    width = if (match) 1.6.dp else 0.8.dp,
                    color = if (match) extColors.fortunate else houseColor.copy(alpha = 0.5f),
                  ),
                ) {
                  Column(
                    modifier = Modifier.padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                  ) {
                    Text(
                      text = "M$houseNum",
                      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                      color = houseColor,
                    )
                    GeomanticFigureGlyph(
                      figure = house.figure,
                      size = 24.dp,
                      useElementColors = true,
                      modifier = Modifier.clickable { onOpenFigureDetail(house.figure) },
                    )
                    Text(
                      text = house.figure.westAfricanName,
                      style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
                      color = MaterialTheme.colorScheme.onSurface,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                      textAlign = TextAlign.Center,
                    )
                    Row(
                      modifier = Modifier.fillMaxWidth(),
                      horizontalArrangement = Arrangement.spacedBy(2.dp),
                      verticalAlignment = Alignment.CenterVertically,
                    ) {
                      Text(
                        text = "M:${houseElement.englishName.take(1)}",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp),
                        color = houseColor,
                      )
                      Text(
                        text = "F:${figureElement.englishName.take(1)}",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp),
                        color = figureColor,
                      )
                      if (match) {
                        Text(
                          text = "✓",
                          style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp, fontWeight = FontWeight.Bold),
                          color = extColors.fortunate,
                        )
                      }
                    }
                  }
                }
              }
            }
          }
        }

        val fireCount = houses.count { it.figure.dominantElement == Element.FIRE }
        val airCount = houses.count { it.figure.dominantElement == Element.AIR }
        val waterCount = houses.count { it.figure.dominantElement == Element.WATER }
        val earthCount = houses.count { it.figure.dominantElement == Element.EARTH }

        LiquidGlassCard(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = stringResource(R.string.elements_summary_title),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.primary,
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Element.entries.forEach { element ->
                val count = when (element) {
                  Element.FIRE -> fireCount
                  Element.AIR -> airCount
                  Element.WATER -> waterCount
                  Element.EARTH -> earthCount
                }
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  ElementTag(element = element)
                  Text(
                    text = "$count / 16 maisons",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Spacer(modifier = Modifier.weight(1f))
                  LinearProgressIndicator(
                    progress = { (count / 16f).coerceIn(0f, 1f) },
                    color = extColors.forElement(element),
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.weight(1f).height(6.dp),
                  )
                }
              }
            }
            Text(
              text = stringResource(R.string.elements_note_source),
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
private fun EmptyElementsState(onGoToCast: () -> Unit) {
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
          imageVector = Icons.Rounded.Info,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(42.dp),
        )
        Text(
          text = stringResource(R.string.elements_empty_title),
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.primary,
          textAlign = TextAlign.Center,
        )
        Text(
          text = stringResource(R.string.elements_empty_desc),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
      }
    }
  }
}