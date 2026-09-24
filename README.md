CMP data store submodule, for simple persistent storage.

---

# Usage

## Dependencies
**libs.version.toml:**
```toml
[versions]
agp = "9.3.2"

kotlin = "2.4.10"
composeMultiplatform = "1.12.0"

koin = "4.2.2"

datastore = "1.2.1"


[libraries]
# Koin ----------------------------------------------------------------------------------------------------------------
koin-android = { module = "io.insert-koin:koin-android", version.ref = "koin" }
koin-core = { module = "io.insert-koin:koin-core", version.ref = "koin" }
koin-compose = { module = "io.insert-koin:koin-compose", version.ref = "koin" }
# Data Store ----------------------------------------------------------------------------------------------------------
datastore = { module = "androidx.datastore:datastore", version.ref = "datastore" }
datastore-preferences = { module = "androidx.datastore:datastore-preferences", version.ref = "datastore" }

[plugins]
# Basics
composeCompiler = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
# KMP/CMP
androidMultiplatformLibrary = { id = "com.android.kotlin.multiplatform.library", version.ref = "agp" }
composeMultiplatform = { id = "org.jetbrains.compose", version.ref = "composeMultiplatform" }
kotlinMultiplatform = { id = "org.jetbrains.kotlin.multiplatform", version.ref = "kotlin" }
```

## Dependency Injection
**initKoin.kt**
```kotlin
fun initKoin(vararg modules: Module, config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            // sharedModule, platformModule,
            dataStoreSharedModule, dataStorePlatformModule,
            *modules
        )
    }
}
```
This function needs to be called once at the start of the application for each platform:
**Android:** _needs `libs.koin.android` dependency_
```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        initKoin {
            androidContext(this@MainActivity)
        }

        setContent {
            App()
        }
    }
}
```
**iOS:**
```kotlin
fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }
```
**JVM/Desktop:**
```kotlin
fun main() = application {
    initKoin()

    Window(
        onCloseRequest = ::exitApplication,
        title = "YOUR_APP_NAME",
    ) {
        App()
    }
}
```
