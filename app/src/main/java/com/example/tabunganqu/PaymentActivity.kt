package com.example.tabunganqu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val etAmount = findViewById<EditText>(R.id.et_payment_amount)
        val btnConfirm = findViewById<Button>(R.id.btn_confirm_payment)

        btnConfirm.setOnClickListener {
            val amount = etAmount.text.toString()
            if (amount.isNotEmpty()) {
                Toast.makeText(this, "Pembayaran sebesar Rp $amount Berhasil!", Toast.LENGTH_LONG).show()
                finish()
            } else {
                Toast.makeText(this, "Masukkan nominal pembayaran", Toast.LENGTH_SHORT).show()
            }
        }
    }
}