package ca.csfoy.tp2_rafaeltrapparaujobrum.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Quiz::class], version = 2)
abstract class Tp2Database : RoomDatabase() {
    abstract fun quizDao(): QuizDao
}