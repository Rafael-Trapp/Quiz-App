package ca.csfoy.tp2_rafaeltrapparaujobrum.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface QuizDao {
    @Insert
    suspend fun insert(quiz: Quiz) : Unit

    @Query ("SELECT * FROM Quiz WHERE category = :category " +
            "ORDER BY goodAnswers DESC, numberOfQuestions DESC LIMIT 10")
    suspend fun getBetterResultQuizzes (category: String) : List<Quiz>
}