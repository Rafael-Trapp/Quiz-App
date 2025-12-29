package ca.csfoy.tp2_rafaeltrapparaujobrum.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import ca.csfoy.tp2_rafaeltrapparaujobrum.enums.QuizCategories
import org.json.JSONObject

@Entity
data class Quiz(
    val category: String,
    val numberOfQuestions: Int,
    val goodAnswers: Int,
    val pseudo: String,
    @PrimaryKey(autoGenerate = true)
    val id: Int=0) {
}

