package com.example.pertemuan3_tia.ui.fasilitasonline

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pertemuan3_tia.data.model.FasilitasPublik
import com.example.pertemuan3_tia.databinding.ItemFasilitasOnlineBinding

class FasilitasOnlineAdapter(
    private var items: List<FasilitasPublik> = emptyList(),
    private val onEdit: (FasilitasPublik) -> Unit,
    private val onDelete: (FasilitasPublik) -> Unit
) : RecyclerView.Adapter<FasilitasOnlineAdapter.FasilitasViewHolder>() {

    inner class FasilitasViewHolder(private val binding: ItemFasilitasOnlineBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FasilitasPublik) {
            binding.tvNamaFasilitas.text = item.namaFasilitas
            binding.tvKategori.text = item.kategori
            binding.tvLokasi.text = item.lokasi

            binding.btnEdit.setOnClickListener { onEdit(item) }
            binding.btnDelete.setOnClickListener { onDelete(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FasilitasViewHolder {
        val binding = ItemFasilitasOnlineBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FasilitasViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FasilitasViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateFasilitas(newList: List<FasilitasPublik>) {
        items = newList
        notifyDataSetChanged()
    }
}
