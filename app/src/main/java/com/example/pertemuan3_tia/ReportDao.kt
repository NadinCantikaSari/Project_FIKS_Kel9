package com.example.pertemuan3_tia

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface ReportDao {

    // Menyimpan satu laporan
    @Insert
    suspend fun insertReport(report: ReportEntity)

    // Menyimpan beberapa laporan sekaligus
    @Insert
    suspend fun insertReports(reports: List<ReportEntity>)

    // Mengambil semua laporan berdasarkan ID terbaru
    @Query("SELECT * FROM reports ORDER BY id DESC")
    fun getAllReports(): Flow<List<ReportEntity>>

    // Mengambil laporan berdasarkan ID
    @Query("SELECT * FROM reports WHERE id = :reportId")
    suspend fun getReportById(reportId: Int): ReportEntity?

    // Menghapus laporan
    @Delete
    suspend fun deleteReport(report: ReportEntity)
}
