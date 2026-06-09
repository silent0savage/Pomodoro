package com.example.pomodoro.data

data class TimerState(
    val remainingSeconds: Long = 0,
    val isPaused: Boolean = true,
    val lastTimer: TimerType = TimerType.POMODORO,
    val showRestMessage: Boolean = false,
)

enum class TimerType {
    POMODORO, REST
}
