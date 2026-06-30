package com.example.tabunganqu

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        // Implementasi klik pada tombol filter bawah
        findViewById<android.view.View>(R.id.btn_filter_history).setOnClickListener {
            Toast.makeText(this, "Membuka Filter Riwayat", Toast.LENGTH_SHORT).show()
        }

        findViewById<android.view.View>(R.id.btn_year_filter).setOnClickListener {
            Toast.makeText(this, "Filter Tahun Terpilih", Toast.LENGTH_SHORT).show()
        }
    }
}