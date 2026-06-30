package com.example.tabunganqu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CustomerServiceAiActivity : AppCompatActivity() {

    private lateinit var chatContainer: LinearLayout
    private lateinit var etMessage: EditText
    private lateinit var btnSend: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_customer_service_ai)

        chatContainer = findViewById(R.id.chat_container)
        etMessage = findViewById(R.id.et_message)
        btnSend = findViewById(R.id.btn_send)

        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }

        btnSend.setOnClickListener {
            val message = etMessage.text.toString().trim()
            if (message.isNotEmpty()) {
                addUserMessage(message)
                etMessage.setText("")
                
                // Simulate AI Response after a short delay
                chatContainer.postDelayed({
                    addAiMessage("Terima kasih atas pesan Anda. Saya sedang memproses pertanyaan Anda mengenai '$message'.")
                }, 1000)
            }
        }

        // Shortcut Button Listeners
        findViewById<View>(R.id.btn_shortcut_transaction).setOnClickListener {
            addUserMessage("I have a transaction issue")
            showTransactionDetails()
        }

        findViewById<View>(R.id.btn_shortcut_topup).setOnClickListener {
            addUserMessage("How to top up my balance?")
            addAiMessage("Untuk melakukan Top Up, Anda bisa pergi ke halaman Dashboard dan klik menu 'Top Up', lalu ikuti instruksi pembayaran.")
        }

        findViewById<View>(R.id.btn_shortcut_refund).setOnClickListener {
            addUserMessage("I want to request a refund")
            addAiMessage("Mohon maaf atas ketidaknyamanannya. Untuk pengajuan refund, silakan lampirkan bukti transaksi Anda di sini.")
        }

        findViewById<View>(R.id.btn_shortcut_pin).setOnClickListener {
            addUserMessage("How to change my PIN?")
            addAiMessage("Anda dapat mengubah PIN melalui menu Pengaturan > Keamanan > Ubah PIN.")
        }

        findViewById<View>(R.id.btn_shortcut_human).setOnClickListener {
            addUserMessage("I want to talk to a human")
            addAiMessage("Tentu, saya akan menghubungkan Anda dengan tim dukungan kami. Mohon tunggu sebentar...")
        }

        findViewById<ImageView>(R.id.btn_attach).setOnClickListener {
            Toast.makeText(this, "Lampirkan file diklik", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageView>(R.id.btn_mic).setOnClickListener {
            Toast.makeText(this, "Voice input aktif...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun addUserMessage(text: String) {
        val view = LayoutInflater.from(this).inflate(R.layout.item_chat_user, chatContainer, false)
        view.findViewById<TextView>(R.id.tv_message).text = text
        view.findViewById<TextView>(R.id.tv_time).text = getCurrentTime() + " ✓✓"
        chatContainer.addView(view)
        scrollToBottom()
    }

    private fun addAiMessage(text: String) {
        val view = LayoutInflater.from(this).inflate(R.layout.item_chat_ai, chatContainer, false)
        view.findViewById<TextView>(R.id.tv_message).text = text
        view.findViewById<TextView>(R.id.tv_time).text = getCurrentTime()
        chatContainer.addView(view)
        scrollToBottom()
    }

    private fun showTransactionDetails() {
        // Here we simulate showing the transaction card like in the image
        val view = LayoutInflater.from(this).inflate(R.layout.item_chat_transaction, chatContainer, false)
        // Set data if needed
        chatContainer.addView(view)
        scrollToBottom()
    }

    private fun getCurrentTime(): String {
        return SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
    }

    private fun scrollToBottom() {
        val scrollView = chatContainer.parent as View
        scrollView.post {
            if (scrollView is android.widget.ScrollView) {
                scrollView.fullScroll(View.FOCUS_DOWN)
            }
        }
    }
}