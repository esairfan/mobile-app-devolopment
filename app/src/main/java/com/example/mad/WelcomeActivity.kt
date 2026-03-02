package com.example.mad

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val name = intent.getStringExtra("USER_NAME")
        val phone = intent.getStringExtra("USER_PHONE")

        val tvWelcomeMessage = findViewById<TextView>(R.id.tvWelcomeMessage)
        val tvPhoneMessage = findViewById<TextView>(R.id.tvPhoneMessage)
        val btnBack = findViewById<Button>(R.id.btnBack)

        tvWelcomeMessage.text = "Welcome, $name!"
        tvPhoneMessage.text = "Phone: $phone"

        btnBack.setOnClickListener {
            finish()
        }
    }
}