package com.example.pertemuan3_tia.ui.report

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pertemuan3_tia.adapter.ReportHistoryAdapter
import com.example.pertemuan3_tia.data.entity.ReportEntity
import com.example.pertemuan3_tia.data.repository.ReportRepository
import com.example.pertemuan3_tia.databinding.FragmentHistoryBinding
import com.example.pertemuan3_tia.utils.SessionManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private lateinit var historyAdapter: ReportHistoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val session = SessionManager(requireContext())
        val isAdmin = session.isAdmin()

        binding.txtHistorySubtitle.text = if (isAdmin) {
            "Mode Pengelola (ADMIN): Tindak lanjuti status laporan warga."
        } else {
            "Pantau status laporan fasilitas yang pernah dikirim."
        }

        historyAdapter = ReportHistoryAdapter(
            items = emptyList(),
            isAdmin = isAdmin,
            onEditClick = { report -> showEditReportDialog(report) },
            onDeleteClick = { report -> showDeleteConfirmDialog(report) },
            onAdminActionClick = { report -> showAdminActionDialog(report) }
        )

        binding.rvHistory.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = historyAdapter
        }

        viewLifecycleOwner.lifecycleScope.launch {
            ReportRepository.initialize(requireContext())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                ReportRepository.all(requireContext()).collect { reports ->
                    historyAdapter.updateData(reports)
                    binding.txtEmptyHistory.visibility =
                        if (reports.isEmpty()) View.VISIBLE else View.GONE
                }
            }
        }
    }

    private fun showEditReportDialog(report: ReportEntity) {
        val ctx = requireContext()
        val container = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 24, 48, 8)
        }

        val edtDesc = EditText(ctx).apply {
            hint = "Deskripsi masalah"
            setText(report.description)
        }
        val edtLoc = EditText(ctx).apply {
            hint = "Lokasi fasilitas"
            setText(report.location)
        }
        container.addView(edtDesc)
        container.addView(edtLoc)

        val dialog = MaterialAlertDialogBuilder(ctx)
            .setTitle("Edit Laporan")
            .setView(container)
            .setNegativeButton("Batal", null)
            .setPositiveButton("Simpan", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val newDesc = edtDesc.text.toString().trim()
                val newLoc = edtLoc.text.toString().trim()

                var hasError = false
                if (newDesc.isBlank()) {
                    edtDesc.error = "Deskripsi tidak boleh kosong"
                    edtDesc.requestFocus()
                    hasError = true
                } else {
                    edtDesc.error = null
                }

                if (newLoc.isBlank()) {
                    edtLoc.error = "Lokasi tidak boleh kosong"
                    if (!hasError) {
                        edtLoc.requestFocus()
                    }
                    hasError = true
                } else {
                    edtLoc.error = null
                }

                if (hasError) {
                    return@setOnClickListener
                }

                val updated = report.copy(description = newDesc, location = newLoc)
                val appContext = ctx.applicationContext
                viewLifecycleOwner.lifecycleScope.launch {
                    ReportRepository.update(appContext, updated)
                    if (!isAdded) return@launch
                    Toast.makeText(requireContext(), "Laporan diperbarui.", Toast.LENGTH_SHORT).show()
                }
                dialog.dismiss()
            }
        }

        dialog.show()
    }

    private fun showDeleteConfirmDialog(report: ReportEntity) {
        val ctx = requireContext()
        MaterialAlertDialogBuilder(ctx)
            .setTitle("Hapus Laporan")
            .setMessage("Yakin ingin menghapus laporan '${report.type}' di ${report.location}?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                val appContext = ctx.applicationContext
                viewLifecycleOwner.lifecycleScope.launch {
                    ReportRepository.delete(appContext, report)
                    if (!isAdded) return@launch
                    Toast.makeText(requireContext(), "Laporan dihapus.", Toast.LENGTH_SHORT).show()
                }
            }
            .show()
    }

    private fun showAdminActionDialog(report: ReportEntity) {
        val ctx = requireContext()
        val container = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 24, 48, 8)
        }

        val statuses = listOf("Diproses", "Sedang Diperbaiki", "Selesai", "Ditolak")
        val label = TextView(ctx).apply { text = "Ubah Status Laporan:" }
        val spinner = Spinner(ctx).apply {
            adapter = ArrayAdapter(ctx, android.R.layout.simple_spinner_dropdown_item, statuses)
            val idx = statuses.indexOf(report.status)
            if (idx >= 0) setSelection(idx)
        }
        val edtReply = EditText(ctx).apply {
            hint = "Tulis tanggapan resmi Admin..."
            setText(report.adminReply.orEmpty())
            minLines = 2
        }

        container.addView(label)
        container.addView(spinner)
        container.addView(edtReply)

        MaterialAlertDialogBuilder(ctx)
            .setTitle("Tindak Lanjut Laporan")
            .setView(container)
            .setNegativeButton("Batal", null)
            .setPositiveButton("Simpan") { _, _ ->
                val newStatus = spinner.selectedItem.toString()
                val reply = edtReply.text.toString().trim()
                val updated = report.copy(
                    status = newStatus,
                    adminReply = reply.ifBlank { null }
                )
                val appContext = ctx.applicationContext
                viewLifecycleOwner.lifecycleScope.launch {
                    ReportRepository.update(appContext, updated)
                    if (!isAdded) return@launch
                    Toast.makeText(requireContext(), "Status diperbarui ke '$newStatus'.", Toast.LENGTH_SHORT).show()
                }
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
