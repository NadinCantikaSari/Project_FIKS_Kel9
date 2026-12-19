package com.example.pertemuan3_tia.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "facilities")
data class FacilityEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val category: String,
    val location: String,
    val operationalHours: String,
    val status: String = "Aktif",
    val description: String,
    val imageUri: String? = null
)
