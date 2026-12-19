package com.example.pertemuan3_tia.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.pertemuan3_tia.data.dao.FacilityDao
import com.example.pertemuan3_tia.data.dao.ReportDao
import com.example.pertemuan3_tia.data.entity.FacilityEntity
import com.example.pertemuan3_tia.data.entity.ReportEntity

@Database(
    entities = [ReportEntity::class, FacilityEntity::class],
    version = 2,
    exportSchema = false
)
abstract class ReportDatabase : RoomDatabase() {

    abstract fun reportDao(): ReportDao
    abstract fun facilityDao(): FacilityDao

    companion object {
        @Volatile
        private var INSTANCE: ReportDatabase? = null

        fun getDatabase(context: Context): ReportDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ReportDatabase::class.java,
                    "facility_report_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
