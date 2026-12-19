package com.example.pertemuan3_tia.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.pertemuan3_tia.data.model.FacilityModel
import com.example.pertemuan3_tia.databinding.ItemFacilityBinding
import java.io.File

class FacilityAdapter(
    private var items: List<FacilityModel>,
    private val onItemClick: (FacilityModel) -> Unit
) : RecyclerView.Adapter<FacilityAdapter.FacilityViewHolder>() {

    inner class FacilityViewHolder(private val binding: ItemFacilityBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FacilityModel) {
            binding.txtCategoryBadge.text = item.category
            binding.txtStatusBadge.text = "• ${item.status}"
            binding.txtFacilityName.text = item.name
            binding.txtFacilityLocation.text = item.location
            binding.txtFacilityHours.text = "Jam: ${item.operationalHours}"

            val photoFile = item.imageUri?.let { File(it) }
            if (photoFile != null && photoFile.exists()) {
                Glide.with(binding.imgFacility.context)
                    .load(photoFile)
                    .placeholder(item.imageRes)
                    .centerCrop()
                    .into(binding.imgFacility)
            } else {
                binding.imgFacility.setImageResource(item.imageRes)
            }

            binding.root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FacilityViewHolder {
        val binding = ItemFacilityBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FacilityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FacilityViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<FacilityModel>) {
        items = newItems
        notifyDataSetChanged()
    }
}
