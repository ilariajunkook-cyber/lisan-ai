package com.lisan.ai

import android.app.Application
import com.lisan.ai.reminder.NotificationHelper

class LisanApp : Application() {
    override fun onCreate() {
        super.onCreate()
        NotificationHelper.ensureChannel(this)
    }
}
