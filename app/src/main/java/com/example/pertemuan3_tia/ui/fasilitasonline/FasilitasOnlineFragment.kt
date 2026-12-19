package com.example.pertemuan3_tia.ui.fasilitasonline

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.doOnAttach
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pertemuan3_tia.data.api.RetrofitClient
import com.example.pertemuan3_tia.data.model.FasilitasPublik
import com.example.pertemuan3_tia.databinding.FragmentFasilitasOnlineBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class FasilitasOnlineFragment : Fragment() {

    private var _binding: FragmentFasilitasOnlineBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: FasilitasOnlineAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFasilitasOnlineBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.doOnAttach { toolbarView ->
            val topInset = ViewCompat.getRootWindowInsets(toolbarView)
                ?.getInsets(WindowInsetsCompat.Type.systemBars())
                ?.top ?: 0
            toolbarView.setPadding(0, topInset, 0, 0)
        }
        binding.toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        adapter = FasilitasOnlineAdapter(
            onEdit = { item -> openForm(item) },
            onDelete = { item -> confirmDelete(item) }
        )

        binding.rvFasilitasOnline.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FasilitasOnlineFragment.adapter
        }

        binding.fabAddFasilitas.setOnClickListener {
            openForm()
        }
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) {
            loadFasilitas()
        }
    }

    private fun openForm(item: FasilitasPublik? = null) {
        val intent = Intent(requireContext(), FasilitasFormActivity::class.java)
        if (item != null) {
            intent.putExtra("id", item.id)
            intent.putExtra("nama_fasilitas", item.namaFasilitas)
            intent.putExtra("kategori", item.kategori)
            intent.putExtra("lokasi", item.lokasi)
        }
        startActivity(intent)
    }

    private fun loadFasilitas() {
        val currentBinding = _binding ?: return
        currentBinding.progressLoading.visibility = View.VISIBLE

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val list = RetrofitClient.service.getFasilitas(RetrofitClient.API_KEY)
                if (_binding == null || !isAdded) return@launch

                adapter.updateFasilitas(list)
                binding.tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (_binding == null || !isAdded) return@launch
                Toast.makeText(
                    requireContext(),
                    "Gagal memuat data fasilitas online: ${e.localizedMessage ?: "Periksa koneksi internet"}",
                    Toast.LENGTH_LONG
                ).show()
                if (adapter.itemCount == 0) {
                    binding.tvEmpty.visibility = View.VISIBLE
                }
            } finally {
                _binding?.progressLoading?.visibility = View.GONE
            }
        }
    }

    private fun confirmDelete(item: FasilitasPublik) {
        if (!isAdded) return
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Hapus Fasilitas")
            .setMessage("Yakin ingin menghapus '${item.namaFasilitas}'?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {
                    try {
                        val response = RetrofitClient.service.deleteFasilitas(
                            RetrofitClient.API_KEY,
                            "eq.${item.id}"
                        )
                        if (_binding == null || !isAdded) return@launch

                        if (response.isSuccessful) {
                            Toast.makeText(
                                requireContext(),
                                "Fasilitas '${item.namaFasilitas}' berhasil dihapus.",
                                Toast.LENGTH_SHORT
                            ).show()
                            loadFasilitas()
                        } else {
                            Toast.makeText(
                                requireContext(),
                                "Gagal menghapus fasilitas (HTTP ${response.code()}).",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        if (_binding == null || !isAdded) return@launch
                        Toast.makeText(
                            requireContext(),
                            "Gagal menghapus data: ${e.localizedMessage ?: "Periksa koneksi internet"}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.rvFasilitasOnline.adapter = null
        _binding = null
    }
}
