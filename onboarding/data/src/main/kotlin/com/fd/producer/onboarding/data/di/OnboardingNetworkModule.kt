package com.fd.producer.onboarding.data.di

import com.fd.producer.common.data.di.ApiRetrofit
import com.fd.producer.onboarding.data.services.AuthApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object OnboardingNetworkModule {

    @Provides
    @Singleton
    internal fun provideAuthApiService(
        @ApiRetrofit retrofit: Retrofit,
    ): AuthApiService = retrofit.create(AuthApiService::class.java)
}
