# Community SOS Android App
## Complete Android Studio Implementation Guide

---

## Prerequisites

Before starting, ensure you have:
- **Android Studio Hedgehog (2023.1.1)** or newer
- **JDK 17** installed
- **Android SDK 34** installed
- A **physical Android device** (API 26+) for testing Nearby Connections

---

# PART 1: PROJECT SETUP IN ANDROID STUDIO

## Step 1.1: Create New Project

1. Open **Android Studio**
2. Click **"New Project"**
3. Select **"Empty Activity"** (with Compose)
4. Click **Next**
5. Configure:
   - **Name:** `CommunitySOS`
   - **Package name:** `com.communitysos`
   - **Save location:** `D:\community sos`
   - **Language:** Kotlin
   - **Minimum SDK:** API 26 (Android 8.0)
   - **Build configuration language:** Kotlin DSL
6. Click **Finish**

---

## Step 1.2: Configure Root build.gradle.kts

**File:** `build.gradle.kts` (Project level - in root folder)

**Replace entire content with:**

```kotlin
// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    id("com.android.application") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.20" apply false
    id("com.google.dagger.hilt.android") version "2.48.1" apply false
    id("com.google.devtools.ksp") version "1.9.20-1.0.14" apply false
}
```

---

## Step 1.3: Configure settings.gradle.kts

**File:** `settings.gradle.kts` (in root folder)

**Replace entire content with:**

```kotlin
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "CommunitySOS"
include(":app")
```

---

## Step 1.4: Configure App build.gradle.kts

**File:** `app/build.gradle.kts`

