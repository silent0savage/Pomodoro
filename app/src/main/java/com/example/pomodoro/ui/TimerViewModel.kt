package com.example.pomodoro.ui

import android.os.CountDownTimer
import androidx.lifecycle.ViewModel
import com.example.pomodoro.TimerConstants
import com.example.pomodoro.data.TimerState
import com.example.pomodoro.data.TimerType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TimerViewModel(): ViewModel() {
    private val _timerState = MutableStateFlow(TimerState())
    val timerState = _timerState.asStateFlow()
    private var pomodoroTimer: CountDownTimer? = null

    init {
        _timerState.update {
            it.copy(
                remainingSeconds = TimerConstants.POMODORO_TIMER_SECONDS,
                lastTimer = TimerType.POMODORO
            )
        }
    }

    fun startTimer(seconds: Long) {
        _timerState.update {
            it.copy(isPaused = false)
        }

        pomodoroTimer?.cancel()
        pomodoroTimer = object : CountDownTimer(
            seconds * TimerConstants.MILLISECONDS_IN_A_SECOND,
            TimerConstants.MILLISECONDS_IN_A_SECOND
        ) {
            override fun onTick(millisUntilFinished: Long) {
                _timerState.update {
                    it.copy(
                        remainingSeconds = millisUntilFinished / TimerConstants.MILLISECONDS_IN_A_SECOND
                    )
                }
            }

            override fun onFinish() {
                pomodoroTimer?.cancel()

                if (_timerState.value.lastTimer == TimerType.POMODORO) {
                    // переключаемся на отдых и автоматически запускаем таймер
                    _timerState.update {
                        it.copy(
                            isPaused = false, // автоматически продолжаем без паузы
                            remainingSeconds = TimerConstants.REST_TIMER_SECONDS,
                            lastTimer = TimerType.REST,
                            showRestMessage = true // показываем сообщение "Отдыхай"
                        )
                    }
                    startTimer(TimerConstants.REST_TIMER_SECONDS)
                } else {
                    _timerState.update {
                        it.copy(
                            isPaused = true, // после отдыха ставим на паузу
                            remainingSeconds = TimerConstants.POMODORO_TIMER_SECONDS,
                            lastTimer = TimerType.POMODORO,
                            showRestMessage = false
                        )
                    }
                }
            }
        }
        pomodoroTimer?.start()
    }

    fun stopTimer() {
        _timerState.update {
            it.copy(isPaused = true)
        }
        pomodoroTimer?.cancel()
    }

    fun resetTimer(seconds: Long) {
        pomodoroTimer?.cancel()
        _timerState.update {
            it.copy(
                isPaused = true,
                remainingSeconds = seconds,
                lastTimer = TimerType.POMODORO,
                showRestMessage = false
            )
        }
    }

    fun hideRestMessage() {
        _timerState.update {
            it.copy(showRestMessage = false)
        }
    }

    override fun onCleared() {
        super.onCleared()
        pomodoroTimer?.cancel()
        pomodoroTimer = null
    }
}