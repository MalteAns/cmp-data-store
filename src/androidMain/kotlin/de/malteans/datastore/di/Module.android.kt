package de.malteans.datastore.di

import de.malteans.datastore.DataStoreConfig
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual val dataStorePlatformModule: Module
    get() = module {
        single<DataStoreConfig> { DataStoreConfig(androidContext()) }
    }