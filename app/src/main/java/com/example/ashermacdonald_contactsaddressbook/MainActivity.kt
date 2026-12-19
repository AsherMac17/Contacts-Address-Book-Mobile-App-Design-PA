package com.example.ashermacdonald_contactsaddressbook

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button

// Asher Macdonald
// Contacts Mobile App PA
// December 19, 2026
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val alexButton = findViewById<Button>(R.id.btnAlex)
        val averyButton = findViewById<Button>(R.id.btnAvery)

        alexButton.setOnClickListener {
            startActivity(Intent(this, AlexActivity::class.java))
        }

        averyButton.setOnClickListener {
            startActivity(Intent(this, AveryActivity::class.java))
        }
    }
}