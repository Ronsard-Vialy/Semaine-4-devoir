package com.example.devoirsemaine2

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)


        val changeQuestion =findViewById<EditText>(R.id.ChangeQuestion)
        val changeAnswer =findViewById<EditText>(R.id.ChangeAnswer)
        val closeButton = findViewById<ImageButton>(R.id.closebutton)
        val saveButton = findViewById<ImageButton>(R.id.savebutton)
        fun closeBotton(v: View) {
            val data = Intent()
            val nouvelleQuestion = changeQuestion.text.toString()
            val newAnswer = changeAnswer.text.toString()
            data.putExtra("nouvelleQuestion",nouvelleQuestion)
            data.putExtra("nouvelleReponse",newAnswer)
            setResult(RESULT_OK, data) // set result code and bundle data for response
            finish()
        }


        saveButton.setOnClickListener {
            closeBotton(it)


        }

    }
}