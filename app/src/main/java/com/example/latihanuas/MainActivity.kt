package com.example.latihanuas

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    lateinit var drawerLayout: DrawerLayout
    lateinit var navigationView: NavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.nav_view)

        // Logika saat item menu diklik
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> { }
                R.id.nav_profile -> {
                    // Logika ke Profile
                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)
                }
                R.id.nav_settings -> {
                    // Logika ke Settings
                    val intent = Intent(this, SettingsActivity::class.java)
                    startActivity(intent)
                }
            }
            // Tutup drawer setelah klik
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }
    }

    override fun onResume() {
        super.onResume()
        updateHeaderProfile()
    }
    private fun updateHeaderProfile() {
        // Ambil Header View (Layout bagian atas menu)
        val headerView = navigationView.getHeaderView(0)

        // Cari TextView yang tadi kita kasih ID di nav_header.xml
        val tvHeaderName = headerView.findViewById<TextView>(R.id.tvHeaderName)

        // Ambil Nama dari Shared Preference
        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)
        val namaUser = sharedPref.getString("NAMA", "Pengguna Baru")

        // Set teksnya
        tvHeaderName.text = "Halo, $namaUser"
    }

    fun openDrawer() {
        if (!drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.openDrawer(GravityCompat.START)
        }
    }
}