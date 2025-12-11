package com.example.latihanuas

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val etName = findViewById<TextInputEditText>(R.id.etProfileName)
        val btnSave = findViewById<Button>(R.id.btnSaveProfile)

        val sharedPref = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        val currentName = sharedPref.getString("NAMA", "")
        etName.setText(currentName)

        btnSave.setOnClickListener {
            val newName = etName.text.toString()

            sharedPref.edit().putString("NAMA", newName).apply()

            Toast.makeText(this, "Profile Disimpan!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}