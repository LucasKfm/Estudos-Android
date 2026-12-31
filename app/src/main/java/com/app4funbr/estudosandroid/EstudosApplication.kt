package com.app4funbr.estudosandroid

import android.app.Application
import com.app4funbr.estudosandroid.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

/** Inicializa o Koin, container de injeção de dependência usado em todo o app. */
class EstudosApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@EstudosApplication)
            modules(appModule)
        }
    }
}
