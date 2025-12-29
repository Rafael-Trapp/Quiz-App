package ca.csfoy.tp2_rafaeltrapparaujobrum.database

import android.util.Log
import org.json.JSONObject


data class Question(
    val question: String,
    val answer: String,
    val options: List<String>,

) {
    companion object {
        fun fromJson(json: String) : List<Question> {
            val questionList = mutableListOf<Question>()
            val jsonObject = JSONObject(json)

            val questions = jsonObject.getJSONArray("quizzes")


            for (i in 0 until questions.length()) { //chatGPT: how to loop through a JSON array?
                val options = mutableListOf<String>()
                val question = questions.getJSONObject(i).getString("question")

                val answer = questions.getJSONObject(i).getString("answer")

                options.add(answer)
                for (j in 0 until questions.getJSONObject(i).getJSONArray("badAnswers").length()) {
                    options.add(questions.getJSONObject(i).getJSONArray("badAnswers").getString(j))
                }
                options.shuffle() //afin d'avoir les options en ordre différente
                questionList.add(Question(question, answer, options))
            }
            return questionList
        }
    }
}
