package de.malteans.datastore.domain

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

interface PreferenceDataStore {
    fun <T> get(key: Preferences.Key<T>): T?
    fun <T> get(key: Preferences.Key<T>, default: T): T
    fun <T> getFlow(key: Preferences.Key<T>): Flow<T?>
    fun <T> getFlow(key: Preferences.Key<T>, default: T): Flow<T>
    suspend fun <T> set(key: Preferences.Key<T>, value: T): Result<Unit>
    suspend fun <T> remove(key: Preferences.Key<T>): Result<Unit>
}