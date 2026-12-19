package com.example.pertemuan3_tia.data.model

import com.google.gson.annotations.SerializedName

data class FasilitasPublik(
    val id: Long,
    @SerializedName("nama_fasilitas")
    val namaFasilitas: String,
    val kategori: String,
    val lokasi: String,
    @SerializedName("created_at")
    val createdAt: String? = null
)
