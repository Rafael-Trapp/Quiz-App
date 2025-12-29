package ca.csfoy.tp2_rafaeltrapparaujobrum.database

import android.content.Context
import androidx.room.Room
import ca.csfoy.tp2_rafaeltrapparaujobrum.Tp2App
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun getDatabase(@ApplicationContext appContext: Context): Tp2Database {
        return Room.databaseBuilder(
            appContext,
            Tp2Database::class.java,
            Tp2App.DATABASE_NAME
        )
            .fallbackToDestructiveMigration(true)
            .build()
    }

    @Provides
    fun getGameDao(db: Tp2Database): QuizDao {
        return db.quizDao()
    }
}