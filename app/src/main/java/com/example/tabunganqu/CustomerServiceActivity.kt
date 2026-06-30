package com.example.tabunganqu

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import android.widget.LinearLayout

class CustomerServiceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_customer_service)

        val listContainer = findViewById<LinearLayout>(R.id.container_cs_list).getChildAt(0) as LinearLayout

        // Customer Service -> Open AI Chat
        listContainer.getChildAt(0).setOnClickListener {
            val intent = Intent(this, CustomerServiceAiActivity::class.java)
            startActivity(intent)
        }

        // WhatsApp
        listContainer.getChildAt(1).setOnClickListener {
            Toast.makeText(this, "Membuka WhatsApp...", Toast.LENGTH_SHORT).show()
        }

        // Email
        listContainer.getChildAt(2).setOnClickListener {
            Toast.makeText(this, "Mengirim Email...", Toast.LENGTH_SHORT).show()
        }

        // FAQ
        listContainer.getChildAt(3).setOnClickListener {
            Toast.makeText(this, "Membuka FAQ...", Toast.LENGTH_SHORT).show()
        }
    }
}