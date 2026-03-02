package com.example.mad

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputLayout
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etFullName: EditText
    private lateinit var etCountry: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etPassword: EditText
    
    private lateinit var tilUsername: TextInputLayout
    private lateinit var tilFullName: TextInputLayout
    private lateinit var tilEmail: TextInputLayout
    private lateinit var tilPhone: TextInputLayout
    private lateinit var tilPassword: TextInputLayout

    private lateinit var rgGender: RadioGroup
    private lateinit var spDay: Spinner
    private lateinit var spMonth: Spinner
    private lateinit var spYear: Spinner
    private lateinit var cbTerms: CheckBox
    private lateinit var btnCreateAccount: Button
    private lateinit var btnOpenBmi: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()
        setupSpinners()
        setupListeners()
    }

    private fun initViews() {
        etUsername = findViewById(R.id.etUsername)
        etFullName = findViewById(R.id.etFullName)
        etCountry = findViewById(R.id.etCountry)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etPassword = findViewById(R.id.etPassword)
        
        tilUsername = findViewById(R.id.tilUsername)
        tilFullName = findViewById(R.id.tilFullName)
        tilEmail = findViewById(R.id.tilEmail)
        tilPhone = findViewById(R.id.tilPhone)
        tilPassword = findViewById(R.id.tilPassword)

        rgGender = findViewById(R.id.rgGender)
        spDay = findViewById(R.id.spDay)
        spMonth = findViewById(R.id.spMonth)
        spYear = findViewById(R.id.spYear)
        cbTerms = findViewById(R.id.cbTerms)
        btnCreateAccount = findViewById(R.id.btnCreateAccount)
        btnOpenBmi = findViewById(R.id.btnOpenBmi)
        
        cbTerms.isEnabled = false // Initially disabled
    }

    private fun setupSpinners() {
        val months = (1..12).map { it.toString() }
        val monthAdapter = ArrayAdapter(this, R.layout.spinner_item, months)
        spMonth.adapter = monthAdapter

        val years = (1950..Calendar.getInstance().get(Calendar.YEAR)).map { it.toString() }.reversed()
        val yearAdapter = ArrayAdapter(this, R.layout.spinner_item, years)
        spYear.adapter = yearAdapter

        updateDays(31)

        val spinnerListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                val month = spMonth.selectedItem.toString().toInt()
                val year = spYear.selectedItem.toString().toInt()
                val daysInMonth = when (month) {
                    2 -> if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) 29 else 28
                    4, 6, 9, 11 -> 30
                    else -> 31
                }
                updateDays(daysInMonth)
                validateForm()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        
        spMonth.onItemSelectedListener = spinnerListener
        spYear.onItemSelectedListener = spinnerListener
    }

    private fun updateDays(days: Int) {
        val currentSelected = if (spDay.adapter != null) spDay.selectedItemPosition else 0
        val daysList = (1..days).map { it.toString() }
        val dayAdapter = ArrayAdapter(this, R.layout.spinner_item, daysList)
        spDay.adapter = dayAdapter
        if (currentSelected < days) spDay.setSelection(currentSelected)
    }

    private fun setupListeners() {
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                validateForm()
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        etUsername.addTextChangedListener(watcher)
        etFullName.addTextChangedListener(watcher)
        etCountry.addTextChangedListener(watcher)
        etEmail.addTextChangedListener(watcher)
        etPhone.addTextChangedListener(watcher)
        etPassword.addTextChangedListener(watcher)

        // Focus change validation: show error when focus is lost
        etUsername.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) validateUsernameField()
            else tilUsername.error = null // Clear error when user enters field
        }
        etFullName.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) validateFullNameField()
            else tilFullName.error = null
        }
        etEmail.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) validateEmailField()
            else tilEmail.error = null
        }
        etPhone.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) validatePhoneField()
            else tilPhone.error = null
        }
        etPassword.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) validatePasswordField()
            else tilPassword.error = null
        }

        rgGender.setOnCheckedChangeListener { _, _ -> validateForm() }
        cbTerms.setOnCheckedChangeListener { _, _ -> validateForm() }

        btnCreateAccount.setOnClickListener {
            val intent = Intent(this, WelcomeActivity::class.java).apply {
                putExtra("USER_NAME", etFullName.text.toString())
                putExtra("USER_PHONE", etPhone.text.toString())
            }
            startActivity(intent)
        }

        btnOpenBmi.setOnClickListener {
            val intent = Intent(this, BmiInputActivity::class.java)
            startActivity(intent)
        }
    }

    private fun validateUsernameField(): Boolean {
        val username = etUsername.text.toString()
        val isValid = username.isNotEmpty() && !username.contains(" ")
        tilUsername.error = if (username.contains(" ")) "No spaces allowed" 
                           else if (username.isEmpty()) "Username is required" 
                           else null
        return isValid
    }

    private fun validateFullNameField(): Boolean {
        val fullName = etFullName.text.toString()
        val isValid = fullName.isNotEmpty() && fullName.all { it.isLetter() || it.isWhitespace() }
        tilFullName.error = if (fullName.isNotEmpty() && !fullName.all { it.isLetter() || it.isWhitespace() }) 
                               "Only letters and spaces allowed"
                           else if (fullName.isEmpty()) "Full name is required"
                           else null
        return isValid
    }

    private fun validateEmailField(): Boolean {
        val email = etEmail.text.toString().trim()
        val isValid = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
        tilEmail.error = if (email.isNotEmpty() && !isValid) "Invalid format (e.g. xyz@gmail.com)"
                        else if (email.isEmpty()) "Email is required"
                        else null
        return isValid
    }

    private fun validatePhoneField(): Boolean {
        val phone = etPhone.text.toString().trim()
        val isValid = phone.length == 11 && phone.startsWith("03")
        tilPhone.error = if (phone.isNotEmpty() && !isValid) "Must be 11 digits starting with 03"
                        else if (phone.isEmpty()) "Phone number is required"
                        else null
        return isValid
    }

    private fun validatePasswordField(): Boolean {
        val password = etPassword.text.toString()
        val isValid = password.length >= 8 && password.any { it.isDigit() }
        tilPassword.error = if (password.isNotEmpty() && !isValid) "Min 8 chars with at least one number"
                           else if (password.isEmpty()) "Password is required"
                           else null
        return isValid
    }

    private fun validateForm() {
        val username = etUsername.text.toString()
        val fullName = etFullName.text.toString()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val password = etPassword.text.toString()
        val country = etCountry.text.toString()

        val isUsernameValid = username.isNotEmpty() && !username.contains(" ")
        val isFullNameValid = fullName.isNotEmpty() && fullName.all { it.isLetter() || it.isWhitespace() }
        val isEmailValid = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
        val isPhoneValid = phone.length == 11 && phone.startsWith("03")
        val isPasswordValid = password.length >= 8 && password.any { it.isDigit() }
        val isGenderSelected = rgGender.checkedRadioButtonId != -1
        val isCountryValid = country.isNotEmpty()

        val areFieldsValid = isUsernameValid && isFullNameValid && isEmailValid && 
                isPhoneValid && isPasswordValid && isGenderSelected && isCountryValid

        cbTerms.isEnabled = areFieldsValid
        if (!areFieldsValid) cbTerms.isChecked = false
        
        btnCreateAccount.isEnabled = areFieldsValid && cbTerms.isChecked
    }
}