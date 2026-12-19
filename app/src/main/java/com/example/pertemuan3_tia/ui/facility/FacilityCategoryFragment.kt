package com.example.pertemuan3_tia.ui.facility

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.pertemuan3_tia.R
import com.example.pertemuan3_tia.databinding.FragmentFacilityCategoryBinding
import com.google.android.material.card.MaterialCardView

class FacilityCategoryFragment : Fragment() {

    private var _binding: FragmentFacilityCategoryBinding? = null
    private val binding get() = _binding!!

    private data class CategoryItem(val emoji: String, val title: String, val description: String)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFacilityCategoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categories = listOf(
            CategoryItem("🌳", "Taman", "Temukan taman kota dan ruang terbuka hijau untuk bersantai."),
            CategoryItem("📚", "Perpustakaan", "Informasi fasilitas literasi dan perpustakaan umum."),
            CategoryItem("🏥", "Kesehatan", "Temukan puskesmas dan rumah sakit untuk kebutuhan medis."),
            CategoryItem("🚌", "Transportasi", "Informasi halte Trans Metro dan terminal penumpang."),
            CategoryItem("🏃", "Olahraga", "Temukan lapangan dan sarana kegiatan olahraga."),
            CategoryItem("🕌", "Tempat Ibadah", "Informasi masjid dan sarana ibadah masyarakat."),
            CategoryItem("🏛️", "Fasilitas Umum", "Jelajahi layanan publik terpadu di Kota Pekanbaru.")
        )

        categories.forEach { item ->
            addCategoryCard(item)
        }
    }

    private fun addCategoryCard(item: CategoryItem) {
        val ctx = requireContext()
        val card = MaterialCardView(ctx).apply {
            radius = dp(16).toFloat()
            cardElevation = dp(2).toFloat()
            strokeWidth = dp(1)
            strokeColor = ctx.getColor(R.color.purple_soft)
            setCardBackgroundColor(Color.WHITE)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = dp(12) }
        }

        val row = LinearLayout(ctx).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
        }

        val icon = TextView(ctx).apply {
            text = item.emoji
            textSize = 28f
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(dp(48), dp(48))
        }

        val col = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        }
        col.addView(TextView(ctx).apply {
            text = item.title
            textSize = 15f
            setTextColor(ctx.getColor(R.color.purple_dark))
            setTypeface(null, android.graphics.Typeface.BOLD)
        })
        col.addView(TextView(ctx).apply {
            text = item.description
            textSize = 12f
            setTextColor(ctx.getColor(R.color.text_muted))
            setPadding(0, dp(4), 0, 0)
        })

        row.addView(icon)
        row.addView(col)
        card.addView(row)
        binding.containerCategories.addView(card)
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
