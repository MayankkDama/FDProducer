package com.fd.producer.onboarding.data.di

import com.fd.producer.onboarding.data.repository.AuthRepositoryImpl
import com.fd.producer.onboarding.domain.repository.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Dagger Hilt module providing repository bindings for the onboarding feature.
 * Binds repository implementations to their interfaces as singletons.
 */
@Module
@InstallIn(SingletonComponent::class)
internal abstract class OnboardingDataModule {

    /**
     * Binds [AuthRepositoryImpl] to [AuthRepository] interface.
     * Singleton to ensure consistent authentication state across the app.
     */
    @Singleton
    @Binds
    internal abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl,
    ): AuthRepository
}
