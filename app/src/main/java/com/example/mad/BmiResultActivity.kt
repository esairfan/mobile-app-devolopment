package com.example.mad

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.util.Locale

class BmiResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bmi_result)

        val name = intent.getStringExtra("NAME")
        val age = intent.getStringExtra("AGE")
        val heightCm = intent.getFloatExtra("HEIGHT", 0f)
        val weightKg = intent.getFloatExtra("WEIGHT", 0f)

        val tvResName = findViewById<TextView>(R.id.tvResName)
        val tvResAge = findViewById<TextView>(R.id.tvResAge)
        val tvBmiValue = findViewById<TextView>(R.id.tvBmiValue)
        val tvBmiCategory = findViewById<TextView>(R.id.tvBmiCategory)
        val btnRecalculate = findViewById<Button>(R.id.btnRecalculate)

        // Calculate BMI
        val heightM = heightCm / 100
        
        if (heightM > 0) {
            val bmi = weightKg / (heightM * heightM)
            
            tvResName.text = name
            tvResAge.text = "Age: $age"
            tvBmiValue.text = String.format(Locale.US, "%.1f", bmi)

            // Determine Category and Color
            when {
                bmi < 18.5 -> {
                    tvBmiCategory.text = "Underweight"
                    tvBmiCategory.setTextColor(ContextCompat.getColor(this, android.R.color.holo_blue_light))
                }
                bmi in 18.5..24.9 -> {
                    tvBmiCategory.text = "Normal"
                    tvBmiCategory.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_light))
                }
                else -> {
                    tvBmiCategory.text = "Overweight"
                    tvBmiCategory.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
                }
            }
        } else {
            tvBmiValue.text = "N/A"
            tvBmiCategory.text = "Invalid Height"
        }

        btnRecalculate.setOnClickListener {
            finish()
        }
    }
}