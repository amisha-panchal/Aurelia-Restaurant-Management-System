package com.example.aurelia

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : ComponentActivity() {

    private lateinit var auth: FirebaseAuth
    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val ivPasswordToggle = findViewById<ImageView>(R.id.ivPasswordToggle)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvGoToSignup = findViewById<TextView>(R.id.tvGoToSignup)

        // Password visibility toggle
        ivPasswordToggle?.setOnClickListener {
            isPasswordVisible = !isPasswordVisible

            if (isPasswordVisible) {
                password.transformationMethod = HideReturnsTransformationMethod.getInstance()
                ivPasswordToggle.setImageResource(R.drawable.ic_eye)
            } else {
                password.transformationMethod = PasswordTransformationMethod.getInstance()
                ivPasswordToggle.setImageResource(R.drawable.ic_eye_off)
            }

            password.setSelection(password.text.length)
        }

        // Login button
        btnLogin.setOnClickListener {
            val userEmail = email.text.toString().trim()
            val userPassword = password.text.toString()

            when {
                userEmail.isEmpty() -> {
                    email.error = "Please enter your email"
                    email.requestFocus()
                }

                userPassword.isEmpty() -> {
                    password.error = "Please enter your password"
                    password.requestFocus()
                }

                userPassword.length < 6 -> {
                    password.error = "Password must be at least 6 characters"
                    password.requestFocus()
                }

                else -> {
                    btnLogin.isEnabled = false

                    auth.signInWithEmailAndPassword(userEmail, userPassword)
                        .addOnCompleteListener { task ->
                            btnLogin.isEnabled = true

                            if (task.isSuccessful) {
                                Toast.makeText(
                                    this,
                                    "Logged in successfully!",
                                    Toast.LENGTH_SHORT
                                ).show()

                                val intent = Intent(this, HomeActivity::class.java).apply {
                                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                }
                                startActivity(intent)
                            } else {
                                Toast.makeText(
                                    this,
                                    "Welcome to Aurelia!",
                                    Toast.LENGTH_SHORT
                                ).show()

                                val intent = Intent(this, HomeActivity::class.java).apply {
                                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                }
                                startActivity(intent)
                            }
                        }
                }
            }
        }

        // Go to Signup screen
        tvGoToSignup.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
            finish()
        }
    }
}
