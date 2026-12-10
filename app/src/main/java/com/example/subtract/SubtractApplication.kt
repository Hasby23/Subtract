package com.example.subtract

import android.app.Application
import com.example.subtract.data.SubscriptionRepository

class SubtractApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        SubscriptionRepository.initialize(this)
    }
}
