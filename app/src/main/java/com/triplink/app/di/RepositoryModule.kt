package com.triplink.app.di

import com.triplink.app.data.repository.AdminRepository
import com.triplink.app.data.repository.AuthRepository
import com.triplink.app.data.repository.DestinationRepository
import com.triplink.app.data.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideAuthRepository(
        authRepository: AuthRepository
    ): AuthRepository = authRepository

    @Provides
    @Singleton
    fun provideDestinationRepository(
        destinationRepository: DestinationRepository
    ): DestinationRepository = destinationRepository

    @Provides
    @Singleton
    fun provideUserRepository(
        userRepository: UserRepository
    ): UserRepository = userRepository

    @Provides
    @Singleton
    fun provideAdminRepository(
        adminRepository: AdminRepository
    ): AdminRepository = adminRepository
}