package com.example.tabunganqu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TopUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_topup)

        val etAmount = findViewById<EditText>(R.id.et_amount)
        val btnConfirm = findViewById<Button>(R.id.btn_confirm_topup)

        btnConfirm.setOnClickListener {
            val amount = etAmount.text.toString()
            if (amount.isNotEmpty()) {
                Toast.makeText(this, "Top Up sebesar Rp $amount berhasil!", Toast.LENGTH_LONG).show()
                finish()
            } else {
                Toast.makeText(this, "Masukkan nominal top up", Toast.LENGTH_SHORT).show()
            }
        }
    }
}