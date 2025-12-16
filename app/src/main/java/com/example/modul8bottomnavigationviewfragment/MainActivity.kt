// src/main/java/com/example/modul8bottomnavigationviewfragment/MainActivity.kt
package com.example.modul8bottomnavigationviewfragment

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.modul8bottomnavigationviewfragment.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // ViewBinding untuk mengakses komponen UI di layout dengan aman (null-safe).
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate (membuat) layout ActivityMainBinding dan menetapkannya sebagai konten view.
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Menetapkan Toolbar yang ada di layout sebagai ActionBar utama untuk Activity ini.
        setSupportActionBar(binding.toolbar)
        // Menghilangkan judul default dari ActionBar agar logo bisa tampil di tengah.
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // --- PENGATURAN NAVIGASI UTAMA ---

        // 1. Temukan NavHostFragment dari layout. Ini adalah "wadah" yang akan menampilkan semua fragment kita.
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        
        // 2. Dapatkan NavController dari NavHostFragment. NavController adalah otak di balik navigasi;
        //    ia yang bertugas untuk menukar fragment di dalam NavHost.
        val navController = navHostFragment.navController

        // 3. Hubungkan BottomNavigationView (menu bawah) dengan NavController.
        //    Dengan baris ini, Android secara otomatis menangani klik pada item menu bawah
        //    dan menavigasikan ke fragment yang sesuai (jika ID item menu sama dengan ID fragment tujuan).
        binding.bottomNavView.setupWithNavController(navController)
    }
}
