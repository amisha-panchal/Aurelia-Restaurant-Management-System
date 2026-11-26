package com.example.aurelia

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest

class SignupActivity : ComponentActivity() {

    private lateinit var auth: FirebaseAuth
    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        auth = FirebaseAuth.getInstance()

        val name = findViewById<EditText>(R.id.etFullName)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val confirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val ivPasswordToggle = findViewById<ImageView>(R.id.ivPasswordToggle)
        val btnCreateAccount = findViewById<Button>(R.id.btnCreateAccount)
        val tvGoToLogin = findViewById<TextView>(R.id.tvGoToLogin)

        // Show / hide password
        ivPasswordToggle.setOnClickListener {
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

        // Create account with Firebase
        btnCreateAccount.setOnClickListener {

            val fullName = name.text.toString().trim()
            val userEmail = email.text.toString().trim()
            val userPassword = password.text.toString()
            val confirmUserPassword = confirmPassword.text.toString()

            when {
                fullName.isEmpty() -> {
                    name.error = "Please enter your name"
                    name.requestFocus()
                }

                userEmail.isEmpty() -> {
                    email.error = "Please enter your email"
                    email.requestFocus()
                }

                !Patterns.EMAIL_ADDRESS.matcher(userEmail).matches() -> {
                    email.error = "Enter a valid email address"
                    email.requestFocus()
                }

                userPassword.isEmpty() -> {
                    password.error = "Please enter a password"
                    password.requestFocus()
                }

                userPassword.length < 6 -> {
                    password.error = "Password must be at least 6 characters"
                    password.requestFocus()
                }

                confirmUserPassword.isEmpty() -> {
                    confirmPassword.error = "Please confirm your password"
                    confirmPassword.requestFocus()
                }

                userPassword != confirmUserPassword -> {
                    confirmPassword.error = "Passwords do not match"
                    confirmPassword.requestFocus()
                }

                else -> {
                    btnCreateAccount.isEnabled = false

                    auth.createUserWithEmailAndPassword(userEmail, userPassword)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                val firebaseUser = auth.currentUser
                                val profileUpdates = UserProfileChangeRequest.Builder()
                                    .setDisplayName(fullName)
                                    .build()

                                firebaseUser?.updateProfile(profileUpdates)
                                    ?.addOnCompleteListener { profileTask ->
                                        btnCreateAccount.isEnabled = true
                                        Toast.makeText(
                                            this,
                                            "Account created successfully!",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        // Navigate directly to HomeActivity
                                        val intent = Intent(this, HomeActivity::class.java).apply {
                                            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                        }
                                        startActivity(intent)
                                    }
                            } else {
                                btnCreateAccount.isEnabled = true
                                Toast.makeText(
                                    this,
                                    task.exception?.message ?: "Account creation failed",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }
                }
            }
        }

        // Go to Login page
        tvGoToLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
