package com.example.pertemuan3_tia.adapter

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.pertemuan3_tia.R
import com.example.pertemuan3_tia.data.entity.ReportEntity
import com.example.pertemuan3_tia.databinding.ItemReportHistoryBinding
import java.io.File

class ReportHistoryAdapter(
    private var items: List<ReportEntity>,
    private val isAdmin: Boolean,
    private val onEditClick: (ReportEntity) -> Unit,
    private val onDeleteClick: (ReportEntity) -> Unit,
    private val onAdminActionClick: (ReportEntity) -> Unit
) : RecyclerView.Adapter<ReportHistoryAdapter.HistoryViewHolder>() {

    inner class HistoryViewHolder(private val binding: ItemReportHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ReportEntity) {
            binding.txtReportTitle.text = item.type
            binding.txtFacilityTag.text =
                if (item.facilityName.isNotBlank()) item.facilityName else "Fasilitas Publik"
            binding.txtReportMeta.text = "${item.date} • ${item.location}"
            binding.txtReportDescription.text = item.description
            binding.txtReportStatus.text = item.status

            // Color-coded status badge
            val (bgColor, textColor) = when (item.status) {
                "Selesai" -> Color.parseColor("#E8F5E9") to Color.parseColor("#2E7D32")
                "Sedang Diperbaiki" -> Color.parseColor("#FFF8E1") to Color.parseColor("#F57F17")
                "Ditolak" -> Color.parseColor("#FFEBEE") to Color.parseColor("#C62828")
                else -> Color.parseColor("#EBCFFF") to Color.parseColor("#7B16B8")
            }
            binding.txtReportStatus.backgroundTintList = ColorStateList.valueOf(bgColor)
            binding.txtReportStatus.setTextColor(textColor)

            // Photo thumbnail
            val photoPath = item.photoUri
            val photoFile = photoPath?.let { File(it) }
            if (photoFile != null && photoFile.exists()) {
                binding.cardReportPhoto.visibility = View.VISIBLE
                Glide.with(binding.imgReportPhoto.context)
                    .load(photoFile)
                    .placeholder(R.drawable.logo_smart_facility)
                    .centerCrop()
                    .into(binding.imgReportPhoto)
            } else if (!photoPath.isNullOrBlank() && photoPath.startsWith("content://")) {
                binding.cardReportPhoto.visibility = View.VISIBLE
                Glide.with(binding.imgReportPhoto.context)
                    .load(photoPath)
                    .placeholder(R.drawable.logo_smart_facility)
                    .centerCrop()
                    .into(binding.imgReportPhoto)
            } else {
                binding.cardReportPhoto.visibility = View.GONE
            }

            // Admin reply
            if (!item.adminReply.isNullOrBlank()) {
                binding.layoutAdminReply.visibility = View.VISIBLE
                binding.txtAdminReply.text = item.adminReply
            } else {
                binding.layoutAdminReply.visibility = View.GONE
            }

            // Role-based buttons
            if (isAdmin) {
                binding.btnAdminAction.visibility = View.VISIBLE
                binding.btnEditReport.visibility = View.GONE
                binding.btnDeleteReport.visibility = View.VISIBLE
            } else {
                binding.btnAdminAction.visibility = View.GONE
                binding.btnEditReport.visibility = View.VISIBLE
                binding.btnDeleteReport.visibility = View.VISIBLE
            }

            binding.btnEditReport.setOnClickListener { onEditClick(item) }
            binding.btnDeleteReport.setOnClickListener { onDeleteClick(item) }
            binding.btnAdminAction.setOnClickListener { onAdminActionClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemReportHistoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<ReportEntity>) {
        items = newItems
        notifyDataSetChanged()
    }
}
