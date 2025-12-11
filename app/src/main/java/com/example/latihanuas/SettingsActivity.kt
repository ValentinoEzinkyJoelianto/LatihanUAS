package com.example.latihanuas

import android.content.Context
import android.content.Intent
import android.net.Uri // Jangan lupa import ini
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val menuItems = arrayOf("Bagikan Aplikasi", "Versi 1.0", "Tentang Pembuat", "Keluar Aplikasi")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, menuItems)

        val listView = findViewById<ListView>(R.id.listViewSettings)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            when (position) {
                0 -> {
                    val shareIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, "Halo, cobain aplikasi buatanku yuk!")
                        type = "text/plain"
                    }
                    startActivity(Intent.createChooser(shareIntent, "Bagikan ke..."))
                }
                1 -> {
                    Toast.makeText(this, "Aplikasi ini berjalan di Versi 1.0", Toast.LENGTH_SHORT).show()
                }
                2 -> {
                    val url = "https://github.com/ValentinoEzinkyJoelianto"

                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.data = Uri.parse(url)
                    startActivity(intent)
                }
                3 -> {
                    showLogoutConfirmation()
                }
            }
        }
    }
    private fun showLogoutConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Konfirmasi")
            .setMessage("Yakin ingin keluar dari akun?")
            .setPositiveButton("Ya, Keluar") { _, _ ->
                performLogout()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun performLogout() {
        val sharedPref = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        sharedPref.edit().clear().apply()

        val intent = Intent(this, LoginActivity::class.java)

        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

        startActivity(intent)
        finish()
    }
}