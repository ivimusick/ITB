package com.itb.itemsapi

import android.app.Application
import com.itb.itemsapi.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class ItemsApiApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin { androidContext(this@ItemsApiApplication)
        modules(appModule)
        }
        // Koin fue eliminado de este proyecto.
        // Un nuevo framework de inyección de dependencias debería ser inicializado aquí.
    }
}
