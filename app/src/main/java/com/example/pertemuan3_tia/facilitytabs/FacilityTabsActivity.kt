
package com.example.pertemuan3_tia.facilitytabs

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.pertemuan3_tia.R
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class FacilityTabsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_facility_tabs)

        val tabLayout = findViewById<TabLayout>(
            R.id.tabLayoutFacility
        )

        val viewPager = findViewById<ViewPager2>(
            R.id.viewPagerFacility
        )

        viewPager.adapter = FacilityTabsAdapter(this)


        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            when (position) {
                0 -> {
                    tab.text = "Informasi"
                    tab.setIcon(android.R.drawable.ic_menu_info_details)
                }

                1 -> {
                    tab.text = "Kategori"
                    tab.setIcon(android.R.drawable.ic_menu_sort_by_size)
                }

                2 -> {
                    tab.text = "Daftar Fasilitas"
                    tab.setIcon(android.R.drawable.ic_menu_agenda)

                    val badge = tab.orCreateBadge
                    badge.isVisible = true
                    badge.number = 6
                }

                else -> {
                    tab.text = "Informasi"
                }
            }
        }.attach()

    }
}