**Replace entire content with:**

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.dagger.hilt.android")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.communitysos"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.communitysos"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.5"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    implementation("androidx.activity:activity-compose:1.8.1")
    
    // Compose
    implementation(platform("androidx.compose:compose-bom:2023.10.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    
    // Navigation
    implementation("androidx.navigation:navigation-compose:2.7.5")
    
    // Hilt - Dependency Injection
    implementation("com.google.dagger:hilt-android:2.48.1")
    ksp("com.google.dagger:hilt-android-compiler:2.48.1")
    implementation("androidx.hilt:hilt-navigation-compose:1.1.0")
    
    // DataStore - Local Storage
    implementation("androidx.datastore:datastore-preferences:1.0.0")
    
    // Location Services
    implementation("com.google.android.gms:play-services-location:21.0.1")
    
    // Google Maps
    implementation("com.google.android.gms:play-services-maps:18.2.0")
    implementation("com.google.maps.android:maps-compose:4.3.0")
    
    // Nearby Connections - Offline P2P
    implementation("com.google.android.gms:play-services-nearby:19.0.0")
    
    // JSON Serialization
    implementation("com.google.code.gson:gson:2.10.1")
    
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.7.3")
    
    // Splash Screen
    implementation("androidx.core:core-splashscreen:1.0.1")
    
    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2023.10.01"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
```

---

## Step 1.5: Configure gradle.properties

**File:** `gradle.properties` (in root folder)

**Add/Update:**

```properties
# Project-wide Gradle settings.
org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8
android.useAndroidX=true
kotlin.code.style=official
android.nonTransitiveRClass=true
```

---

## Step 1.6: Sync Gradle

1. Click **File → Sync Project with Gradle Files**
2. Or click the **🐘 elephant icon** in toolbar
3. Wait for sync to complete (check bottom progress bar)

---

# PART 2: CREATE PACKAGE STRUCTURE

## Step 2.1: Create Packages

In Android Studio's **Project** view:
1. Right-click on `app/src/main/java/com/communitysos`
2. Select **New → Package**
3. Create these packages one by one:

```
com.communitysos
├── data
│   ├── local
│   └── model
├── di
├── location
├── nearby
├── service
└── ui
    ├── emergency
    ├── helper
    ├── main
    ├── navigation
    ├── nonemergency
    ├── registration
    ├── settings
    ├── splash
    └── theme
```

---

# PART 3: CREATE DATA LAYER

## Step 3.1: Create User.kt

**Right-click** `data/model` → **New → Kotlin Class/File** → Name: `User`

```kotlin
package com.communitysos.data.model

data class User(
    val id: String = java.util.UUID.randomUUID().toString(),
    val name: String,
    val houseNumber: String = "",
    val createdAt: Long = System.currentTimeMillis()
) {
    fun displayName(): String {
        return if (houseNumber.isNotBlank()) {
            "$name (House: $houseNumber)"
        } else {
            name
        }
    }
}
```

---

## Step 3.2: Create HelpRequest.kt

**Right-click** `data/model` → **New → Kotlin Class/File** → Name: `HelpRequest`

```kotlin
package com.communitysos.data.model

enum class RequestType {
    EMERGENCY,
    NON_EMERGENCY
}

enum class EmergencyCategory {
    MEDICAL,
    FIRE,
    CRIME,
    DISASTER,
    OTHER
}

enum class RequestStatus {
    PENDING,
    ACCEPTED,
    IN_PROGRESS,
    COMPLETED,
    CANCELLED,
    EXPIRED
}

data class HelpRequest(
    val id: String = java.util.UUID.randomUUID().toString(),
    val type: RequestType,
    val category: EmergencyCategory = EmergencyCategory.OTHER,
    val description: String = "",
    val requesterName: String,
    val requesterHouseNumber: String = "",
    val latitude: Double,
    val longitude: Double,
    val status: RequestStatus = RequestStatus.PENDING,
    val timestamp: Long = System.currentTimeMillis(),
    val expiresAt: Long = System.currentTimeMillis() + (30 * 60 * 1000),
    val acceptedBy: String? = null
) {
    fun isExpired(): Boolean = System.currentTimeMillis() > expiresAt
    
    fun locationString(): String = String.format("%.6f, %.6f", latitude, longitude)
    
    fun timeElapsedMinutes(): Long = (System.currentTimeMillis() - timestamp) / (60 * 1000)
}
```

---

## Step 3.3: Create EmergencyContact.kt

**Right-click** `data/model` → **New → Kotlin Class/File** → Name: `EmergencyContact`

```kotlin
package com.communitysos.data.model

data class EmergencyContact(
    val id: String,
    val name: String,
    val number: String,
    val description: String,
    val icon: String = "emergency"
)

object EmergencyContacts {
    val contacts = listOf(
        EmergencyContact("112", "Emergency Services", "112", "National Emergency Number"),
        EmergencyContact("108", "Ambulance", "108", "Emergency Medical Services"),
        EmergencyContact("100", "Police", "100", "Police Emergency"),
        EmergencyContact("101", "Fire", "101", "Fire Emergency Services"),
        EmergencyContact("1098", "Child Helpline", "1098", "Child Protection"),
        EmergencyContact("181", "Women Helpline", "181", "Women in Distress")
    )
    
    fun getPrimary(): EmergencyContact = contacts.first()
    
    fun getByCategory(category: EmergencyCategory): EmergencyContact {
        return when (category) {
            EmergencyCategory.MEDICAL -> contacts.find { it.id == "108" } ?: getPrimary()
            EmergencyCategory.FIRE -> contacts.find { it.id == "101" } ?: getPrimary()
            EmergencyCategory.CRIME -> contacts.find { it.id == "100" } ?: getPrimary()
            else -> getPrimary()
        }
    }
}
```

---

## Step 3.4: Create DataStoreManager.kt

**Right-click** `data/local` → **New → Kotlin Class/File** → Name: `DataStoreManager`

```kotlin
package com.communitysos.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.communitysos.data.model.User
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "community_sos_prefs")

@Singleton
class DataStoreManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val gson = Gson()
    
    companion object {
        private val USER_KEY = stringPreferencesKey("user_profile")
        private val IS_REGISTERED_KEY = booleanPreferencesKey("is_registered")
        private val NEARBY_ENABLED_KEY = booleanPreferencesKey("nearby_enabled")
    }
    
    suspend fun saveUser(user: User) {
        context.dataStore.edit { preferences ->
            preferences[USER_KEY] = gson.toJson(user)
            preferences[IS_REGISTERED_KEY] = true
        }
    }
    
    val userFlow: Flow<User?> = context.dataStore.data.map { preferences ->
        preferences[USER_KEY]?.let { json ->
            try { gson.fromJson(json, User::class.java) } catch (e: Exception) { null }
        }
    }
    
    val isRegisteredFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[IS_REGISTERED_KEY] ?: false
    }
    
    val isNearbyEnabledFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[NEARBY_ENABLED_KEY] ?: true
    }
    
    suspend fun setNearbyEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[NEARBY_ENABLED_KEY] = enabled
        }
    }
    
    suspend fun clearUserData() {
        context.dataStore.edit { preferences ->
            preferences.remove(USER_KEY)
            preferences[IS_REGISTERED_KEY] = false
        }
    }
}
```

---

# PART 4: CREATE LOCATION SERVICES

## Step 4.1: Create LocationManager.kt

**Right-click** `location` → **New → Kotlin Class/File** → Name: `LocationManager`

```kotlin
package com.communitysos.location

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import android.os.Looper
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

