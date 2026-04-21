package com.example.afinal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        findViewById<Button>(R.id.btnQuiz).setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
        }

        findViewById<Button>(R.id.btnLevels).setOnClickListener {
            startActivity(Intent(this, LevelsActivity::class.java))
        }

        findViewById<Button>(R.id.btnCreators).setOnClickListener {
            startActivity(Intent(this, CreatorsActivity::class.java))
        }
    }
}