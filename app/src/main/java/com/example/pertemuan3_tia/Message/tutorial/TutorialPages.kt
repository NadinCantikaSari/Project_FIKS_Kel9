package com.example.pertemuan3_tia.Message.tutorial

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

abstract class TutorialPageFragment : Fragment() {
    abstract val pageTitle: String
    abstract val pageDescription: String
    abstract val pageEmoji: String
    abstract val pageColor: Int
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        val ctx = requireContext()
        return LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; setPadding(28, 28, 28, 28); setBackgroundColor(pageColor)
            addView(TextView(ctx).apply { text = "🏙️"; textSize = 68f; gravity = Gravity.CENTER })
            addView(TextView(ctx).apply { text = pageTitle; textSize = 23f; setTextColor(Color.WHITE); setTypeface(null, 1); gravity = Gravity.CENTER; setPadding(0, 22, 0, 14) })
            addView(TextView(ctx).apply { text = pageDescription; textSize = 16f; setTextColor(Color.WHITE); gravity = Gravity.CENTER })
        }
    }
}
class Tutorial1Fragment : TutorialPageFragment() {
    override val pageTitle = "Selamat Datang!"
    override val pageDescription = "Smart Public Facility membantu kamu mengenal fasilitas umum di Kota Pekanbaru."
    override val pageEmoji = "🏙️"
    override val pageColor = Color.rgb(160, 32, 240)
}
class Tutorial2Fragment : TutorialPageFragment() {
    override val pageTitle = "Temukan Fasilitas"
    override val pageDescription = "Cari fasilitas, lihat alamat, dan buka lokasi fasilitas umum dengan mudah."
    override val pageEmoji = "📍"
    override val pageColor = Color.rgb(123, 22, 184)
}
class Tutorial3Fragment : TutorialPageFragment() {
    override val pageTitle = "Laporkan Masalah"
    override val pageDescription = "Kirim laporan kerusakan dan pantau statusnya melalui menu Riwayat Laporan."
    override val pageEmoji = "📝"
    override val pageColor = Color.rgb(176, 105, 210)
}
