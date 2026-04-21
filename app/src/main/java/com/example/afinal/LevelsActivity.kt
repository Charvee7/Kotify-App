package com.example.afinal

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class LevelsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_levels)

        // Find the back button and set it up
        findViewById<Button>(R.id.btnBack)?.setOnClickListener {
            finish()
        }
    }
}