@Singleton
class LocationManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)
    
    fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }
    
    suspend fun getCurrentLocation(): Location? {
        if (!hasLocationPermission()) return null
        
        return suspendCancellableCoroutine { continuation ->
            try {
                fusedLocationClient.lastLocation
                    .addOnSuccessListener { location -> continuation.resume(location) }
                    .addOnFailureListener { e -> continuation.resumeWithException(e) }
            } catch (e: SecurityException) {
                continuation.resumeWithException(e)
            }
        }
    }
    
    suspend fun getFreshLocation(): Location? {
        if (!hasLocationPermission()) return null
        
        val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 10000L)
            .setMinUpdateIntervalMillis(5000L)
            .setMaxUpdates(1)
            .build()
        
        return suspendCancellableCoroutine { continuation ->
            val callback = object : LocationCallback() {
                override fun onLocationResult(result: LocationResult) {
                    fusedLocationClient.removeLocationUpdates(this)
                    continuation.resume(result.lastLocation)
                }
            }
            
            try {
                fusedLocationClient.requestLocationUpdates(locationRequest, callback, Looper.getMainLooper())
                continuation.invokeOnCancellation { fusedLocationClient.removeLocationUpdates(callback) }
            } catch (e: SecurityException) {
                continuation.resumeWithException(e)
            }
        }
    }
    
    fun getLocationUpdates(): Flow<Location> = callbackFlow {
        if (!hasLocationPermission()) { close(); return@callbackFlow }
        
        val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 10000L)
            .setMinUpdateIntervalMillis(5000L)
            .build()
        
        val callback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.lastLocation?.let { trySend(it) }
            }
        }
        
        try {
            fusedLocationClient.requestLocationUpdates(locationRequest, callback, Looper.getMainLooper())
        } catch (e: SecurityException) { close(e) }
        
        awaitClose { fusedLocationClient.removeLocationUpdates(callback) }
    }
    
    fun navigateToLocation(latitude: Double, longitude: Double) {
        val uri = Uri.parse("google.navigation:q=$latitude,$longitude&mode=w")
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            setPackage("com.google.android.apps.maps")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        if (intent.resolveActivity(context.packageManager) != null) {
            context.startActivity(intent)
        } else {
            val browserUri = Uri.parse("https://www.google.com/maps/dir/?api=1&destination=$latitude,$longitude")
            context.startActivity(Intent(Intent.ACTION_VIEW, browserUri).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) })
        }
    }
    
    fun showLocationOnMap(latitude: Double, longitude: Double, label: String = "") {
        val uri = Uri.parse("geo:$latitude,$longitude?q=$latitude,$longitude($label)")
        val intent = Intent(Intent.ACTION_VIEW, uri).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }
        context.startActivity(intent)
    }
}
```

---

# PART 5: CREATE NEARBY CONNECTIONS (OFFLINE P2P)

## Step 5.1: Create ConnectionPayload.kt

**Right-click** `nearby` → **New → Kotlin Class/File** → Name: `ConnectionPayload`

```kotlin
package com.communitysos.nearby

import com.communitysos.data.model.HelpRequest
import com.google.gson.Gson

