package com.fd.producer.onboarding.data.preference

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.firstOrNull

/**
 * Persists auth session data for the farmer app.
 * Encryption can be layered later; fields match the login guide.
 */
interface SessionPreferences {

    suspend fun saveSession(
        accessToken: String,
        phoneNumber: String,
        refreshToken: String = "",
        customerId: String = "",
        expiresIn: String = "",
        firstName: String = "",
        lastName: String = "",
    )

    suspend fun getAccessToken(): String?

    suspend fun getRefreshToken(): String?

    suspend fun getPhoneNumber(): String?

    suspend fun getCustomerId(): String?

    suspend fun getExpiresIn(): String?

    suspend fun getFirstName(): String?

    suspend fun getLastName(): String?

    suspend fun saveDeploymentUrl(url: String)

    suspend fun getDeploymentUrl(): String?

    suspend fun hasSession(): Boolean

    suspend fun clearSession()
}

private val Context.sessionDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "session_preferences",
)

internal class SessionPreferencesImpl(
    private val context: Context,
) : SessionPreferences {

    override suspend fun saveSession(
        accessToken: String,
        phoneNumber: String,
        refreshToken: String,
        customerId: String,
        expiresIn: String,
        firstName: String,
        lastName: String,
    ) {
        context.sessionDataStore.edit { preferences ->
            preferences[ACCESS_TOKEN_KEY] = accessToken
            preferences[PHONE_NUMBER_KEY] = phoneNumber
            preferences[REFRESH_TOKEN_KEY] = refreshToken
            preferences[CUSTOMER_ID_KEY] = customerId
            preferences[EXPIRES_IN_KEY] = expiresIn
            preferences[FIRST_NAME_KEY] = firstName
            preferences[LAST_NAME_KEY] = lastName
        }
    }

    override suspend fun getAccessToken(): String? =
        readString(ACCESS_TOKEN_KEY)

    override suspend fun getRefreshToken(): String? =
        readString(REFRESH_TOKEN_KEY)

    override suspend fun getPhoneNumber(): String? =
        readString(PHONE_NUMBER_KEY)

    override suspend fun getCustomerId(): String? =
        readString(CUSTOMER_ID_KEY)

    override suspend fun getExpiresIn(): String? =
        readString(EXPIRES_IN_KEY)

    override suspend fun getFirstName(): String? =
        readString(FIRST_NAME_KEY)

    override suspend fun getLastName(): String? =
        readString(LAST_NAME_KEY)

    override suspend fun saveDeploymentUrl(url: String) {
        context.sessionDataStore.edit { preferences ->
            preferences[DEPLOYMENT_URL_KEY] = url
        }
    }

    override suspend fun getDeploymentUrl(): String? =
        readString(DEPLOYMENT_URL_KEY)

    override suspend fun hasSession(): Boolean = getAccessToken() != null

    override suspend fun clearSession() {
        context.sessionDataStore.edit { preferences ->
            preferences.remove(ACCESS_TOKEN_KEY)
            preferences.remove(REFRESH_TOKEN_KEY)
            preferences.remove(PHONE_NUMBER_KEY)
            preferences.remove(CUSTOMER_ID_KEY)
            preferences.remove(EXPIRES_IN_KEY)
            preferences.remove(FIRST_NAME_KEY)
            preferences.remove(LAST_NAME_KEY)
            // Keep deployment URL across logout.
        }
    }

    private suspend fun readString(key: Preferences.Key<String>): String? {
        val preferences = context.sessionDataStore.data.firstOrNull()
        return preferences?.get(key)?.takeIf { it.isNotBlank() }
    }

    private companion object {
        val ACCESS_TOKEN_KEY = stringPreferencesKey("access_token")
        val REFRESH_TOKEN_KEY = stringPreferencesKey("refresh_token")
        val PHONE_NUMBER_KEY = stringPreferencesKey("phone_number")
        val CUSTOMER_ID_KEY = stringPreferencesKey("customer_id")
        val EXPIRES_IN_KEY = stringPreferencesKey("expires_in")
        val FIRST_NAME_KEY = stringPreferencesKey("first_name")
        val LAST_NAME_KEY = stringPreferencesKey("last_name")
        val DEPLOYMENT_URL_KEY = stringPreferencesKey("deployment_url")
    }
}
