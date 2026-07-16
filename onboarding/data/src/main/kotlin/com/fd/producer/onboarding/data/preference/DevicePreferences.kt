package com.fd.producer.onboarding.data.preference

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.firstOrNull
import java.util.UUID

/**
 * Stable device UUID persisted across app restarts (required for ScoularLogin / Register).
 */
interface DevicePreferences {
    suspend fun getOrCreateDeviceId(): String
}

private val Context.deviceDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "device_preferences",
)

internal class DevicePreferencesImpl(
    private val context: Context,
) : DevicePreferences {

    override suspend fun getOrCreateDeviceId(): String {
        val existing = context.deviceDataStore.data.firstOrNull()
            ?.get(DEVICE_ID_KEY)
            ?.takeIf { it.isNotBlank() }

        if (existing != null) return existing

        val generated = UUID.randomUUID().toString()
        context.deviceDataStore.edit { preferences ->
            preferences[DEVICE_ID_KEY] = generated
        }
        return generated
    }

    private companion object {
        val DEVICE_ID_KEY = stringPreferencesKey("device_id")
    }
}
