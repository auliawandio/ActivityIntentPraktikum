package com.example.activityintentpraktikum

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tvResult = findViewById<TextView>(R.id.tvResult)

        val nama = intent.getStringExtra("extra_nama") ?: "-"
        val umur = intent.getStringExtra("extra_umur") ?: "-"
        val status = intent.getStringExtra("extra_status") ?: "-"

        val result = "Nama: $nama\nUmur: $umur\nStatus: $status"

        tvResult.text = result
    }
}