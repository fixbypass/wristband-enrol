package com.example.festival.enrol

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("wristband-enrol", "engine ready=$ok ($message)") }
    }
}
