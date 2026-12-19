package com.example.pertemuan3_tia.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.pertemuan3_tia.ui.facility.FacilityCategoryFragment
import com.example.pertemuan3_tia.ui.facility.FacilityInfoFragment
import com.example.pertemuan3_tia.ui.facility.FacilityListFragment

class FacilityTabsAdapter(activity: FragmentActivity) :
    FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> FacilityInfoFragment()
            1 -> FacilityCategoryFragment()
            2 -> FacilityListFragment()
            else -> FacilityInfoFragment()
        }
    }
}
