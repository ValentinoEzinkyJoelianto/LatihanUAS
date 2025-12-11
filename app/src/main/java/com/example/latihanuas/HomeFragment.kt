package com.example.latihanuas

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.fragment_home) {
    private lateinit var recyclerView: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPref = requireActivity().getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        if (!sharedPref.contains("NAMA")) {
            sharedPref.edit().putString("NAMA", "Pengguna Baru").apply()
        }
        val namaUser = sharedPref.getString("NAMA", "Guest")

        view.findViewById<TextView>(R.id.tvWelcome).text = "Selamat Datang, $namaUser"

        val btnMenu = view.findViewById<ImageButton>(R.id.btnMenu)
        btnMenu.setOnClickListener {
            (activity as? MainActivity)?.openDrawer()
        }

        val btnSettings = view.findViewById<ImageButton>(R.id.btnToSettings)
        btnSettings.setOnClickListener {
            val intent = Intent(requireContext(), SettingsActivity::class.java)
            startActivity(intent)
        }

        view.findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            findNavController().navigate(R.id.action_home_to_add)
        }

        recyclerView = view.findViewById(R.id.rvNotes)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    override fun onResume() {
        super.onResume()
        loadData()
        updateWelcome()
    }
    private fun updateWelcome() {
        view?.let { v ->
            val sharedPref = requireActivity().getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
            val namaUser = sharedPref.getString("NAMA", "Guest")

            v.findViewById<TextView>(R.id.tvWelcome).text = "Selamat Datang, $namaUser"
        }
    }
    private fun loadData() {
        lifecycleScope.launch {
            context?.let { ctx ->
                val database = AppDatabase.getDatabase(ctx)
                val notes = database.funnoteDao().getAllNotes()
                recyclerView.adapter = NoteAdapter(notes)
            }
        }
    }
}