package ca.csfoy.tp2_rafaeltrapparaujobrum.services

import android.util.Log
import ca.csfoy.tp2_rafaeltrapparaujobrum.database.Question
import java.net.HttpURLConnection
import java.net.URL

object QuizService {
    private const val API_URL =
        "https://quizzapi.jomoreschi.fr/api/v2/quiz?limit=%s&category=%s&difficulty=%s"

    suspend fun fetchQuestions(numberOfQuestions: String, category: String, difficulty: String) : List<Question>{

        val url = URL(API_URL.format(numberOfQuestions, category, difficulty))

        val connection = url.openConnection() as HttpURLConnection

        val data = connection.run {
            requestMethod = "GET"
            inputStream.bufferedReader().readText()
        }
        return Question.fromJson(data)
    }
}