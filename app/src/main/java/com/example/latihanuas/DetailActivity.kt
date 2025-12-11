package com.example.latihanuas

import androidx.appcompat.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class DetailActivity : AppCompatActivity() {
    private var noteId = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvContent = findViewById<TextView>(R.id.tvDetailContent)
        val btnEdit = findViewById<Button>(R.id.btnEdit)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        noteId = intent.getIntExtra("EXTRA_ID", 0)
        val title = intent.getStringExtra("EXTRA_TITLE")
        val content = intent.getStringExtra("EXTRA_CONTENT")

        tvTitle.text = title
        tvContent.text = content

        btnEdit.setOnClickListener {
            val intent = Intent(this, EditActivity::class.java)
            intent.putExtra("EXTRA_ID", noteId)
            intent.putExtra("EXTRA_TITLE", title)
            intent.putExtra("EXTRA_CONTENT", content)
            startActivity(intent)
            finish()
        }

        btnDelete.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Hapus Catatan?")
                .setMessage("Data tidak bisa dikembalikan.")
                .setPositiveButton("Hapus") { _, _ ->
                    val note = Note(id = noteId, title = title ?: "", content = content ?: "")

                    lifecycleScope.launch {
                        AppDatabase.getDatabase(this@DetailActivity).funnoteDao().delete(note)
                        Toast.makeText(this@DetailActivity, "Terhapus!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }
}