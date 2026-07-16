package com.fd.producer.common.data.di

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import javax.inject.Singleton

/**
 * Retrofit module providing API clients.
 *
 * The default placeholder hosts keep the base template compilable until a product app wires in
 * its own backend endpoints through BuildConfig or project-specific DI.
 */
@Module
@InstallIn(SingletonComponent::class)
internal object RetrofitModule {

    private const val BASE_URL = "https://api.example.com/"
    private const val AUTH_BASE_URL = "https://auth.example.com/"

    @Singleton
    @Provides
    internal fun provideMoshiConverterFactory(): Converter.Factory =
        MoshiConverterFactory.create(
            Moshi.Builder()
                .add(KotlinJsonAdapterFactory())
                .build(),
        )

    @Singleton
    @Provides
    @ApiRetrofit
    internal fun provideRetrofit(
        okHttpClient: OkHttpClient,
        jsonConverterFactory: Converter.Factory,
    ): Retrofit = Retrofit.Builder()
        .addConverterFactory(ScalarsConverterFactory.create())
        .addConverterFactory(jsonConverterFactory)
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .build()

    @Singleton
    @Provides
    @AuthRetrofit
    internal fun provideAuthRetrofit(
        okHttpClient: OkHttpClient,
        jsonConverterFactory: Converter.Factory,
    ): Retrofit = Retrofit.Builder()
        .addConverterFactory(ScalarsConverterFactory.create())
        .addConverterFactory(jsonConverterFactory)
        .baseUrl(AUTH_BASE_URL)
        .client(okHttpClient)
        .build()
}
