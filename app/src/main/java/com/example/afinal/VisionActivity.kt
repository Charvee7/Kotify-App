package com.example.afinal

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class VisionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vision)

        // Find the custom pixel-art back button and set it up
        findViewById<Button>(R.id.btnBack)?.setOnClickListener {
            finish()
        }
    }
}
