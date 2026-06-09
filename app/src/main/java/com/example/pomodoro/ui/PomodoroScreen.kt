package com.example.pomodoro.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pomodoro.R
import com.example.pomodoro.TimerConstants
import com.example.pomodoro.data.TimerType

@Composable
fun PomodoroScreen(
    remainingSeconds: Long,
    isPaused: Boolean,
    lastTimer: TimerType,
    showRestMessage: Boolean,
    onPauseResumeClick: () -> Unit,
    onResetClick: () -> Unit,
    onRestMessageDismissed: () -> Unit
) {
    val progress = if (lastTimer == TimerType.POMODORO) {
        remainingSeconds.toFloat() / TimerConstants.POMODORO_TIMER_SECONDS
    } else {
        remainingSeconds.toFloat() / TimerConstants.REST_TIMER_SECONDS
    }

    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    val timerText = "%02d:%02d".format(minutes, seconds)

    val timerColor = if (lastTimer == TimerType.POMODORO) {
        MaterialTheme.colorScheme.primary
    } else {
        Color(0xFF4CAF50) // Зеленый для отдыха
    }

    // Автоматически скрываем сообщение через 3 секунды
    LaunchedEffect(showRestMessage) {
        if (showRestMessage) {
            kotlinx.coroutines.delay(3000)
            onRestMessageDismissed()
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Заглушка
        if (showRestMessage) {
            Text(
                text = "Отдыхай!",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4CAF50),
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        // текущий статус работа или отдых
        Text(
            text = if (lastTimer == TimerType.POMODORO) "Работа" else "Отдых",
            style = MaterialTheme.typography.titleMedium,
            color = timerColor,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Box(
            modifier = Modifier.padding(bottom = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(256.dp),
                progress = { progress },
                color = timerColor,
                strokeWidth = 8.dp
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = timerText,
                    style = MaterialTheme.typography.headlineLarge,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = if (isPaused) "Пауза" else if (lastTimer == TimerType.POMODORO) "Работаю" else "Отдыхаю",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                modifier = Modifier.padding(8.dp),
                onClick = onPauseResumeClick
            ) {
                Icon(
                    imageVector = if (isPaused)
                        ImageVector.vectorResource(R.drawable.ic_baseline_play)
                    else
                        ImageVector.vectorResource(R.drawable.ic_baseline_pause),
                    contentDescription = if (isPaused) "Продолжить" else "Пауза",
                    tint = timerColor
                )
            }
            IconButton(
                modifier = Modifier.padding(8.dp),
                onClick = onResetClick
            ) {
                Icon(
                    imageVector = Icons.Filled.Refresh,
                    contentDescription = "Сбросить",
                    tint = timerColor
                )
            }
        }
    }
}