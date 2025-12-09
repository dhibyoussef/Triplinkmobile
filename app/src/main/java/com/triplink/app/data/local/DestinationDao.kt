package com.triplink.app.data.local

import androidx.room.*
import com.triplink.app.data.model.Destination

@Dao
interface DestinationDao {
    @Query("SELECT * FROM destinations")
    suspend fun getAllDestinations(): List<Destination>

    @Query("SELECT * FROM destinations WHERE id = :id")
    suspend fun getDestinationById(id: Int): Destination?

    @Query("SELECT * FROM destinations WHERE wishlisted = 1")
    suspend fun getWishlistedDestinations(): List<Destination>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDestination(destination: Destination)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllDestinations(destinations: List<Destination>)

    @Update
    suspend fun updateDestination(destination: Destination)

    @Query("DELETE FROM destinations")
    suspend fun deleteAllDestinations()

    @Query("DELETE FROM destinations WHERE id = :id")
    suspend fun deleteDestination(id: Int)
}