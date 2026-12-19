package com.example.pertemuan3_tia.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reports")
data class ReportEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val facilityName: String = "",
    val type: String,
    val description: String,
    val location: String,
    val date: String,
    val status: String = "Diproses",
    val photoUri: String? = null,
    val reporterName: String = "Warga",
    val adminReply: String? = null
)
