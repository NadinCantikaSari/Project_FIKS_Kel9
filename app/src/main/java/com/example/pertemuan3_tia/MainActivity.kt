package com.example.pertemuan3_tia

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.pertemuan3_tia.Home.HomeFragment
import com.example.pertemuan3_tia.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Smart Public Facility"

        if (savedInstanceState == null) showFragment(HomeFragment())
        binding.bottomNavView.setOnItemSelectedListener { item ->
            val fragment = when (item.itemId) {
                R.id.home -> HomeFragment()
                R.id.facilities -> FacilityFragment()
                R.id.report -> ReportFragment()
                R.id.history -> HistoryFragment()
                R.id.profile -> ProfileFragment()
                else -> HomeFragment()
            }
            showFragment(fragment)
            true
        }
        if (savedInstanceState == null && intent.getBooleanExtra("open_report", false)) {
            binding.bottomNavView.selectedItemId = R.id.report
        }
    }

    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .commit()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_search -> {
            binding.bottomNavView.selectedItemId = R.id.facilities
            true
        }
        R.id.action_settings -> {
            AlertDialog.Builder(this).setTitle("Tentang Aplikasi")
                .setMessage("Smart Public Facility membantu masyarakat menemukan fasilitas umum dan menyampaikan laporan kondisi fasilitas di Kota Pekanbaru.")
                .setPositiveButton("Tutup", null).show()
            true
        }
        R.id.action_tutorial -> {
            startActivity(Intent(this, TutorialMessageActivity::class.java))
            true
        }
        else -> super.onOptionsItemSelected(item)
    }

    override fun onBackPressed() {
        if (binding.bottomNavView.selectedItemId != R.id.home) {
            binding.bottomNavView.selectedItemId = R.id.home
        } else {
            super.onBackPressed()
        }
    }
}
