package com.example.pertemuan3_tia.ui.facility

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.pertemuan3_tia.R
import com.example.pertemuan3_tia.databinding.ActivityDetailBinding
import com.example.pertemuan3_tia.ui.main.MainActivity
import java.io.File

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val scrollBottomPadding = binding.scrollDetail.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.toolbarDetail.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                0
            )
            binding.scrollDetail.setPadding(
                systemBars.left,
                0,
                systemBars.right,
                scrollBottomPadding + systemBars.bottom
            )
            WindowInsetsCompat.CONSUMED
        }

        binding.toolbarDetail.setNavigationOnClickListener { finish() }

        val name = intent.getStringExtra(EXTRA_NAME) ?: "Fasilitas Publik"
        val category = intent.getStringExtra(EXTRA_CATEGORY) ?: "Umum"
        val location = intent.getStringExtra(EXTRA_LOCATION) ?: "Kota Pekanbaru"
        val hours = intent.getStringExtra(EXTRA_HOURS) ?: "08.00 - 17.00 WIB"
        val status = intent.getStringExtra(EXTRA_STATUS) ?: "Aktif"
        val description = intent.getStringExtra(EXTRA_DESCRIPTION)
            ?: "Fasilitas umum yang dapat dimanfaatkan oleh masyarakat."
        val imageRes = intent.getIntExtra(EXTRA_IMAGE_RES, R.drawable.logo_smart_facility)
        val imageUri = intent.getStringExtra(EXTRA_IMAGE_URI)

        binding.txtNamaFasilitas.text = name
        binding.txtKategori.text = "Kategori: $category"
        binding.txtStatus.text = status
        binding.txtLokasi.text = "Lokasi: $location"
        binding.txtJam.text = "Jam Operasional: $hours"
        binding.txtIsiDeskripsi.text = description

        val photoFile = imageUri?.let { File(it) }
        if (photoFile != null && photoFile.exists()) {
            Glide.with(this)
                .load(photoFile)
                .placeholder(imageRes)
                .centerCrop()
                .into(binding.imgFacilityLogo)
        } else {
            binding.imgFacilityLogo.setImageResource(imageRes)
        }

        binding.btnLihatLokasi.setOnClickListener {
            val uri = Uri.parse(
                "https://www.google.com/maps/search/?api=1&query=" + Uri.encode("$name $location")
            )
            try {
                startActivity(Intent(Intent.ACTION_VIEW, uri))
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(
                    this,
                    "Tidak ada aplikasi Google Maps atau browser untuk membuka lokasi.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        binding.btnLaporkan.setOnClickListener {
            val reportIntent = Intent(this, MainActivity::class.java).apply {
                putExtra(MainActivity.EXTRA_OPEN_REPORT, true)
                putExtra(MainActivity.EXTRA_REPORT_FACILITY_NAME, name)
                putExtra(MainActivity.EXTRA_REPORT_FACILITY_LOCATION, location)
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
            startActivity(reportIntent)
            finish()
        }
    }

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_CATEGORY = "extra_category"
        const val EXTRA_LOCATION = "extra_location"
        const val EXTRA_HOURS = "extra_hours"
        const val EXTRA_STATUS = "extra_status"
        const val EXTRA_DESCRIPTION = "extra_description"
        const val EXTRA_IMAGE_RES = "extra_image_res"
        const val EXTRA_IMAGE_URI = "extra_image_uri"
    }
}
