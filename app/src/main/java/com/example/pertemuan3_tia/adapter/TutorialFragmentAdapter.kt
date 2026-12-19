package com.example.pertemuan3_tia.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.pertemuan3_tia.ui.tutorial.Tutorial1Fragment
import com.example.pertemuan3_tia.ui.tutorial.Tutorial2Fragment
import com.example.pertemuan3_tia.ui.tutorial.Tutorial3Fragment

class TutorialFragmentAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment = when (position) {
        0 -> Tutorial1Fragment()
        1 -> Tutorial2Fragment()
        else -> Tutorial3Fragment()
    }
}
