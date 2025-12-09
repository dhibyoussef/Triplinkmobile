package com.triplink.app.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.triplink.app.data.model.Destination
import com.triplink.app.data.model.User
import com.triplink.app.data.model.dao.DestinationDao
import com.triplink.app.data.model.dao.UserDao

@Database(entities = [User::class, Destination::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class TripLinkDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun destinationDao(): DestinationDao
}