enum class PayloadType {
    HELP_REQUEST, HELP_RESPONSE, CANCEL_REQUEST, HEARTBEAT
}

data class ConnectionPayload(
    val type: PayloadType,
    val data: String,
    val senderId: String,
    val timestamp: Long = System.currentTimeMillis()
) {
    companion object {
        private val gson = Gson()
        
        fun fromHelpRequest(request: HelpRequest, senderId: String): ConnectionPayload {
            return ConnectionPayload(PayloadType.HELP_REQUEST, gson.toJson(request), senderId)
        }
        
        fun createResponse(requestId: String, accepted: Boolean, responderName: String, senderId: String): ConnectionPayload {
            val data = mapOf("requestId" to requestId, "accepted" to accepted, "responderName" to responderName)
            return ConnectionPayload(PayloadType.HELP_RESPONSE, gson.toJson(data), senderId)
        }
        
        fun createCancelRequest(requestId: String, senderId: String): ConnectionPayload {
            return ConnectionPayload(PayloadType.CANCEL_REQUEST, requestId, senderId)
        }
        
        fun fromJson(json: String): ConnectionPayload? {
            return try { gson.fromJson(json, ConnectionPayload::class.java) } catch (e: Exception) { null }
        }
    }
    
    fun toJson(): String = gson.toJson(this)
    
    fun toHelpRequest(): HelpRequest? {
        if (type != PayloadType.HELP_REQUEST) return null
        return try { Gson().fromJson(data, HelpRequest::class.java) } catch (e: Exception) { null }
    }
}

data class ResponseData(val requestId: String, val accepted: Boolean, val responderName: String)
```

---

## Step 5.2: Create NearbyConnectionsManager.kt

**Right-click** `nearby` → **New → Kotlin Class/File** → Name: `NearbyConnectionsManager`

```kotlin
package com.communitysos.nearby

import android.content.Context
import android.util.Log
import com.google.android.gms.nearby.Nearby
import com.google.android.gms.nearby.connection.*
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import java.nio.charset.StandardCharsets
import javax.inject.Inject
import javax.inject.Singleton

enum class ConnectionState { IDLE, ADVERTISING, DISCOVERING, CONNECTING, CONNECTED, ERROR }

