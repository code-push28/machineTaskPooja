package com.example.machinetaskpooja.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MarkerDao {

    @Insert
    suspend fun insert(marker: MarkerEntity)

    @Delete
    suspend fun delete(marker: MarkerEntity)

    @Query("SELECT * FROM markers")
    fun getAllMarkers(): Flow<List<MarkerEntity>>
}