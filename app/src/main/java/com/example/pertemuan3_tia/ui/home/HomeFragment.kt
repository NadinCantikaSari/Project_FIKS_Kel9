package com.example.pertemuan3_tia.ui.home

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pertemuan3_tia.adapter.FacilityAdapter
import com.example.pertemuan3_tia.data.model.FacilityDataProvider
import com.example.pertemuan3_tia.data.model.FacilityModel
import com.example.pertemuan3_tia.data.repository.ReportRepository
import com.example.pertemuan3_tia.databinding.FragmentHomeBinding
import com.example.pertemuan3_tia.ui.facility.DetailActivity
import com.example.pertemuan3_tia.ui.facility.FacilityTabsActivity
import com.example.pertemuan3_tia.utils.SessionManager
import com.google.android.material.chip.Chip
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var recommendationAdapter: FacilityAdapter
    private var allFacilities: List<FacilityModel> = FacilityDataProvider.defaultFacilities
    private var selectedCategory: String = "Semua"
    private var searchQuery: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val session = SessionManager(requireContext())
        binding.txtGreeting.text = "Halo, ${session.getUserName()}!"
        binding.txtSummaryFacilityCount.text = "${allFacilities.size} Fasilitas"

        recommendationAdapter = FacilityAdapter(allFacilities) { facility ->
            openDetail(facility)
        }
        binding.rvRecommendations.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = recommendationAdapter
        }

        viewLifecycleOwner.lifecycleScope.launch {
            ReportRepository.initialize(requireContext())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    ReportRepository.count(requireContext()).collect { count ->
                        binding.txtSummaryReportCount.text = "$count Laporan"
                    }
                }
                launch {
                    ReportRepository.allFacilities(requireContext()).collect { dbEntities ->
                        val customModels = dbEntities.map { FacilityDataProvider.toModel(it) }
                        allFacilities = customModels + FacilityDataProvider.defaultFacilities
                        binding.txtSummaryFacilityCount.text = "${allFacilities.size} Fasilitas"
                        applyFilters()
                    }
                }
            }
        }

        binding.btnTentang.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Tentang Aplikasi")
                .setMessage("Smart Public Facility membantu masyarakat menemukan fasilitas umum dan menyampaikan laporan kondisi fasilitas di Kota Pekanbaru.")
                .setPositiveButton("Tutup", null)
                .show()
        }

        binding.cardMenuTaman.setOnClickListener { openFacilities("Taman") }
        binding.cardMenuPerpustakaan.setOnClickListener { openFacilities("Perpustakaan") }
        binding.cardMenuKesehatan.setOnClickListener { openFacilities("Kesehatan") }
        binding.cardMenuTransportasi.setOnClickListener { openFacilities("Transportasi") }
        binding.cardMenuOlahraga.setOnClickListener { openFacilities("Olahraga") }
        binding.cardMenuUmum.setOnClickListener { openFacilities("Fasilitas Umum") }

        binding.btnLihatSemuaFasilitas.setOnClickListener {
            startActivity(Intent(requireContext(), FacilityTabsActivity::class.java))
        }

        binding.chipGroupCategory.setOnCheckedStateChangeListener { group, checkedIds ->
            val checkedChip = checkedIds.firstOrNull()?.let { group.findViewById<Chip>(it) }
            selectedCategory = checkedChip?.text?.toString() ?: "Semua"
            applyFilters()
        }

        binding.edtSearchHome.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchQuery = s?.toString()?.trim().orEmpty()
                applyFilters()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })
    }

    private fun applyFilters() {
        val byCategory = if (selectedCategory.equals("Semua", ignoreCase = true)) {
            allFacilities
        } else {
            allFacilities.filter { it.category.equals(selectedCategory, ignoreCase = true) }
        }
        val filtered = if (searchQuery.isEmpty()) {
            byCategory
        } else {
            byCategory.filter {
                it.name.contains(searchQuery, ignoreCase = true) ||
                    it.category.contains(searchQuery, ignoreCase = true) ||
                    it.location.contains(searchQuery, ignoreCase = true)
            }
        }
        recommendationAdapter.updateData(filtered)
        binding.txtEmptyHome.visibility = if (filtered.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun openFacilities(category: String) {
        val matched = allFacilities.firstOrNull { it.category.equals(category, ignoreCase = true) }
            ?: allFacilities.first()
        openDetail(matched)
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
        _binding = null
    }
}