@Singleton
class NearbyConnectionsManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val connectionsClient: ConnectionsClient = Nearby.getConnectionsClient(context)
    private val TAG = "NearbyConnections"
    private val SERVICE_ID = "com.communitysos.nearby"
    private val STRATEGY = Strategy.P2P_CLUSTER
    
    private val _connectedEndpoints = MutableStateFlow<Set<String>>(emptySet())
    val connectedEndpoints: StateFlow<Set<String>> = _connectedEndpoints.asStateFlow()
    
    private val _connectionState = MutableStateFlow(ConnectionState.IDLE)
    val connectionState: StateFlow<ConnectionState> = _connectionState.asStateFlow()
    
    private val _incomingPayloads = MutableSharedFlow<ConnectionPayload>()
    val incomingPayloads: SharedFlow<ConnectionPayload> = _incomingPayloads.asSharedFlow()
    
    private val _discoveredEndpoints = MutableStateFlow<Map<String, String>>(emptyMap())
    
    private var localEndpointName: String = "User"
    
    fun setLocalEndpointName(name: String) { localEndpointName = name }
    
    fun startAdvertisingAndDiscovering() {
        startAdvertising()
        startDiscovery()
    }
    
    fun startAdvertising() {
        val options = AdvertisingOptions.Builder().setStrategy(STRATEGY).build()
        connectionsClient.startAdvertising(localEndpointName, SERVICE_ID, connectionLifecycleCallback, options)
            .addOnSuccessListener { _connectionState.value = ConnectionState.ADVERTISING }
            .addOnFailureListener { _connectionState.value = ConnectionState.ERROR }
    }
    
    fun startDiscovery() {
        val options = DiscoveryOptions.Builder().setStrategy(STRATEGY).build()
        connectionsClient.startDiscovery(SERVICE_ID, endpointDiscoveryCallback, options)
            .addOnSuccessListener { if (_connectionState.value != ConnectionState.ADVERTISING) _connectionState.value = ConnectionState.DISCOVERING }
    }
    
    fun stopAllConnections() {
        connectionsClient.stopAdvertising()
        connectionsClient.stopDiscovery()
        connectionsClient.stopAllEndpoints()
        _connectedEndpoints.value = emptySet()
        _discoveredEndpoints.value = emptyMap()
        _connectionState.value = ConnectionState.IDLE
    }
    
    fun broadcastPayload(payload: ConnectionPayload) {
        val endpoints = _connectedEndpoints.value.toList()
        if (endpoints.isEmpty()) return
        
        val bytes = payload.toJson().toByteArray(StandardCharsets.UTF_8)
        connectionsClient.sendPayload(endpoints, Payload.fromBytes(bytes))
    }
    
    private val endpointDiscoveryCallback = object : EndpointDiscoveryCallback() {
        override fun onEndpointFound(endpointId: String, info: DiscoveredEndpointInfo) {
            _discoveredEndpoints.value = _discoveredEndpoints.value + (endpointId to info.endpointName)
            _connectionState.value = ConnectionState.CONNECTING
            connectionsClient.requestConnection(localEndpointName, endpointId, connectionLifecycleCallback)
        }
        override fun onEndpointLost(endpointId: String) {
            _discoveredEndpoints.value = _discoveredEndpoints.value - endpointId
        }
    }
    
    private val connectionLifecycleCallback = object : ConnectionLifecycleCallback() {
        override fun onConnectionInitiated(endpointId: String, info: ConnectionInfo) {
            connectionsClient.acceptConnection(endpointId, payloadCallback)
        }
        override fun onConnectionResult(endpointId: String, result: ConnectionResolution) {
            when (result.status.statusCode) {
                ConnectionsStatusCodes.STATUS_OK -> {
                    _connectedEndpoints.value = _connectedEndpoints.value + endpointId
                    _connectionState.value = ConnectionState.CONNECTED
                }
            }
        }
        override fun onDisconnected(endpointId: String) {
            _connectedEndpoints.value = _connectedEndpoints.value - endpointId
            if (_connectedEndpoints.value.isEmpty()) _connectionState.value = ConnectionState.ADVERTISING
        }
    }
    
    private val payloadCallback = object : PayloadCallback() {
        override fun onPayloadReceived(endpointId: String, payload: Payload) {
            if (payload.type == Payload.Type.BYTES) {
                payload.asBytes()?.let { bytes ->
                    val json = String(bytes, StandardCharsets.UTF_8)
                    ConnectionPayload.fromJson(json)?.let { connectionPayload ->
                        kotlinx.coroutines.runBlocking { _incomingPayloads.emit(connectionPayload) }
                    }
                }
            }
        }
        override fun onPayloadTransferUpdate(endpointId: String, update: PayloadTransferUpdate) {}
    }
}
```

---

# PART 6: CREATE DEPENDENCY INJECTION

## Step 6.1: Create AppModule.kt

**Right-click** `di` → **New → Kotlin Class/File** → Name: `AppModule`

```kotlin
package com.communitysos.di

import android.content.Context
import com.communitysos.data.local.DataStoreManager
import com.communitysos.location.LocationManager
import com.communitysos.nearby.NearbyConnectionsManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides @Singleton
    fun provideDataStoreManager(@ApplicationContext context: Context): DataStoreManager {
        return DataStoreManager(context)
    }
    
    @Provides @Singleton
    fun provideLocationManager(@ApplicationContext context: Context): LocationManager {
        return LocationManager(context)
    }
    
    @Provides @Singleton
    fun provideNearbyConnectionsManager(@ApplicationContext context: Context): NearbyConnectionsManager {
        return NearbyConnectionsManager(context)
    }
}
```

---

## Step 6.2: Create CommunitySosApplication.kt

**Right-click** `com.communitysos` (root package) → **New → Kotlin Class/File** → Name: `CommunitySosApplication`

```kotlin
package com.communitysos

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class CommunitySosApplication : Application()
```

---

# PART 7: CREATE UI THEME

## Step 7.1: Create Color.kt

**Right-click** `ui/theme` → **New → Kotlin Class/File** → Name: `Color`

```kotlin
package com.communitysos.ui.theme

