// Student Name: Ahmed Alnajjar | Student ID: 1301215200
package com.example.advancednavigationapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.advancednavigationapp.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var backPressedOnceTime: Long = 0L
    private val exitWindowMillis = 2000L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupValidationWatchers()
        setupLoginButton()
        setupCustomBackExit()
    }

    private fun setupValidationWatchers() {
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                validateInputs()
            }

            override fun afterTextChanged(s: Editable?) = Unit
        }

        binding.etEmail.addTextChangedListener(textWatcher)
        binding.etPassword.addTextChangedListener(textWatcher)
        validateInputs()
    }

    private fun validateInputs() {
        val email = binding.etEmail.text?.toString()?.trim().orEmpty()
        val password = binding.etPassword.text?.toString().orEmpty()

        val isEmailValid = email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
        val isPasswordValid = password.length >= 6

        binding.btnLogin.isEnabled = isEmailValid && isPasswordValid
    }

    private fun setupLoginButton() {
        binding.btnLogin.setOnClickListener {
            val intent = Intent(this, ModeActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupCustomBackExit() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val now = System.currentTimeMillis()
                if (now - backPressedOnceTime <= exitWindowMillis) {
                    finishAffinity()
                } else {
                    backPressedOnceTime = now
                    Snackbar.make(
                        binding.mainRootLayout,
                        getString(R.string.press_back_again),
                        Snackbar.LENGTH_SHORT
                    ).show()
                }
            }
        })
    }
}
