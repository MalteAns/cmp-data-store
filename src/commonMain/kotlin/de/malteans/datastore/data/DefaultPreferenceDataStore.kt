package de.malteans.datastore.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import de.malteans.datastore.domain.PreferenceDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

class DefaultPreferenceDataStore(
    private val dataStore: DataStore<Preferences>
): PreferenceDataStore {
    override fun <T> get(key: Preferences.Key<T>): T? = runBlocking {
        dataStore.data.firstOrNull()?.get(key)
    }

    override fun <T> get(key: Preferences.Key<T>, default: T): T = runBlocking {
        dataStore.data.firstOrNull()?.get(key) ?: default
    }

    override fun <T> getFlow(key: Preferences.Key<T>): Flow<T?> {
        return dataStore.data.map { it[key] }
    }

    override fun <T> getFlow(key: Preferences.Key<T>, default: T): Flow<T> {
        return dataStore.data.map { it[key] ?: default }
    }

    override suspend fun <T> set(key: Preferences.Key<T>, value: T): Result<Unit> = runCatching {
        dataStore.edit { preferences ->
            preferences[key] = value
        }
    }

    override suspend fun <T> remove(key: Preferences.Key<T>): Result<Unit> =  runCatching {
        dataStore.edit { preferences ->
            preferences.remove(key)
        }
    }
}