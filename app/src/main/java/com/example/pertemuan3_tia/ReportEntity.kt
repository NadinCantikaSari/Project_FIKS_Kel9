package com.example.pertemuan3_tia

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reports")
data class ReportEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val type: String,
    val description: String,
    val location: String,
    val date: String,
    val status: String,
    val photoUri: String? = null
)
