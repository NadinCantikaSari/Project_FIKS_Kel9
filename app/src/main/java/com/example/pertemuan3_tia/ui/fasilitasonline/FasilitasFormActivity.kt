package com.example.pertemuan3_tia.ui.fasilitasonline

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.pertemuan3_tia.data.api.RetrofitClient
import com.example.pertemuan3_tia.databinding.ActivityFasilitasFormBinding
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class FasilitasFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFasilitasFormBinding
    private var isEdit: Boolean = false
    private var fasilitasId: Long = -1L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFasilitasFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val initialScrollLeft = binding.scrollForm.paddingLeft
        val initialScrollTop = binding.scrollForm.paddingTop
        val initialScrollRight = binding.scrollForm.paddingRight
        val initialScrollBottom = binding.scrollForm.paddingBottom

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime())
            binding.toolbar.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                0
            )
            binding.scrollForm.setPadding(
                initialScrollLeft + systemBars.left,
                initialScrollTop,
                initialScrollRight + systemBars.right,
                initialScrollBottom + maxOf(systemBars.bottom, ime.bottom)
            )
            WindowInsetsCompat.CONSUMED
        }

        isEdit = intent.hasExtra("id")
        fasilitasId = intent.getLongExtra("id", -1L)

        binding.toolbar.title = if (isEdit) "Edit Fasilitas" else "Tambah Fasilitas"
        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.btnSaveFasilitas.text = if (isEdit) "Update" else "Simpan"

        if (isEdit) {
            binding.etNamaFasilitas.setText(intent.getStringExtra("nama_fasilitas").orEmpty())
            binding.etKategori.setText(intent.getStringExtra("kategori").orEmpty())
            binding.etLokasi.setText(intent.getStringExtra("lokasi").orEmpty())
        }

        binding.btnSaveFasilitas.setOnClickListener {
            saveFasilitas()
        }
    }

    private fun saveFasilitas() {
        val nama = binding.etNamaFasilitas.text?.toString()?.trim().orEmpty()
        val kategori = binding.etKategori.text?.toString()?.trim().orEmpty()
        val lokasi = binding.etLokasi.text?.toString()?.trim().orEmpty()

        var firstInvalid = false
        if (nama.isBlank()) {
            binding.etNamaFasilitas.error = "Nama fasilitas wajib diisi"
            binding.etNamaFasilitas.requestFocus()
            firstInvalid = true
        } else {
            binding.etNamaFasilitas.error = null
        }

        if (kategori.isBlank()) {
            binding.etKategori.error = "Kategori wajib diisi"
            if (!firstInvalid) {
                binding.etKategori.requestFocus()
                firstInvalid = true
            }
        } else {
            binding.etKategori.error = null
        }

        if (lokasi.isBlank()) {
            binding.etLokasi.error = "Alamat / lokasi wajib diisi"
            if (!firstInvalid) {
                binding.etLokasi.requestFocus()
                firstInvalid = true
            }
        } else {
            binding.etLokasi.error = null
        }

        if (firstInvalid) return

        val data = mapOf(
            "nama_fasilitas" to nama,
            "kategori" to kategori,
            "lokasi" to lokasi
        )

        binding.btnSaveFasilitas.isEnabled = false

        lifecycleScope.launch {
            try {
                val response = if (isEdit) {
                    RetrofitClient.service.editFasilitas(
                        RetrofitClient.API_KEY,
                        "eq.$fasilitasId",
                        data
                    )
                } else {
                    RetrofitClient.service.addFasilitas(
                        RetrofitClient.API_KEY,
                        data
                    )
                }

                if (response.isSuccessful) {
                    Toast.makeText(
                        this@FasilitasFormActivity,
                        if (isEdit) "Fasilitas berhasil diperbarui." else "Fasilitas berhasil ditambahkan.",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else {
                    val errorBody = response.errorBody()?.string()?.take(120)
                    val detail = if (!errorBody.isNullOrBlank()) ": $errorBody" else ""
                    Toast.makeText(
                        this@FasilitasFormActivity,
                        "Gagal menyimpan data (HTTP ${response.code()})$detail",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Toast.makeText(
                    this@FasilitasFormActivity,
                    "Gagal terhubung ke server: ${e.localizedMessage ?: "Periksa koneksi internet"}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                binding.btnSaveFasilitas.isEnabled = true
            }
        }
    }
}
