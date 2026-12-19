package com.example.pertemuan3_tia.ui.facility

import android.content.Intent
import android.os.Bundle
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
import com.example.pertemuan3_tia.databinding.FragmentFacilityListBinding
import kotlinx.coroutines.launch

class FacilityListFragment : Fragment() {

    private var _binding: FragmentFacilityListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFacilityListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = FacilityAdapter(FacilityDataProvider.defaultFacilities) { selectedItem ->
            openDetail(selectedItem)
        }
        binding.rvFacilityTabList.apply {
            layoutManager = LinearLayoutManager(requireContext())
            this.adapter = adapter
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                ReportRepository.allFacilities(requireContext()).collect { dbEntities ->
                    val customModels = dbEntities.map { FacilityDataProvider.toModel(it) }
                    adapter.updateData(customModels + FacilityDataProvider.defaultFacilities)
                }
            }
        }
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
