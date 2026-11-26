package com.example.aurelia

import android.content.Intent
import android.os.Bundle
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Button
import android.widget.ImageView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set welcome screen layout
        setContentView(R.layout.activity_welcome)

        val logo = findViewById<ImageView>(
            R.id.ivWelcomeLogo
        )

        val button = findViewById<Button>(
            R.id.btnGetStarted
        )

        // Logo fade and zoom animation
        logo.alpha = 0f
        logo.scaleX = 0.85f
        logo.scaleY = 0.85f

        logo.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(1200)
            .setInterpolator(
                AccelerateDecelerateInterpolator()
            )
            .start()

        // Button slide-up animation
        button.alpha = 0f
        button.translationY = 60f

        button.animate()
            .alpha(1f)
            .translationY(0f)
            .setStartDelay(500)
            .setDuration(900)
            .setInterpolator(
                AccelerateDecelerateInterpolator()
            )
            .withEndAction {

                // Gentle button pulse
                button.animate()
                    .scaleX(1.04f)
                    .scaleY(1.04f)
                    .setDuration(700)
                    .withEndAction {

                        button.animate()
                            .scaleX(1f)
                            .scaleY(1f)
                            .setDuration(700)
                            .start()
                    }
                    .start()
            }
            .start()

        // Navigate to Signup screen
        button.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    SignupActivity::class.java
                )
            )
        }
    }
}
