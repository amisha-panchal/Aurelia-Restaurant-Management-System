package com.example.aurelia

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.ComponentActivity

class QrMenuActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qr_menu)

        val btnQrBack = findViewById<ImageView>(R.id.btnQrBack)
        val btnSimulateScan = findViewById<Button>(R.id.btnSimulateScan)

        btnQrBack.setOnClickListener {
            finish()
        }

        btnSimulateScan.setOnClickListener {
            Toast.makeText(this, "Table #04 QR Verified! Loading Digital Menu...", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
