package com.example.pomodoro

import android.media.MediaPlayer
import android.media.RingtoneManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.pomodoro.data.TimerType
import com.example.pomodoro.ui.PomodoroScreen
import com.example.pomodoro.ui.TimerViewModel
import com.example.pomodoro.ui.theme.PomodoroTheme

class MainActivity : ComponentActivity() {
    private val timerViewModel: TimerViewModel by viewModels()
    private var mediaPlayer: MediaPlayer? = null

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PomodoroTheme {
                Scaffold(
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {
                                Text(text = stringResource(id = R.string.app_name))
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                ) { paddingValues ->
                    Box(
                        modifier = Modifier
                            .padding(paddingValues)
                            .fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        val timerState by timerViewModel.timerState.collectAsStateWithLifecycle()

                        // Звук и сообщение при завершении Pomodoro и переходе к отдыху
                        LaunchedEffect(timerState.showRestMessage) {
                            if (timerState.showRestMessage) {
                                try {
                                    mediaPlayer?.start()
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }
                        }

                        PomodoroScreen(
                            remainingSeconds = timerState.remainingSeconds,
                            isPaused = timerState.isPaused,
                            lastTimer = timerState.lastTimer,
                            showRestMessage = timerState.showRestMessage,
                            onPauseResumeClick = {
                                if (timerState.isPaused) {
                                    timerViewModel.startTimer(timerState.remainingSeconds)
                                } else {
                                    timerViewModel.stopTimer()
                                }
                            },
                            onResetClick = {
                                timerViewModel.resetTimer(TimerConstants.POMODORO_TIMER_SECONDS)
                            },
                            onRestMessageDismissed = {
                                timerViewModel.hideRestMessage()
                            }
                        )
                    }
                }
            }
        }
    }
}