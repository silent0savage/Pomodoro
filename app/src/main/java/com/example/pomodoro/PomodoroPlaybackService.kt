package com.example.pomodoro

import android.app.Service
import android.content.Intent
import android.os.IBinder

class PomodoroPlaybackService: Service() {
    private fun startForeground(): Service {
        return TODO()
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return super.onStartCommand(intent, flags, startId)
    }

    override fun onCreate() {
        super.onCreate()
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}