package com.example.pertemuan3_tia.ui.facility

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.pertemuan3_tia.adapter.FacilityAdapter
import com.example.pertemuan3_tia.data.entity.FacilityEntity
import com.example.pertemuan3_tia.data.model.FacilityDataProvider
import com.example.pertemuan3_tia.data.model.FacilityModel
import com.example.pertemuan3_tia.data.repository.ReportRepository
import com.example.pertemuan3_tia.databinding.DialogAddFacilityBinding
import com.example.pertemuan3_tia.databinding.FragmentFacilityBinding
import com.example.pertemuan3_tia.utils.ImageUtils
import com.example.pertemuan3_tia.utils.SessionManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch
import java.io.File

class FacilityFragment : Fragment() {

    private var _binding: FragmentFacilityBinding? = null
    private val binding get() = _binding!!

    private lateinit var facilityAdapter: FacilityAdapter
    private var allFacilities: List<FacilityModel> = FacilityDataProvider.defaultFacilities
    private var searchQuery: String = ""

    private var pendingPhotoPath: String? = null
    private var activeDialogBinding: DialogAddFacilityBinding? = null

    private val facilityImagePicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                val savedPath = ImageUtils.copyUriToInternalJpg(
                    requireContext(),
                    uri,
                    prefix = "facility"
                )
                pendingPhotoPath = savedPath
                activeDialogBinding?.let { dlg ->
                    if (savedPath != null) {
                        dlg.btnPickFacilityPhoto.text = "Foto Dipilih ✓"
                        dlg.imgAddFacilityPreview.visibility = View.VISIBLE
                        Glide.with(requireContext())
                            .load(File(savedPath))
                            .centerCrop()
                            .into(dlg.imgAddFacilityPreview)
                    }
                }
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFacilityBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val session = SessionManager(requireContext())
        binding.fabAddFacility.visibility = if (session.isAdmin()) View.VISIBLE else View.GONE

        facilityAdapter = FacilityAdapter(allFacilities) { facility ->
            openDetail(facility)
        }
        binding.rvFacilities.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = facilityAdapter
        }

        binding.edtSearchFacility.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchQuery = s?.toString()?.trim().orEmpty()
                filterList()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })

        binding.fabAddFacility.setOnClickListener {
            showAddFacilityDialog()
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                ReportRepository.allFacilities(requireContext()).collect { dbEntities ->
                    val customModels = dbEntities.map { FacilityDataProvider.toModel(it) }
                    allFacilities = customModels + FacilityDataProvider.defaultFacilities
                    filterList()
                }
            }
        }
    }

    private fun filterList() {
        val filtered = if (searchQuery.isEmpty()) {
            allFacilities
        } else {
            allFacilities.filter {
                it.name.contains(searchQuery, ignoreCase = true) ||
                    it.category.contains(searchQuery, ignoreCase = true) ||
                    it.location.contains(searchQuery, ignoreCase = true)
            }
        }
        facilityAdapter.updateData(filtered)
    }

    private fun showAddFacilityDialog() {
        val dlgBinding = DialogAddFacilityBinding.inflate(layoutInflater)
        activeDialogBinding = dlgBinding
        pendingPhotoPath = null

        val categories = listOf(
            "Taman",
            "Perpustakaan",
            "Kesehatan",
            "Transportasi",
            "Olahraga",
            "Tempat Ibadah",
            "Fasilitas Umum"
        )
        dlgBinding.spinnerAddCategory.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )

        dlgBinding.btnPickFacilityPhoto.setOnClickListener {
            facilityImagePicker.launch("image/*")
        }

        val dialog = MaterialAlertDialogBuilder(requireContext())
            .setTitle("Tambah Fasilitas Publik")
            .setView(dlgBinding.root)
            .setNegativeButton("Batal") { _, _ ->
                activeDialogBinding = null
            }
            .setPositiveButton("Simpan", null)
            .setOnDismissListener {
                activeDialogBinding = null
            }
            .create()

        dialog.setOnShowListener {
            val positiveButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE)
            positiveButton.setOnClickListener {
                val name = dlgBinding.edtAddFacilityName.text?.toString()?.trim().orEmpty()
                val category = dlgBinding.spinnerAddCategory.selectedItem.toString()
                val location = dlgBinding.edtAddLocation.text?.toString()?.trim().orEmpty()
                val hours = dlgBinding.edtAddHours.text?.toString()?.trim()
                    .takeUnless { it.isNullOrBlank() } ?: "08.00 - 17.00 WIB"
                val desc = dlgBinding.edtAddDescription.text?.toString()?.trim()
                    .takeUnless { it.isNullOrBlank() } ?: "Fasilitas umum Kota Pekanbaru."

                var hasError = false
                if (name.isBlank()) {
                    dlgBinding.edtAddFacilityName.error = "Nama fasilitas wajib diisi"
                    dlgBinding.edtAddFacilityName.requestFocus()
                    hasError = true
                } else {
                    dlgBinding.edtAddFacilityName.error = null
                }

                if (location.isBlank()) {
                    dlgBinding.edtAddLocation.error = "Lokasi fasilitas wajib diisi"
                    if (!hasError) {
                        dlgBinding.edtAddLocation.requestFocus()
                    }
                    hasError = true
                } else {
                    dlgBinding.edtAddLocation.error = null
                }

                if (hasError) {
                    Toast.makeText(
                        requireContext(),
                        "Nama dan lokasi fasilitas wajib diisi.",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                val entity = FacilityEntity(
                    name = name,
                    category = category,
                    location = location,
                    operationalHours = hours,
                    status = "Aktif",
                    description = desc,
                    imageUri = pendingPhotoPath
                )
                val appContext = requireContext().applicationContext
                viewLifecycleOwner.lifecycleScope.launch {
                    ReportRepository.addFacility(appContext, entity)
                    if (!isAdded) return@launch
                    Toast.makeText(
                        requireContext(),
                        "Fasilitas '$name' berhasil ditambahkan.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                dialog.dismiss()
            }
        }

        dialog.show()
    }

    private fun openDetail(facility: FacilityModel) {
        val intent = Intent(requireContext(), DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_NAME, facility.name)
            putExtra(DetailActivity.EXTRA_CATEGORY, facility.category)
            putExtra(DetailActivity.EXTRA_LOCATION, facility.location)
            putExtra(DetailActivity.EXTRA_HOURS, facility.operationalHours)
            putExtra(DetailActivity.EXTRA_STATUS, facility.status)
            putExtra(DetailActivity.EXTRA_DESCRIPTION, facility.description)
            putExtra(DetailActivity.EXTRA_IMAGE_RES, facility.imageRes)
            putExtra(DetailActivity.EXTRA_IMAGE_URI, facility.imageUri)
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        activeDialogBinding = null
        _binding = null
    }
}
