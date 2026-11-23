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

class FacilityInfoFragment : Fragment() {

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
            setPadding(20.dp(), 24.dp(), 20.dp(), 24.dp())
        }

        // Header
        val header = TextView(context).apply {
            text = "Selamat Datang! 👋"
            textSize = 25f
            setTextColor(Color.rgb(92, 45, 140))
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER
        }

        mainLayout.addView(header)

        val subtitle = TextView(context).apply {
            text = "Smart Public Facility"
            textSize = 17f
            setTextColor(Color.rgb(130, 75, 175))
            gravity = Gravity.CENTER
            setPadding(0, 8.dp(), 0, 4.dp())
        }

        mainLayout.addView(subtitle)

        val description = TextView(context).apply {
            text = "Temukan informasi fasilitas umum di Kota Pekanbaru dengan mudah melalui aplikasi ini."
            textSize = 14f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(8.dp(), 8.dp(), 8.dp(), 20.dp())
        }

        mainLayout.addView(description)

        // Kartu informasi
        addInfoCard(
            mainLayout,
            "🏙️",
            "Tentang Aplikasi",
            "Smart Public Facility merupakan aplikasi yang membantu masyarakat Kota Pekanbaru menemukan informasi fasilitas umum."
        )

        addInfoCard(
            mainLayout,
            "📍",
            "Wilayah Layanan",
            "Informasi fasilitas umum yang ditampilkan berfokus pada wilayah Kota Pekanbaru."
        )

        addInfoCard(
            mainLayout,
            "🏞️",
            "Informasi Fasilitas",
            "Jelajahi berbagai kategori fasilitas seperti taman, pendidikan, kesehatan, tempat ibadah, olahraga, dan fasilitas umum lainnya."
        )

        addInfoCard(
            mainLayout,
            "💡",
            "Tujuan Aplikasi",
            "Memudahkan masyarakat dalam memperoleh informasi fasilitas umum dan membantu mengenali fasilitas yang tersedia."
        )

        scrollView.addView(mainLayout)

        return scrollView
    }

    private fun addInfoCard(
        parent: LinearLayout,
        emoji: String,
        title: String,
        description: String
    ) {
        val context = requireContext()

        val card = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16.dp(), 16.dp(), 16.dp(), 16.dp())

            background = GradientDrawable().apply {
                setColor(Color.WHITE)
                cornerRadius = 16.dp().toFloat()
                setStroke(1.dp(), Color.rgb(225, 205, 245))
            }

            elevation = 3.dp().toFloat()
        }

        val heading = TextView(context).apply {
            text = "$emoji  $title"
            textSize = 16f
            setTextColor(Color.rgb(112, 45, 165))
            setTypeface(null, Typeface.BOLD)
        }

        val content = TextView(context).apply {
            text = description
            textSize = 13f
            setTextColor(Color.DKGRAY)
            setPadding(0, 10.dp(), 0, 0)
        }

        card.addView(heading)
        card.addView(content)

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