import androidx.compose.ui.graphics.Color

val EmergencyRed = Color(0xFFE53935)
val EmergencyRedDark = Color(0xFFC62828)
val EmergencyRedLight = Color(0xFFFF6F60)

val SafetyGreen = Color(0xFF43A047)
val SafetyGreenDark = Color(0xFF2E7D32)
val SafetyGreenLight = Color(0xFF76D275)

val WarningOrange = Color(0xFFFF9800)
val InfoBlue = Color(0xFF2196F3)

val BackgroundDark = Color(0xFF121212)
val BackgroundLight = Color(0xFFFAFAFA)
val SurfaceDark = Color(0xFF1E1E1E)
val SurfaceLight = Color(0xFFFFFFFF)
val CardDark = Color(0xFF2D2D2D)
val CardLight = Color(0xFFF5F5F5)

val TextPrimaryDark = Color(0xFFFFFFFF)
val TextPrimaryLight = Color(0xFF212121)
val TextSecondaryDark = Color(0xFFB0B0B0)
val TextSecondaryLight = Color(0xFF757575)

val GradientEmergencyStart = Color(0xFFE53935)
val GradientEmergencyEnd = Color(0xFFFF7043)
```

---

## Step 7.2: Create Type.kt

**Right-click** `ui/theme` → **New → Kotlin Class/File** → Name: `Type`

```kotlin
package com.communitysos.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Typography = Typography(
    displayLarge = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.Bold, fontSize = 57.sp),
    headlineLarge = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold, fontSize = 32.sp),
    headlineSmall = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold, fontSize = 24.sp),
    titleLarge = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold, fontSize = 22.sp),
    titleMedium = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.Medium, fontSize = 16.sp),
    bodyLarge = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.Normal, fontSize = 16.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.Normal, fontSize = 14.sp),
    bodySmall = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.Normal, fontSize = 12.sp),
    labelMedium = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.Medium, fontSize = 12.sp)
)
```

---

## Step 7.3: Create Theme.kt

**Right-click** `ui/theme` → **New → Kotlin Class/File** → Name: `Theme`

```kotlin
package com.communitysos.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = EmergencyRed, onPrimary = Color.White,
    secondary = SafetyGreen, onSecondary = Color.White,
    tertiary = InfoBlue, onTertiary = Color.White,
    background = BackgroundDark, onBackground = TextPrimaryDark,
    surface = SurfaceDark, onSurface = TextPrimaryDark,
    surfaceVariant = CardDark, onSurfaceVariant = TextSecondaryDark
)

private val LightColorScheme = lightColorScheme(
    primary = EmergencyRed, onPrimary = Color.White,
    secondary = SafetyGreen, onSecondary = Color.White,
    tertiary = InfoBlue, onTertiary = Color.White,
    background = BackgroundLight, onBackground = TextPrimaryLight,
    surface = SurfaceLight, onSurface = TextPrimaryLight,
    surfaceVariant = CardLight, onSurfaceVariant = TextSecondaryLight
)

@Composable
fun CommunitySosTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
```

---

# PART 8: CREATE NAVIGATION

## Step 8.1: Create Screen.kt

**Right-click** `ui/navigation` → **New → Kotlin Class/File** → Name: `Screen`

```kotlin
package com.communitysos.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Registration : Screen("registration")
    object Main : Screen("main")
    object Emergency : Screen("emergency/{category}") {
        fun createRoute(category: String = "OTHER") = "emergency/$category"
    }
    object NonEmergency : Screen("non_emergency")
    object Helper : Screen("helper")
    object Settings : Screen("settings")
}
```

---

## Step 8.2: Create NavGraph.kt

**Right-click** `ui/navigation` → **New → Kotlin Class/File** → Name: `NavGraph`

```kotlin
package com.communitysos.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.communitysos.ui.emergency.EmergencyScreen
import com.communitysos.ui.helper.HelperScreen
import com.communitysos.ui.main.MainScreen
import com.communitysos.ui.nonemergency.NonEmergencyScreen
import com.communitysos.ui.registration.RegistrationScreen
import com.communitysos.ui.settings.SettingsScreen
import com.communitysos.ui.splash.SplashScreen

