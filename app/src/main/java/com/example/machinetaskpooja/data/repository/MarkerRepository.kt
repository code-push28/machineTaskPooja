package com.example.machinetaskpooja.data.repository

import com.example.machinetaskpooja.data.local.MarkerDao
import com.example.machinetaskpooja.data.local.MarkerEntity

class MarkerRepository(private val dao: MarkerDao) {

    val markers = dao.getAllMarkers()

    suspend fun addMarker(marker: MarkerEntity) {
        dao.insert(marker)
    }

    suspend fun deleteMarker(marker: MarkerEntity) {
        dao.delete(marker)
    }
}