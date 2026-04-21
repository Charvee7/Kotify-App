package com.example.afinal

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class CreatorsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_creators)

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}