package com.example.activityintentpraktikum

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etUmur: EditText
    private lateinit var etStatus: EditText
    private lateinit var btnLanjut: Button
    private lateinit var btnBukaWeb: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initView()
        setListener()
    }

    private fun initView() {
        etNama = findViewById(R.id.etNama)
        etUmur = findViewById(R.id.etUmur)
        etStatus = findViewById(R.id.etStatus)
        btnLanjut = findViewById(R.id.btnLanjut)
        btnBukaWeb = findViewById(R.id.btnBukaWeb)
    }

    private fun setListener() {
        btnLanjut.setOnClickListener {
            kirimData()
        }

        btnBukaWeb.setOnClickListener {
            bukaWebsite()
        }
    }

    private fun kirimData() {
        val nama = etNama.text.toString()
        val umur = etUmur.text.toString()
        val status = etStatus.text.toString()

        if (!validasiInput(nama, umur, status)) return

        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra(EXTRA_NAMA, nama)
        intent.putExtra(EXTRA_UMUR, umur)
        intent.putExtra(EXTRA_STATUS, status)

        startActivity(intent)
    }

    private fun validasiInput(nama: String, umur: String, status: String): Boolean {
        if (nama.isEmpty()) {
            etNama.error = "Nama tidak boleh kosong"
            return false
        }
        if (umur.isEmpty()) {
            etUmur.error = "Umur tidak boleh kosong"
            return false
        }
        if (status.isEmpty()) {
            etStatus.error = "Status tidak boleh kosong"
            return false
        }
        return true
    }

    private fun bukaWebsite() {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(URL_WEBSITE))
        startActivity(intent)
    }

    companion object {
        const val EXTRA_NAMA = "extra_nama"
        const val EXTRA_UMUR = "extra_umur"
        const val EXTRA_STATUS = "extra_status"
        const val URL_WEBSITE = "https://developer.android.com"
    }
}