package com.example.tabunganqu

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        findViewById<CardView>(R.id.menu_profile).setOnClickListener {
            Toast.makeText(this, "Profil Saya diklik", Toast.LENGTH_SHORT).show()
        }

        findViewById<CardView>(R.id.menu_password).setOnClickListener {
            Toast.makeText(this, "Ubah Password diklik", Toast.LENGTH_SHORT).show()
        }

        findViewById<CardView>(R.id.menu_notifications).setOnClickListener {
            Toast.makeText(this, "Notifikasi diklik", Toast.LENGTH_SHORT).show()
        }

        findViewById<CardView>(R.id.menu_help).setOnClickListener {
            val intent = Intent(this, CustomerServiceActivity::class.java)
            startActivity(intent)
        }

        findViewById<CardView>(R.id.menu_terms).setOnClickListener {
            Toast.makeText(this, "Syarat & Ketentuan diklik", Toast.LENGTH_SHORT).show()
        }

        findViewById<CardView>(R.id.menu_privacy).setOnClickListener {
            Toast.makeText(this, "Kebijakan Privasi diklik", Toast.LENGTH_SHORT).show()
        }
    }
}