package com.example.pertemuan3_tia

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pertemuan3_tia.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val name = intent.getStringExtra("facility_name") ?: "Taman Kota Pekanbaru"
        val location = intent.getStringExtra("facility_location") ?: "Jl. Gajah Mada, Pekanbaru"
        val description = intent.getStringExtra("facility_description") ?: "Ruang publik yang dapat dimanfaatkan masyarakat."
        binding.txtNamaFasilitas.text = name
        binding.txtLokasi.text = "Lokasi: $location"
        binding.txtIsiDeskripsi.text = description
        binding.btnLihatLokasi.setOnClickListener {
            val uri = Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode("$name $location"))
            startActivity(Intent(Intent.ACTION_VIEW, uri))
        }
        binding.btnLaporkan.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java).putExtra("open_report", true))
            finish()
        }
    }
}
