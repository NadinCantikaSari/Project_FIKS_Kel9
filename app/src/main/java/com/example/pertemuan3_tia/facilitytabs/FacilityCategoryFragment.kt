package com.example.pertemuan3_tia.facilitytabs

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.fragment.app.Fragment

class FacilityCategoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val context = requireContext()

        val scrollView = ScrollView(context).apply {
            setBackgroundColor(Color.rgb(250, 247, 255))
            isFillViewport = true
        }

        val mainLayout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20.dp(), 20.dp(), 20.dp(), 24.dp())
        }

        // Judul halaman
        val title = TextView(context).apply {
            text = "Kategori Fasilitas Umum"
            textSize = 21f
            setTextColor(Color.rgb(92, 45, 140))
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER
        }

        mainLayout.addView(title)

        // Deskripsi halaman
        val subtitle = TextView(context).apply {
            text = "Jelajahi berbagai kategori fasilitas yang tersedia di Kota Pekanbaru."
            textSize = 13f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(8.dp(), 8.dp(), 8.dp(), 20.dp())
        }

        mainLayout.addView(subtitle)

        // Enam kategori tetap dipertahankan
        addCategoryCard(
            mainLayout,
            "🌳",
            "Taman",
            "Temukan taman kota dan ruang terbuka untuk bersantai."
        )

        addCategoryCard(
            mainLayout,
            "📚",
            "Pendidikan",
            "Informasi fasilitas pendidikan dan perpustakaan umum."
        )

        addCategoryCard(
            mainLayout,
            "🏥",
            "Kesehatan",
            "Temukan fasilitas kesehatan untuk kebutuhan masyarakat."
        )

        addCategoryCard(
            mainLayout,
            "🕌",
            "Tempat Ibadah",
            "Informasi tempat ibadah yang tersedia di sekitar kota."
        )

        addCategoryCard(
            mainLayout,
            "⚽",
            "Olahraga",
            "Temukan lapangan dan fasilitas untuk kegiatan olahraga."
        )

        addCategoryCard(
            mainLayout,
            "🏙️",
            "Fasilitas Umum",
            "Jelajahi berbagai fasilitas umum lainnya di Kota Pekanbaru."
        )

        scrollView.addView(mainLayout)

        return scrollView
    }

    private fun addCategoryCard(
        parent: LinearLayout,
        emoji: String,
        title: String,
        description: String
    ) {
        val context = requireContext()

        val card = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(16.dp(), 16.dp(), 16.dp(), 16.dp())

            background = GradientDrawable().apply {
                setColor(Color.WHITE)
                cornerRadius = 16.dp().toFloat()
                setStroke(1.dp(), Color.rgb(225, 205, 245))
            }

            elevation = 3.dp().toFloat()
        }

        // Ikon kategori
        val icon = TextView(context).apply {
            text = emoji
            textSize = 30f
            gravity = Gravity.CENTER
        }

        card.addView(
            icon,
            LinearLayout.LayoutParams(55.dp(), 55.dp())
        )

        // Informasi kategori
        val textLayout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12.dp(), 0, 0, 0)
        }

        val categoryTitle = TextView(context).apply {
            text = title
            textSize = 16f
            setTextColor(Color.rgb(112, 45, 165))
            setTypeface(null, Typeface.BOLD)
        }

        val categoryDescription = TextView(context).apply {
            text = description
            textSize = 12f
            setTextColor(Color.DKGRAY)
            setPadding(0, 6.dp(), 0, 0)
        }

        textLayout.addView(categoryTitle)
        textLayout.addView(categoryDescription)

        card.addView(
            textLayout,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            )
        )

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = 14.dp()
        }

        parent.addView(card, params)
    }

    private fun Int.dp(): Int {
        return (this * resources.displayMetrics.density).toInt()
    }
}
