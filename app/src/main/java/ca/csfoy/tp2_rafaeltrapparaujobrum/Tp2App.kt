package ca.csfoy.tp2_rafaeltrapparaujobrum

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class Tp2App : Application() {
    companion object{
        val DATABASE_NAME:String = "Tp2DB"
    }
}