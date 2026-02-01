package com.agl.firebaseconfigandroid.domain.usecase

import com.agl.firebaseconfigandroid.domain.repository.RemoteConfigRepository
import javax.inject.Inject

class GetStreamingLinkUseCase  @Inject constructor(
    private val repository: RemoteConfigRepository
){
    suspend fun invoke(): String?{
        repository.fetchAndActivate()
        return repository.getString(STREAMING_LINK_KEY)
    }

    companion object {
        private const val STREAMING_LINK_KEY = "streaming_link"
    }
}