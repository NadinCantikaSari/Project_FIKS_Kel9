package com.example.pertemuan3_tia.data.model

import com.example.pertemuan3_tia.R

data class FacilityModel(
    val id: Int,
    val name: String,
    val category: String,
    val location: String,
    val operationalHours: String,
    val status: String,
    val description: String,
    val imageRes: Int = R.drawable.logo_smart_facility,
    val imageUri: String? = null
)