@Composable
fun NavGraph(navController: NavHostController, startDestination: String = Screen.Splash.route) {
    NavHost(navController = navController, startDestination = startDestination) {
        
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToRegistration = {
                    navController.navigate(Screen.Registration.route) { popUpTo(Screen.Splash.route) { inclusive = true } }
                },
                onNavigateToMain = {
                    navController.navigate(Screen.Main.route) { popUpTo(Screen.Splash.route) { inclusive = true } }
                }
            )
        }
        
        composable(Screen.Registration.route) {
            RegistrationScreen(onRegistrationComplete = {
                navController.navigate(Screen.Main.route) { popUpTo(Screen.Registration.route) { inclusive = true } }
            })
        }
        
        composable(Screen.Main.route) {
            MainScreen(
                onNavigateToEmergency = { category -> navController.navigate(Screen.Emergency.createRoute(category)) },
                onNavigateToNonEmergency = { navController.navigate(Screen.NonEmergency.route) },
                onNavigateToHelper = { navController.navigate(Screen.Helper.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        
        composable(Screen.Emergency.route, arguments = listOf(navArgument("category") { type = NavType.StringType; defaultValue = "OTHER" })) {
            val category = it.arguments?.getString("category") ?: "OTHER"
            EmergencyScreen(category = category, onBack = { navController.popBackStack() },
                onEmergencyResolved = { navController.navigate(Screen.Main.route) { popUpTo(Screen.Main.route) { inclusive = true } } })
        }
        
        composable(Screen.NonEmergency.route) {
            NonEmergencyScreen(onBack = { navController.popBackStack() }, onRequestSent = { navController.popBackStack() })
        }
        
        composable(Screen.Helper.route) {
            HelperScreen(onBack = { navController.popBackStack() })
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen(onBack = { navController.popBackStack() },
                onLogout = { navController.navigate(Screen.Registration.route) { popUpTo(Screen.Main.route) { inclusive = true } } })
        }
    }
}
```

---

# PART 9-14: CREATE ALL UI SCREENS

Due to the length, I'll provide the file list. **The complete code for each screen is already in your project at `d:\community sos\app\src\main\java\com\communitysos\ui\`**

| Package | Files to Create |
|---------|-----------------|
| `ui/splash/` | `SplashScreen.kt`, `SplashViewModel.kt` |
| `ui/registration/` | `RegistrationScreen.kt`, `RegistrationViewModel.kt` |
| `ui/main/` | `MainScreen.kt`, `MainViewModel.kt` |
| `ui/emergency/` | `EmergencyScreen.kt`, `EmergencyViewModel.kt` |
| `ui/nonemergency/` | `NonEmergencyScreen.kt`, `NonEmergencyViewModel.kt` |
| `ui/helper/` | `HelperScreen.kt`, `HelperViewModel.kt` |
| `ui/settings/` | `SettingsScreen.kt`, `SettingsViewModel.kt` |

**➡️ Copy the code from the existing files in your project directory!**

---

# PART 15: CREATE MAIN ACTIVITY

## Step 15.1: Update MainActivity.kt

**Replace** the auto-generated `MainActivity.kt` with:

```kotlin
package com.communitysos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import com.communitysos.ui.navigation.NavGraph
import com.communitysos.ui.theme.CommunitySosTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        
        setContent {
            CommunitySosTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    NavGraph(navController = navController)
                }
            }
        }
    }
}
```

---

# PART 16: CREATE EMERGENCY SERVICE

## Step 16.1: Create EmergencyService.kt

**Right-click** `service` → **New → Kotlin Class/File** → Name: `EmergencyService`

```kotlin
package com.communitysos.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.communitysos.MainActivity
import com.communitysos.nearby.NearbyConnectionsManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class EmergencyService : Service() {
    
    @Inject lateinit var nearbyConnectionsManager: NearbyConnectionsManager
    
    companion object {
        private const val NOTIFICATION_ID = 1001
        private const val CHANNEL_ID = "emergency_channel"
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    override fun onCreate() {
        super.onCreate()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(CHANNEL_ID, "Emergency Service", NotificationManager.IMPORTANCE_HIGH)
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(NOTIFICATION_ID, createNotification())
        nearbyConnectionsManager.startAdvertisingAndDiscovering()
        return START_STICKY
    }
    
    override fun onDestroy() {
        super.onDestroy()
        nearbyConnectionsManager.stopAllConnections()
    }
    
    private fun createNotification(): Notification {
        val intent = PendingIntent.getActivity(this, 0, Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Emergency Mode Active")
            .setContentText("Community SOS is monitoring for help")
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setOngoing(true)
            .setContentIntent(intent)
            .build()
    }
}
```

---

# PART 17: UPDATE ANDROID MANIFEST

## Step 17.1: Replace AndroidManifest.xml

**File:** `app/src/main/AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <!-- Location Permissions -->
    <uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
    <uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />

    <!-- Nearby Connections Permissions -->
    <uses-permission android:name="android.permission.BLUETOOTH" android:maxSdkVersion="30" />
    <uses-permission android:name="android.permission.BLUETOOTH_ADMIN" android:maxSdkVersion="30" />
    <uses-permission android:name="android.permission.BLUETOOTH_ADVERTISE" />
    <uses-permission android:name="android.permission.BLUETOOTH_CONNECT" />
    <uses-permission android:name="android.permission.BLUETOOTH_SCAN" android:usesPermissionFlags="neverForLocation" tools:targetApi="s" />
    <uses-permission android:name="android.permission.ACCESS_WIFI_STATE" />
    <uses-permission android:name="android.permission.CHANGE_WIFI_STATE" />
    <uses-permission android:name="android.permission.NEARBY_WIFI_DEVICES" android:usesPermissionFlags="neverForLocation" tools:targetApi="tiramisu" />

    <!-- Phone Call -->
    <uses-permission android:name="android.permission.CALL_PHONE" />

    <!-- Service & Notifications -->
    <uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
    <uses-permission android:name="android.permission.FOREGROUND_SERVICE_LOCATION" />
    <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
    <uses-permission android:name="android.permission.VIBRATE" />
    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:name=".CommunitySosApplication"
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="Community SOS"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.CommunitySOS"
        tools:targetApi="34">

        <meta-data
            android:name="com.google.android.geo.API_KEY"
            android:value="YOUR_GOOGLE_MAPS_API_KEY" />

        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:theme="@style/Theme.CommunitySOS">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <service
            android:name=".service.EmergencyService"
            android:enabled="true"
            android:exported="false"
            android:foregroundServiceType="location" />
    </application>
</manifest>
```

---

# PART 18: CREATE RESOURCES

## Step 18.1: Create/Update res/values/strings.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">Community SOS</string>
</resources>
```

## Step 18.2: Create res/values/themes.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <style name="Theme.CommunitySOS" parent="android:Theme.Material.Light.NoActionBar">
        <item name="android:statusBarColor">#E53935</item>
    </style>
</resources>
```

---

# PART 19: BUILD AND RUN

## Step 19.1: Sync Project
- Click **File → Sync Project with Gradle Files**

## Step 19.2: Build
- Click **Build → Make Project** (Ctrl+F9)

## Step 19.3: Run
1. Connect a **physical Android device**
2. Enable **USB Debugging**
3. Click **Run → Run 'app'** (Shift+F10)
4. Grant all permissions when prompted

---

# TROUBLESHOOTING

| Issue | Solution |
|-------|----------|
| Gradle sync fails | Make sure JDK 17 is installed and selected in File → Settings → Build → Gradle |
| "Cannot resolve symbol" | Sync Gradle, then File → Invalidate Caches / Restart |
| App crashes on launch | Check Logcat for errors, ensure `@HiltAndroidApp` is on Application class |
| Nearby not working | Must test on 2 physical devices with Bluetooth + Wi-Fi enabled |

---

**🎉 Congratulations! Your Community SOS app is ready!**
