package com.example.myapplication

import android.app.Application
import com.example.myapplication.core.di.AppContainer

class MusicApplication : Application() {
    val appContainer by lazy { AppContainer(this) }
}
