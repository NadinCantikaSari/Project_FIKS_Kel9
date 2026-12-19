package com.example.pertemuan3_tia.data.repository

import android.content.Context
import com.example.pertemuan3_tia.data.dao.FacilityDao
import com.example.pertemuan3_tia.data.dao.ReportDao
import com.example.pertemuan3_tia.data.database.ReportDatabase
import com.example.pertemuan3_tia.data.entity.FacilityEntity
import com.example.pertemuan3_tia.data.entity.ReportEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.json.JSONArray

object ReportRepository {

    private const val PREF = "reports_pref"
    private const val KEY = "reports"
    private const val KEY_MIGRATED = "room_migration_done"
    private val migrationMutex = Mutex()

    private fun reportDao(context: Context): ReportDao {
        return ReportDatabase.getDatabase(context).reportDao()
    }

    private fun facilityDao(context: Context): FacilityDao {
        return ReportDatabase.getDatabase(context).facilityDao()
    }

    suspend fun initialize(context: Context) {
        val appContext = context.applicationContext
        migrationMutex.withLock {
            val pref = appContext.getSharedPreferences(PREF, Context.MODE_PRIVATE)

            if (!pref.getBoolean(KEY_MIGRATED, false)) {
                val oldReports = mutableListOf<ReportEntity>()
                try {
                    val rawJson = pref.getString(KEY, "[]").orEmpty().ifBlank { "[]" }
                    val array = JSONArray(rawJson)
                    for (i in 0 until array.length()) {
                        val item = array.getJSONObject(i)

                        oldReports.add(
                            ReportEntity(
                                type = item.optString("type"),
                                description = item.optString("description"),
                                location = item.optString("location"),
                                date = item.optString("date"),
                                status = item.optString("status", "Diproses")
                            )
                        )
                    }
                } catch (_: Exception) {
                    // Abaikan data JSON lama yang tidak valid agar migrasi tetap aman
                }

                if (oldReports.isNotEmpty()) {
                    reportDao(appContext).insertReports(oldReports)
                }

                pref.edit()
                    .putBoolean(KEY_MIGRATED, true)
                    .apply()
            }
        }
    }

    suspend fun add(context: Context, report: ReportEntity) {
        initialize(context)
        reportDao(context).insertReport(report)
    }

    suspend fun update(context: Context, report: ReportEntity) {
        reportDao(context).updateReport(report)
    }

    suspend fun delete(context: Context, report: ReportEntity) {
        reportDao(context).deleteReport(report)
    }

    fun all(context: Context): Flow<List<ReportEntity>> {
        return reportDao(context).getAllReports()
    }

    fun count(context: Context): Flow<Int> {
        return reportDao(context).getReportCount()
    }

    fun allFacilities(context: Context): Flow<List<FacilityEntity>> {
        return facilityDao(context).getAllFacilities()
    }

    suspend fun addFacility(context: Context, facility: FacilityEntity) {
        facilityDao(context).insertFacility(facility)
    }

    suspend fun updateFacility(context: Context, facility: FacilityEntity) {
        facilityDao(context).updateFacility(facility)
    }

    suspend fun deleteFacility(context: Context, facility: FacilityEntity) {
        facilityDao(context).deleteFacility(facility)
    }
}
