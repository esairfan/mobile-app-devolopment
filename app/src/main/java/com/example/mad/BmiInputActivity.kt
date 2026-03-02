package com.example.mad

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BmiInputActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bmi_input)

        val etName = findViewById<EditText>(R.id.etBmiName)
        val etAge = findViewById<EditText>(R.id.etBmiAge)
        val etHeight = findViewById<EditText>(R.id.etBmiHeight)
        val etWeight = findViewById<EditText>(R.id.etBmiWeight)
        val btnShow = findViewById<Button>(R.id.btnShowBmi)

        btnShow.setOnClickListener {
            val name = etName.text.toString()
            val age = etAge.text.toString()
            val heightStr = etHeight.text.toString()
            val weightStr = etWeight.text.toString()

            if (name.isEmpty() || age.isEmpty() || heightStr.isEmpty() || weightStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, BmiResultActivity::class.java)
                intent.putExtra("NAME", name)
                intent.putExtra("AGE", age)
                intent.putExtra("HEIGHT", heightStr.toFloat())
                intent.putExtra("WEIGHT", weightStr.toFloat())
                startActivity(intent)
            }
        }
    }
}