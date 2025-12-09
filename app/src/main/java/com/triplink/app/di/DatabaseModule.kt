package com.triplink.app.di

import android.content.Context
import androidx.room.Room
import com.triplink.app.data.db.TripLinkDatabase
import com.triplink.app.data.model.dao.DestinationDao
import com.triplink.app.data.model.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TripLinkDatabase {
        return Room.databaseBuilder(
            context,
            TripLinkDatabase::class.java,
            "triplink_database"
        ).build()
    }

    @Provides
    fun provideUserDao(database: TripLinkDatabase): UserDao {
        return database.userDao()
    }

    @Provides
    fun provideDestinationDao(database: TripLinkDatabase): DestinationDao {
        return database.destinationDao()
    }
}
