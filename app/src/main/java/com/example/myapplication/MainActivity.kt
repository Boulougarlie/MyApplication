package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import android.view.View
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



class MainActivity : ComponentActivity() {
    val resultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val data: Intent? = result.data
            if (data != null) { // Check that we have data returned
                val question = data.getStringExtra("question") // 'string1' needs to match the key we used when we put the string in the Intent
                val réponse = data.getStringExtra("answer")

                // Log the value of the strings for easier debugging
                Log.i("MainActivity", "question: $question")
                Log.i("MainActivity", "réponse: $réponse")

                findViewById<TextView>(R.id.question).text = question
                findViewById<TextView>(R.id.réponse).text = réponse
            } else {
                Log.i("MainActivity", "Returned null data from AddCardActivity")
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val Questiontext = findViewById<TextView>(R.id.question)
        val AnswerText = findViewById<TextView>(R.id.réponse)


        Questiontext.setOnClickListener { Questiontext.visibility = View.INVISIBLE
            Questiontext.visibility = View.INVISIBLE
            AnswerText.visibility = View.VISIBLE
        }

        findViewById<View>(R.id.imageView2).setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            resultLauncher.launch(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}






