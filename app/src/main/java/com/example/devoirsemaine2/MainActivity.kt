package com.example.devoirsemaine2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import android.widget.ImageButton
import android.widget.RelativeLayout
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

            val question = findViewById<TextView>(R.id.Question_card)
            val reponse= findViewById<TextView>(R.id.Answer_Card)
            val visibleimg= findViewById<ImageView>(R.id.voir)
            val invisibleimg= findViewById<ImageView>(R.id.ne_pas_voir)
            val box1 =findViewById<TextView>(R.id.Exemple1)
            val box2 =findViewById<TextView>(R.id.Exemple2)
            val box3 =findViewById<TextView>(R.id.Exemple3)
            val addButton = findViewById<ImageButton>(R.id.addbutton)
            val editButton = findViewById<ImageView>(R.id.editbutton)
            val fond =findViewById<RelativeLayout>(R.id.main)
            var editActivityResultLauncher: ActivityResultLauncher<Intent> = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
            ) { result ->

                if (result.resultCode == Activity.RESULT_OK) {
                    val data = result.data
                    if (data != null) {
                        val newQuestion = data.extras!!.getString("nouvelleQuestion")
                        val newAnswer = data.extras!!.getString("nouvelleReponse")
                        question.text = newQuestion
                        reponse.text = newAnswer
                }
            }
        }

            fun startEditActivity() {
                val intent = Intent(this, MainActivity2::class.java)
                intent.putExtra("stringToEdit", "CodePath")
                editActivityResultLauncher.launch(intent)
            }


        question.setOnClickListener { question.visibility = View.GONE
            reponse.visibility= View.VISIBLE}
            reponse.setOnClickListener { question.visibility = View.VISIBLE
                reponse.visibility= View.INVISIBLE}

            visibleimg.setOnClickListener { invisibleimg.visibility = View.VISIBLE
                visibleimg.visibility= View.INVISIBLE
                box1.visibility=View.VISIBLE
                box2.visibility=View.VISIBLE
                box3.visibility=View.VISIBLE }


            invisibleimg.setOnClickListener { visibleimg.visibility = View.VISIBLE
                invisibleimg.visibility= View.INVISIBLE
                box1.visibility=View.INVISIBLE
                box2.visibility=View.INVISIBLE
                box3.visibility=View.INVISIBLE
                box1.setBackgroundDrawable(getResources().getDrawable(R.drawable.answer_background))
                box2.setBackgroundDrawable(getResources().getDrawable(R.drawable.answer_background))
                box3.setBackgroundDrawable(getResources().getDrawable(R.drawable.answer_background))
            }
            box1.setOnClickListener {
                box1.setBackgroundDrawable(getResources().getDrawable(R.drawable.bonne_reponse))
                box2.setBackgroundDrawable(getResources().getDrawable(R.drawable.answer_background))
                box3.setBackgroundDrawable(getResources().getDrawable(R.drawable.answer_background))
            }
        box2.setOnClickListener {
            box1.setBackgroundDrawable(getResources().getDrawable(R.drawable.bonne_reponse))
            box2.setBackgroundDrawable(getResources().getDrawable(R.drawable.mauvaise_reponse))
            box3.setBackgroundDrawable(getResources().getDrawable(R.drawable.answer_background))
        }
        box3.setOnClickListener {
            box1.setBackgroundDrawable(getResources().getDrawable(R.drawable.bonne_reponse))
            box3.setBackgroundDrawable(getResources().getDrawable(R.drawable.mauvaise_reponse))
            box2.setBackgroundDrawable(getResources().getDrawable(R.drawable.answer_background))
        }
        fond.setOnClickListener {
            box1.setBackgroundDrawable(getResources().getDrawable(R.drawable.answer_background))
            box2.setBackgroundDrawable(getResources().getDrawable(R.drawable.answer_background))
            box3.setBackgroundDrawable(getResources().getDrawable(R.drawable.answer_background))
        }

        addButton.setOnClickListener {
            startEditActivity()
        }

        }
    }
