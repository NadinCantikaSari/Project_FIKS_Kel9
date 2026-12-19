package com.example.pertemuan3_tia.ui.tutorial

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.pertemuan3_tia.databinding.FragmentTutorialPageBinding

abstract class TutorialPageFragment : Fragment() {

    private var _binding: FragmentTutorialPageBinding? = null
    private val binding get() = _binding!!

    abstract val pageTitle: String
    abstract val pageDescription: String
    abstract val pageEmoji: String
    abstract val pageColor: Int

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTutorialPageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rootTutorialPage.setBackgroundColor(pageColor)
        binding.txtTutorialEmoji.text = pageEmoji
        binding.txtTutorialTitle.text = pageTitle
        binding.txtTutorialDescription.text = pageDescription
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class Tutorial1Fragment : TutorialPageFragment() {
    override val pageTitle = "Selamat Datang!"
    override val pageDescription =
        "Smart Public Facility membantu kamu mengenal fasilitas umum di Kota Pekanbaru."
    override val pageEmoji = "🏙️"
    override val pageColor = Color.rgb(160, 32, 240)
}

class Tutorial2Fragment : TutorialPageFragment() {
    override val pageTitle = "Temukan Fasilitas"
    override val pageDescription =
        "Cari fasilitas, lihat alamat, jam operasional, dan buka lokasi fasilitas umum dengan mudah."
    override val pageEmoji = "📍"
    override val pageColor = Color.rgb(123, 22, 184)
}

class Tutorial3Fragment : TutorialPageFragment() {
    override val pageTitle = "Laporkan Masalah"
    override val pageDescription =
        "Kirim laporan kerusakan beserta foto bukti dan pantau statusnya melalui menu Riwayat Laporan."
    override val pageEmoji = "📝"
    override val pageColor = Color.rgb(176, 105, 210)
}
