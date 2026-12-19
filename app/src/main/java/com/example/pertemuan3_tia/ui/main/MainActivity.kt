package com.example.pertemuan3_tia.ui.main

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.DrawableCompat
import androidx.core.view.MenuItemCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.pertemuan3_tia.R
import com.example.pertemuan3_tia.data.repository.ReportRepository
import com.example.pertemuan3_tia.databinding.ActivityMainBinding
import com.example.pertemuan3_tia.ui.facility.FacilityFragment
import com.example.pertemuan3_tia.ui.fasilitasonline.FasilitasOnlineFragment
import com.example.pertemuan3_tia.ui.home.HomeFragment
import com.example.pertemuan3_tia.ui.profile.ProfileFragment
import com.example.pertemuan3_tia.ui.report.HistoryFragment
import com.example.pertemuan3_tia.ui.report.ReportFragment
import com.example.pertemuan3_tia.ui.tutorial.TutorialMessageActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.toolbar.setPadding(0, systemBars.top, 0, 0)
            binding.bottomNavView.setPadding(0, 0, 0, systemBars.bottom)
            WindowInsetsCompat.CONSUMED
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Smart Public Facility"

        lifecycleScope.launch {
            ReportRepository.initialize(this@MainActivity)
        }

        binding.bottomNavView.setOnItemSelectedListener { item ->
            showFragment(fragmentForMenuItem(item.itemId))
            true
        }

        binding.bottomNavView.setOnItemReselectedListener { item ->
            if (isShowingFasilitasOnline()) {
                showFragment(fragmentForMenuItem(item.itemId))
            }
        }

        if (savedInstanceState == null) {
            if (intent.getBooleanExtra(EXTRA_OPEN_REPORT, false)) {
                openReportFromIntent(intent)
            } else {
                showFragment(HomeFragment())
            }
        } else {
            binding.toolbar.visibility =
                if (isShowingFasilitasOnline()) View.GONE else View.VISIBLE
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (isShowingFasilitasOnline()) {
                    if (binding.bottomNavView.selectedItemId != R.id.home) {
                        binding.bottomNavView.selectedItemId = R.id.home
                    } else {
                        showFragment(HomeFragment())
                    }
                } else if (binding.bottomNavView.selectedItemId != R.id.home) {
                    binding.bottomNavView.selectedItemId = R.id.home
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        if (intent.getBooleanExtra(EXTRA_OPEN_REPORT, false)) {
            openReportFromIntent(intent)
        }
    }

    private fun openReportFromIntent(intent: Intent) {
        val reportFragment = ReportFragment().apply {
            arguments = Bundle().apply {
                putString(
                    ReportFragment.ARG_FACILITY_NAME,
                    intent.getStringExtra(EXTRA_REPORT_FACILITY_NAME)
                )
                putString(
                    ReportFragment.ARG_FACILITY_LOCATION,
                    intent.getStringExtra(EXTRA_REPORT_FACILITY_LOCATION)
                )
            }
        }
        binding.bottomNavView.menu.findItem(R.id.report)?.isChecked = true
        showFragment(reportFragment)
    }

    private fun fragmentForMenuItem(itemId: Int): Fragment = when (itemId) {
        R.id.home -> HomeFragment()
        R.id.facilities -> FacilityFragment()
        R.id.report -> ReportFragment()
        R.id.history -> HistoryFragment()
        R.id.profile -> ProfileFragment()
        else -> HomeFragment()
    }

    private fun isShowingFasilitasOnline(): Boolean {
        return supportFragmentManager.findFragmentById(binding.fragmentContainer.id) is FasilitasOnlineFragment
    }

    fun openFasilitasOnline() {
        showFragment(FasilitasOnlineFragment())
    }

    private fun showFragment(fragment: Fragment) {
        binding.toolbar.visibility =
            if (fragment is FasilitasOnlineFragment) View.GONE else View.VISIBLE
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .commit()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        val white = ContextCompat.getColor(this, R.color.white)
        val whiteTint = ColorStateList.valueOf(white)
        for (i in 0 until menu.size()) {
            val menuItem = menu.getItem(i)
            MenuItemCompat.setIconTintList(menuItem, whiteTint)
            menuItem.icon?.let { icon ->
                val wrapped = DrawableCompat.wrap(icon.mutate())
                DrawableCompat.setTint(wrapped, white)
                menuItem.icon = wrapped
            }
        }
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_fasilitas_online -> {
            openFasilitasOnline()
            true
        }
        R.id.action_search -> {
            binding.bottomNavView.selectedItemId = R.id.facilities
            true
        }
        R.id.action_settings -> {
            MaterialAlertDialogBuilder(this)
                .setTitle("Tentang Aplikasi")
                .setMessage("Smart Public Facility membantu masyarakat menemukan fasilitas umum dan menyampaikan laporan kondisi fasilitas di Kota Pekanbaru.")
                .setPositiveButton("Tutup", null)
                .show()
            true
        }
        R.id.action_tutorial -> {
            startActivity(Intent(this, TutorialMessageActivity::class.java))
            true
        }
        else -> super.onOptionsItemSelected(item)
    }

    companion object {
        const val EXTRA_OPEN_REPORT = "open_report"
        const val EXTRA_REPORT_FACILITY_NAME = "report_facility_name"
        const val EXTRA_REPORT_FACILITY_LOCATION = "report_facility_location"
    }
}
