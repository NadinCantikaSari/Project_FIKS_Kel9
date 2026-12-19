package com.example.pertemuan3_tia.ui.report

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.pertemuan3_tia.data.entity.ReportEntity
import com.example.pertemuan3_tia.data.repository.ReportRepository
import com.example.pertemuan3_tia.databinding.FragmentReportBinding
import com.example.pertemuan3_tia.utils.ImageUtils
import com.example.pertemuan3_tia.utils.SessionManager
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ReportFragment : Fragment() {

    private var _binding: FragmentReportBinding? = null
    private val binding get() = _binding!!

    private var savedPhotoPath: String? = null

    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                val path = ImageUtils.copyUriToInternalJpg(requireContext(), uri, prefix = "report")
                savedPhotoPath = path
                if (path != null) {
                    binding.btnUploadPhoto.text = "Foto .jpg berhasil dipilih ✓"
                    binding.cardPhotoPreview.visibility = View.VISIBLE
                    Glide.with(requireContext())
                        .load(File(path))
                        .centerCrop()
                        .into(binding.imgPhotoPreview)
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Gagal memproses file foto.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val types = listOf(
            "Pilih Jenis Kerusakan",
            "Lampu rusak",
            "Jalan rusak",
            "Sampah berserakan",
            "Bangku rusak",
            "Fasilitas rusak",
            "Ulasan / Saran",
            "Lainnya"
        )
        binding.spinnerDamageType.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            types
        )

        // Pre-fill from DetailActivity if provided
        arguments?.getString(ARG_FACILITY_NAME)?.let {
            if (it.isNotBlank()) binding.edtFacilityName.setText(it)
        }
        arguments?.getString(ARG_FACILITY_LOCATION)?.let {
            if (it.isNotBlank()) binding.edtLocation.setText(it)
        }

        binding.btnUploadPhoto.setOnClickListener {
            imagePicker.launch("image/*")
        }

        binding.btnSubmitReport.setOnClickListener {
            val facilityName = binding.edtFacilityName.text?.toString()?.trim().orEmpty()
            val desc = binding.edtDescription.text?.toString()?.trim().orEmpty()
            val loc = binding.edtLocation.text?.toString()?.trim().orEmpty()

            if (binding.spinnerDamageType.selectedItemPosition == 0 || desc.isBlank() || loc.isBlank()) {
                Toast.makeText(
                    requireContext(),
                    "Lengkapi jenis kerusakan, deskripsi, dan lokasi.",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val date = SimpleDateFormat("dd MMM yyyy - HH:mm", Locale("id", "ID")).format(Date())
            val session = SessionManager(requireContext())

            val report = ReportEntity(
                facilityName = facilityName.ifBlank { "Fasilitas Publik" },
                type = binding.spinnerDamageType.selectedItem.toString(),
                description = desc,
                location = loc,
                date = date,
                status = "Diproses",
                photoUri = savedPhotoPath,
                reporterName = session.getUserName()
            )

            viewLifecycleOwner.lifecycleScope.launch {
                try {
                    ReportRepository.add(requireContext(), report)
                    Toast.makeText(
                        requireContext(),
                        "Laporan berhasil disimpan.",
                        Toast.LENGTH_LONG
                    ).show()

                    binding.spinnerDamageType.setSelection(0)
                    binding.edtFacilityName.setText("")
                    binding.edtDescription.setText("")
                    binding.edtLocation.setText("")
                    savedPhotoPath = null
                    binding.btnUploadPhoto.text = "Unggah Foto Bukti (.jpg)"
                    binding.imgPhotoPreview.setImageDrawable(null)
                    binding.cardPhotoPreview.visibility = View.GONE
                } catch (e: Exception) {
                    Toast.makeText(
                        requireContext(),
                        "Gagal menyimpan laporan: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val ARG_FACILITY_NAME = "arg_facility_name"
        const val ARG_FACILITY_LOCATION = "arg_facility_location"
    }
}
