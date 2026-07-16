package com.fd.producer.onboarding.data.services

import com.fd.producer.onboarding.data.response.CustomerPropertiesResponse
import com.fd.producer.onboarding.data.response.LoginResponse
import com.fd.producer.onboarding.data.response.ValidateDeviceResponse
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * Farmer auth Retrofit contract (FDProducer / AppType=F).
 * String endpoints rely on ScalarsConverterFactory.
 */
@Suppress("LongParameterList")
interface AuthApiService {

    @GET("api/VersioningAPI/VersionURL")
    suspend fun getDeploymentUrl(
        @Query("AppVersion") version: String,
        @Query("AppType") appType: String,
        @Query("TargetPlatform") platform: String,
        @Query("Environment") environment: String,
        @Header("AppType") appTypeHeader: String,
        @Header("TargetPlatform") platformHeader: String,
    ): String

    @GET("api/Device/GenerateOTC")
    suspend fun generateOtc(
        @Query("PhoneNumber") phone: String,
        @Query("AppType") appType: String,
        @Header("CustomerAppVersion") version: String,
        @Header("AppType") appTypeHeader: String,
        @Header("TargetPlatform") platform: String,
    ): String

    @FormUrlEncoded
    @POST("api/ScoularLogin")
    suspend fun login(
        @Field("grant_type") grantType: String,
        @Field("client_id") clientId: String,
        @Field("client_secret") clientSecret: String,
        @Field("scope") scope: String,
        @Field("username") phone: String,
        @Field("password") otc: String,
        @Field("DeviceNumber") deviceId: String,
        @Field("FirebaseToken") fcmToken: String,
        @Header("CustomerAppVersion") version: String,
        @Header("AppType") appType: String,
        @Header("TargetPlatform") platform: String,
    ): LoginResponse

    @FormUrlEncoded
    @POST("api/ScoularLogin")
    suspend fun refreshToken(
        @Field("grant_type") grantType: String,
        @Field("refresh_token") refreshToken: String,
        @Header("CustomerAppVersion") version: String,
        @Header("AppType") appType: String,
        @Header("TargetPlatform") platform: String,
    ): LoginResponse

    /**
     * Query name uses documented `customerïd` spelling from legacy Xamarin constants.
     * Confirm with backend whether this is intentional.
     */
    @GET("api/Customer/GetCustomerProperties")
    suspend fun getCustomerProperties(
        @Query("customerïd") customerId: String,
        @Header("Authorization") authorization: String,
        @Header("CustomerAppVersion") version: String,
        @Header("AppType") appType: String,
        @Header("TargetPlatform") platform: String,
    ): CustomerPropertiesResponse

    @FormUrlEncoded
    @POST("api/Device/Register")
    suspend fun registerDevice(
        @Field("UserID") userId: String,
        @Field("FirebaseToken") fcmToken: String,
        @Field("DeviceNumber") deviceId: String,
        @Field("AppType") appType: String,
        @Field("DeviceAppVersion") appVersion: String,
        @Field("DeviceModel") deviceModel: String,
        @Field("DeviceOS") deviceOs: String,
        @Header("Authorization") authorization: String,
        @Header("CustomerAppVersion") version: String,
        @Header("AppType") appTypeHeader: String,
        @Header("TargetPlatform") platform: String,
    ): String

    @GET("api/Customer/ValidateDevice")
    suspend fun validateDevice(
        @Query("CustomerID") customerId: String,
        @Query("DeviceNumber") deviceId: String,
        @Header("Authorization") authorization: String,
        @Header("CustomerAppVersion") version: String,
        @Header("AppType") appType: String,
        @Header("TargetPlatform") platform: String,
    ): ValidateDeviceResponse

    @GET("Api/TandCAPI/IsTandCCurrent")
    suspend fun isTermsCurrent(
        @Query("UserID") userId: String,
        @Query("AppType") appType: String,
        @Query("CurrentVersion") currentVersion: String,
        @Header("Authorization") authorization: String,
        @Header("CustomerAppVersion") version: String,
        @Header("AppType") appTypeHeader: String,
        @Header("TargetPlatform") platform: String,
    ): String

    @GET("Api/TandCAPI/updateTandC")
    suspend fun updateTerms(
        @Query("UserID") userId: String,
        @Query("AppType") appType: String,
        @Query("TandCVerNbr") termsVersion: String,
        @Header("Authorization") authorization: String,
        @Header("CustomerAppVersion") version: String,
        @Header("AppType") appTypeHeader: String,
        @Header("TargetPlatform") platform: String,
    ): String

    @GET("api/Trucker/TruckerAndCustomerLogOut")
    suspend fun logout(
        @Query("UserID") userId: String,
        @Query("DeviceNumber") deviceId: String,
        @Query("AppType") appType: String,
        @Header("Authorization") authorization: String,
        @Header("CustomerAppVersion") version: String,
        @Header("AppType") appTypeHeader: String,
        @Header("TargetPlatform") platform: String,
    ): String
}
