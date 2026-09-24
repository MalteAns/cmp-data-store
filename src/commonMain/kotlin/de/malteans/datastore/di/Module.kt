package de.malteans.datastore.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import de.malteans.datastore.createDataStore
import de.malteans.datastore.data.DefaultPreferenceDataStore
import de.malteans.datastore.domain.PreferenceDataStore
import org.koin.core.module.Module
import org.koin.dsl.module

expect val dataStorePlatformModule: Module

val dataStoreSharedModule = module {
    single<DataStore<Preferences>> { createDataStore(get()) }

    single<PreferenceDataStore> { DefaultPreferenceDataStore(get()) }
}