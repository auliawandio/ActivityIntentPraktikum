package com.example.activityintentpraktikum

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        initView()
        tampilkanData()
    }

    private fun initView() {
        tvResult = findViewById(R.id.tvResult)
    }

    private fun tampilkanData() {
        val nama = intent.getStringExtra(MainActivity.EXTRA_NAMA) ?: "-"
        val umur = intent.getStringExtra(MainActivity.EXTRA_UMUR) ?: "-"
        val status = intent.getStringExtra(MainActivity.EXTRA_STATUS) ?: "-"

        val result = formatData(nama, umur, status)
        tvResult.text = result
    }

    private fun formatData(nama: String, umur: String, status: String): String {
        return "Nama: $nama\nUmur: $umur\nStatus: $status"
    }
}