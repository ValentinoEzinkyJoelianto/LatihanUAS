package com.example.latihanuas

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Cek dulu, apakah user sudah ada datanya?
        val sharedPref = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        if (sharedPref.contains("NAMA")) {
            // Kalau sudah ada nama, langsung masuk ke Main
            startActivity(Intent(this, MainActivity::class.java))
            finish() // Tutup LoginActivity agar tidak bisa di-back
            return
        }

        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val inputName = etUsername.text.toString()

            if (inputName.isNotEmpty()) {
                // Simpan nama ke Shared Preferences
                sharedPref.edit().putString("NAMA", inputName).apply()

                // Pindah ke Main
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Nama tidak boleh kosong!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}