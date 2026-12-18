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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.geomancy.Element
import com.example.geomancy.GeomanticFigure
import com.example.geomancy.SakiraCalculator
import com.example.geomancy.TakhtReading
import com.example.geomancy.DoctrineId
import com.example.ui.components.ElementTag
import com.example.ui.components.GeomanticFigureGlyph
import com.example.ui.theme.AlRamlColors
import com.example.ui.theme.LiquidGlassCard

@Composable
fun SakiraCalculatorScreen(
  reading: TakhtReading?,
  elementDoctrine: DoctrineId,
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
  onGoToCast: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var selectedType by remember { mutableStateOf(SakiraCalculator.SakiraType.FOROBA) }

  Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.TopCenter,
  ) {
    if (reading == null) {
      EmptySakiraState(onGoToCast = onGoToCast)
    } else {
      val calc = SakiraCalculator.calculate(reading)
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
                text = stringResource(R.string.sakira_title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
              )
            }
            Text(
              text = stringResource(R.string.sakira_subtitle),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(4.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          SakiraCalculator.SakiraType.entries.forEach { type ->
            val isSelected = selectedType == type
            Surface(
              modifier = Modifier.clickable { selectedType = type },
              shape = RoundedCornerShape(10.dp),
              color = if (isSelected) extColors.forElement(calc.dominantElement ?: Element.FIRE).copy(alpha = 0.2f)
              else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
              border = BorderStroke(
                width = if (isSelected) 1.6.dp else 0.8.dp,
                color = if (isSelected) extColors.forElement(calc.dominantElement ?: Element.FIRE)
                else MaterialTheme.colorScheme.outlineVariant,
              ),
            ) {
              Text(
                text = type.label.takeWhile { it != '—' }.trim(),
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
              )
            }
          }
        }

        when (selectedType) {
          SakiraCalculator.SakiraType.FOROBA -> {
            calc.forobaResult?.let { result ->
              SakiraGroupCard(
                title = "Foroba sakira (sakira commune)",
                result = result,
                onOpenFigureDetail = onOpenFigureDetail,
              )
            }
          }
          SakiraCalculator.SakiraType.MAJEURE -> {
            calc.majorResult?.let { result ->
              SakiraGroupCard(
                title = "Sakira majeure (paires)",
                result = result,
                onOpenFigureDetail = onOpenFigureDetail,
              )
            }
          }
          SakiraCalculator.SakiraType.MOYENNE -> {
            calc.mediumResults.forEach { result ->
              SakiraGroupCard(
                title = "Sakira moyenne — groupe ${result.groupNumber}",
                result = result,
                onOpenFigureDetail = onOpenFigureDetail,
              )
            }
          }
          SakiraCalculator.SakiraType.SECRETE -> {
            calc.secretResults.forEach { result ->
              SakiraGroupCard(
                title = "Sakira secrète — groupe ${result.groupNumber}",
                result = result,
                onOpenFigureDetail = onOpenFigureDetail,
              )
            }
          }
        }

        val speakingSign = calc.speakingSign
        if (speakingSign != null) {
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
                  text = stringResource(R.string.sakira_speaking_sign),
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.weight(1f))
              }
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                GeomanticFigureGlyph(
                  figure = speakingSign,
                  size = 40.dp,
                  useElementColors = true,
                  modifier = Modifier.clickable { onOpenFigureDetail(speakingSign) },
                )
                Text(
                  text = "${speakingSign.westAfricanName} (${speakingSign.transliteration})",
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.weight(1f))
                ElementTag(
                  element = speakingSign.dominantElement,
                )
              }
              Text(
                text = speakingSign.generalMeaning,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        val dominantElement = calc.dominantElement
        if (dominantElement != null) {
          LiquidGlassCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
          ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Text(
                text = stringResource(R.string.sakira_dominant_element),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
              )
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                ElementTag(element = dominantElement)
                Text(
                  text = "${dominantElement.englishName} — ${dominantElement.quality} · ${dominantElement.direction}",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
              }
              val counts = houses.groupBy { it.figure.dominantElement }
              Element.entries.forEach { element ->
                val count = counts[element]?.size ?: 0
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Text(
                    text = element.englishName,
                    style = MaterialTheme.typography.labelSmall,
                    color = extColors.forElement(element),
                    modifier = Modifier.width(60.dp),
                  )
                  Text(
                    text = "$count / 16",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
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
          }
        }

        Spacer(modifier = Modifier.height(12.dp))
      }
    }
  }
}

@Composable
private fun SakiraGroupCard(
  title: String,
  result: com.example.geomancy.SakiraCalculator.SakiraGroupResult,
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
) {
  val extColors = AlRamlColors.extended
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
      Text(
        text = "Maisons : ${result.houses.joinToString { "M$it" }}",
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        result.figures.forEach { figure ->
          Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp),
          ) {
            GeomanticFigureGlyph(
              figure = figure,
              size = 28.dp,
              useElementColors = true,
              modifier = Modifier.clickable { onOpenFigureDetail(figure) },
            )
            Text(
              text = figure.westAfricanName,
              style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 1,
              overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
              textAlign = TextAlign.Center,
            )
          }
        }
      }
      result.speakingSign?.let { speaking ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "Signe qui parle : ",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Text(
            text = speaking.westAfricanName,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = extColors.forElement(speaking.dominantElement),
          )
        }
      }
    }
  }
}

@Composable
private fun EmptySakiraState(onGoToCast: () -> Unit) {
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
          text = stringResource(R.string.sakira_empty_title),
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.primary,
          textAlign = TextAlign.Center,
        )
        Text(
          text = stringResource(R.string.sakira_empty_desc),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
      }
    }
  }
}