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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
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
fun QuizScreen(
  onOpenFigureDetail: (GeomanticFigure) -> Unit,
  onGoToCast: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val figures = AlTourabFigures.all
  var currentIndex by remember { mutableStateOf(0) }
  var score by remember { mutableStateOf(0) }
  var answered by remember { mutableStateOf(false) }
  var selectedFigureId by remember { mutableStateOf<Int?>(null) }
  var quizComplete by remember { mutableStateOf(false) }

  val currentFigure = figures[currentIndex]
  val options = remember(figures, currentIndex) {
    (figures - currentFigure).shuffled().take(3) + currentFigure
  }.shuffled()

  val isCorrect = selectedFigureId == currentFigure.id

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
            text = stringResource(R.string.quiz_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Text(
            text = stringResource(R.string.quiz_score, currentIndex + 1, figures.size),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      if (quizComplete) {
        LiquidGlassCard(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(22.dp),
          elevated = true,
        ) {
          Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = "Quiz terminé !",
              style = MaterialTheme.typography.headlineSmall,
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = "Votre score : $score / ${figures.size}",
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = when {
                score == figures.size -> "Excellent ! Vous maîtrisez les 16 figures."
                score >= figures.size * 0.75 -> "Très bien, continuez ainsi !"
                score >= figures.size * 0.5 -> "Pas mal, révisez les figures qui vous posent difficulté."
                else -> "Continuez l’apprentissage pour mieux reconnaître les figures."
              },
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              textAlign = TextAlign.Center,
            )
            Surface(
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(12.dp),
              color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
            ) {
              Text(
                text = "Conseil : revenez régulièrement sur ce quiz pour ancrer la reconnaissance visuelle des tracés.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.padding(12.dp),
              )
            }
            TextButton(
              onClick = {
                currentIndex = 0
                score = 0
                answered = false
                selectedFigureId = null
                quizComplete = false
              },
            ) {
              Text(text = "Recommencer le quiz")
            }
          }
        }
      } else {
        Column(
          modifier = Modifier.fillMaxSize(),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Text(
            text = stringResource(R.string.quiz_question),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          GeomanticFigureGlyph(
            figure = currentFigure,
            size = 56.dp,
            useElementColors = true,
            modifier = Modifier.clickable { onOpenFigureDetail(currentFigure) },
          )
          Text(
            text = "(Touchez la figure pour ouvrir son détail)",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
          )
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = "Élément : ${currentFigure.dominantElement.englishName}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
          )

          Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            options.forEach { option ->
              val isSelected = selectedFigureId == option.id
              val correct = option.id == currentFigure.id
              val showResult = answered && (isSelected || correct)
              val bgColor = when {
                showResult && correct -> MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                showResult && isSelected && !correct -> MaterialTheme.colorScheme.error.copy(alpha = 0.2f)
                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
              }
              val borderColor = when {
                showResult && correct -> MaterialTheme.colorScheme.primary
                showResult && isSelected && !correct -> MaterialTheme.colorScheme.error
                else -> MaterialTheme.colorScheme.outlineVariant
              }
              Surface(
                modifier = Modifier
                  .fillMaxWidth()
                  .clickable { if (!answered) selectedFigureId = option.id }
                  .testTag("quiz_option_${option.id}"),
                shape = RoundedCornerShape(12.dp),
                color = bgColor,
                border = BorderStroke(1.dp, borderColor),
              ) {
                Row(
                  modifier = Modifier.padding(12.dp).fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  GeomanticFigureGlyph(
                    figure = option,
                    size = 28.dp,
                    useElementColors = true,
                  )
                  Text(
                    text = option.westAfricanName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Spacer(modifier = Modifier.weight(1f))
                  if (showResult) {
                    Icon(
                      imageVector = if (correct) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                      contentDescription = null,
                      tint = if (correct) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                }
              }
            }
          }

          if (answered && !quizComplete) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.End,
            ) {
              TextButton(
                onClick = {
                  if (isCorrect) score += 1
                  currentIndex += 1
                  answered = false
                  selectedFigureId = null
                  if (currentIndex >= figures.size) {
                    quizComplete = true
                  }
                },
              ) {
                Text(
                  text = if (currentIndex + 1 >= figures.size) "Terminer le quiz" else stringResource(R.string.quiz_next)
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