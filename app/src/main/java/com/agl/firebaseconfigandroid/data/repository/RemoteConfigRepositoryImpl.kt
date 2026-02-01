package com.agl.firebaseconfigandroid.data.repository

import com.agl.firebaseconfigandroid.data.remote.RemoteConfigDataSource
import com.agl.firebaseconfigandroid.domain.repository.RemoteConfigRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RemoteConfigRepositoryImpl @Inject constructor(
    private val dataSource: RemoteConfigDataSource
) : RemoteConfigRepository {

    override suspend fun fetchAndActivate(): Boolean {
        return dataSource.fetchAndActivate();
    }

    override fun getString(key: String): String? {
        return dataSource.getString(key)
    }

}