package com.example.pertemuan3_tia.ui.facility

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.pertemuan3_tia.R
import com.example.pertemuan3_tia.adapter.FacilityTabsAdapter
import com.example.pertemuan3_tia.data.model.FacilityDataProvider
import com.example.pertemuan3_tia.data.repository.ReportRepository
import com.example.pertemuan3_tia.databinding.ActivityFacilityTabsBinding
import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.coroutines.launch

class FacilityTabsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFacilityTabsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFacilityTabsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.toolbarFacility.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                0
            )
            binding.viewPagerFacility.setPadding(
                systemBars.left,
                0,
                systemBars.right,
                systemBars.bottom
            )
            WindowInsetsCompat.CONSUMED
        }

        binding.toolbarFacility.setNavigationOnClickListener {
            finish()
        }

        binding.viewPagerFacility.adapter = FacilityTabsAdapter(this)

        TabLayoutMediator(binding.tabLayoutFacility, binding.viewPagerFacility) { tab, position ->
            when (position) {
                0 -> {
                    tab.text = "Informasi"
                    tab.setIcon(R.drawable.ic_info)
                }
                1 -> {
                    tab.text = "Kategori"
                    tab.setIcon(R.drawable.ic_search)
                }
                2 -> {
                    tab.text = "Daftar Fasilitas"
                    tab.setIcon(R.drawable.ic_facility)
                    val badge = tab.orCreateBadge
                    badge.isVisible = true
                    badge.number = FacilityDataProvider.defaultFacilities.size
                }
            }
        }.attach()

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                ReportRepository.allFacilities(this@FacilityTabsActivity).collect { dbEntities ->
                    val facilityTab = binding.tabLayoutFacility.getTabAt(2)
                    facilityTab?.orCreateBadge?.apply {
                        isVisible = true
                        number = dbEntities.size + FacilityDataProvider.defaultFacilities.size
                    }
                }
            }
        }
    }
}
