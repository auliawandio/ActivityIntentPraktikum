package com.example.activityintentpraktikum

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etUmur = findViewById<EditText>(R.id.etUmur)
        val etStatus = findViewById<EditText>(R.id.etStatus)
        val btnLanjut = findViewById<Button>(R.id.btnLanjut)
        val btnBukaWeb = findViewById<Button>(R.id.btnBukaWeb)

        // Explicit Intent
        btnLanjut.setOnClickListener {
            val nama = etNama.text.toString()
            val umur = etUmur.text.toString()
            val status = etStatus.text.toString()

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("extra_nama", nama)
            intent.putExtra("extra_umur", umur)
            intent.putExtra("extra_status", status)

            startActivity(intent)
        }

        // Implicit Intent
        btnBukaWeb.setOnClickListener {
            val url = "https://developer.android.com"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}