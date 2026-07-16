package com.fd.producer.onboarding.data.di

import android.content.Context
import com.fd.producer.onboarding.data.preference.DevicePreferences
import com.fd.producer.onboarding.data.preference.DevicePreferencesImpl
import com.fd.producer.onboarding.data.preference.SessionPreferences
import com.fd.producer.onboarding.data.preference.SessionPreferencesImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object OnboardingPreferenceModule {

    @Singleton
    @Provides
    internal fun provideSessionPreferences(
        @ApplicationContext context: Context,
    ): SessionPreferences = SessionPreferencesImpl(context)

    @Singleton
    @Provides
    internal fun provideDevicePreferences(
        @ApplicationContext context: Context,
    ): DevicePreferences = DevicePreferencesImpl(context)
}
