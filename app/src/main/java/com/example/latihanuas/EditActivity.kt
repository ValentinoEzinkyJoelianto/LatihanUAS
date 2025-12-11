package com.example.latihanuas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class EditActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit)

        val etTitle = findViewById<EditText>(R.id.etEditTitle)
        val etContent = findViewById<EditText>(R.id.etEditContent)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)

        val id = intent.getIntExtra("EXTRA_ID", 0)
        etTitle.setText(intent.getStringExtra("EXTRA_TITLE"))
        etContent.setText(intent.getStringExtra("EXTRA_CONTENT"))

        btnUpdate.setOnClickListener {
            val newTitle = etTitle.text.toString()
            val newContent = etContent.text.toString()

            val updatedNote = Note(id = id, title = newTitle, content = newContent)

            lifecycleScope.launch {
                AppDatabase.getDatabase(this@EditActivity).funnoteDao().update(updatedNote)
                Toast.makeText(this@EditActivity, "Berhasil Diupdate!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}