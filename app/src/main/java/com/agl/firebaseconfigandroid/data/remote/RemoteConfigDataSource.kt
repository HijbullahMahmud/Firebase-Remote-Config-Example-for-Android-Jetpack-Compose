package com.agl.firebaseconfigandroid.data.remote

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class RemoteConfigDataSource(private val remoteConfig: FirebaseRemoteConfig) {

    suspend fun fetchAndActivate(): Boolean = suspendCancellableCoroutine { continuation ->
        remoteConfig.setConfigSettingsAsync(
            FirebaseRemoteConfigSettings.Builder()
                .setMinimumFetchIntervalInSeconds(1800).build() // 30 Min
        ).addOnSuccessListener {
            remoteConfig.fetchAndActivate()
                .addOnSuccessListener { wasUpdated -> continuation.resume(wasUpdated) }
                .addOnFailureListener { exception -> continuation.resumeWithException(exception) }
        }
            .addOnFailureListener { exception -> continuation.resumeWithException(exception) }

    }

    fun getString(key: String): String? = remoteConfig.getString(key).ifEmpty { null }
}