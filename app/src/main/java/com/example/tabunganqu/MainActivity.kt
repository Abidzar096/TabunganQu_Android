package com.example.tabunganqu

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referensi ke kontainer menu (3 tombol utama)
        val menuContainer = findViewById<LinearLayout>(R.id.ll_menu)

        // 1. Fitur Top Up
        menuContainer.getChildAt(0).setOnClickListener {
            val intent = Intent(this, TopUpActivity::class.java)
            startActivity(intent)
        }

        // 2. Fitur Riwayat
        menuContainer.getChildAt(1).setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }

        // 3. Fitur Pembayaran
        menuContainer.getChildAt(2).setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java)
            startActivity(intent)
        }

        // 4. Tombol Pengaturan
        findViewById<android.widget.Button>(R.id.btn_settings).setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }
    }
}