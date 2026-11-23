package com.example.pertemuan3_tia.facilitytabs

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class FacilityTabsAdapter(activity: FacilityTabsActivity) :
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
