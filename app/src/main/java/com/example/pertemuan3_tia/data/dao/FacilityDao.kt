package com.example.pertemuan3_tia.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.pertemuan3_tia.data.entity.FacilityEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FacilityDao {

    @Insert
    suspend fun insertFacility(facility: FacilityEntity)

    @Update
    suspend fun updateFacility(facility: FacilityEntity)

    @Delete
    suspend fun deleteFacility(facility: FacilityEntity)

    @Query("SELECT * FROM facilities ORDER BY id DESC")
    fun getAllFacilities(): Flow<List<FacilityEntity>>
}
