package com.example.myapplication

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : AppCompatActivity() {

    private lateinit var tvMessage: TextView
    private lateinit var btnChangeText: Button
    private lateinit var btnChangeTextColor: Button
    private lateinit var btnChangeBackground: Button
    private lateinit var rootLayout: ConstraintLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rootLayout = findViewById(R.id.rootLayout)
        tvMessage = findViewById(R.id.tvMessage)
        btnChangeText = findViewById(R.id.btnChangeText)
        btnChangeTextColor = findViewById(R.id.btnChangeTextColor)
        btnChangeBackground = findViewById(R.id.btnChangeBackground)

        // Button 1: Change Text
        btnChangeText.setOnClickListener {
            tvMessage.text = "Button Clicked!"
        }

        // Button 2: Change Text Color
        btnChangeTextColor.setOnClickListener {
            tvMessage.setTextColor(Color.RED)
        }

        // Button 3: Change Background
        btnChangeBackground.setOnClickListener {
            rootLayout.setBackgroundColor(Color.YELLOW)
        }
    }
}
