package com.example.pertemuan3_tia

import android.content.Context
import kotlinx.coroutines.flow.Flow
import org.json.JSONArray

object ReportRepository {

    private const val PREF = "reports_pref"
    private const val KEY = "reports"
    private const val KEY_MIGRATED = "room_migration_done"

    private fun dao(context: Context): ReportDao {
        return ReportDatabase.getDatabase(context).reportDao()
    }

    // Memindahkan data lama dari SharedPreferences ke Room
    suspend fun initialize(context: Context) {
        val pref = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)

        if (!pref.getBoolean(KEY_MIGRATED, false)) {
            val array = JSONArray(pref.getString(KEY, "[]"))
            val oldReports = mutableListOf<ReportEntity>()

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

            if (oldReports.isNotEmpty()) {
                dao(context).insertReports(oldReports)
            }

            pref.edit()
                .putBoolean(KEY_MIGRATED, true)
                .apply()
        }
    }

    // Menambahkan laporan baru
    suspend fun add(context: Context, report: ReportEntity) {
        initialize(context)
        dao(context).insertReport(report)
    }

    // Mengambil semua laporan dari Room
    fun all(context: Context): Flow<List<ReportEntity>> {
        return dao(context).getAllReports()
    }
}
