package com.agl.firebaseconfigandroid.di

import com.agl.firebaseconfigandroid.data.remote.RemoteConfigDataSource
import com.agl.firebaseconfigandroid.data.repository.RemoteConfigRepositoryImpl
import com.agl.firebaseconfigandroid.domain.repository.RemoteConfigRepository
import com.agl.firebaseconfigandroid.domain.usecase.GetStreamingLinkUseCase
import com.agl.firebaseconfigandroid.ui.viewmodel.HomeViewModel
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideFirebaseRemoteConfig(): FirebaseRemoteConfig = FirebaseRemoteConfig.getInstance()

    @Provides
    @Singleton
    fun provideRemoteConfigDataSource(remoteConfig: FirebaseRemoteConfig): RemoteConfigDataSource =
        RemoteConfigDataSource(remoteConfig)

    @Provides
    @Singleton
    fun provideRemoteConfigRepository(dataSource: RemoteConfigDataSource): RemoteConfigRepository =
        RemoteConfigRepositoryImpl(dataSource)

}

@Module
@InstallIn(ActivityComponent::class)
object ViewModelModule{
    @Provides
    @Singleton
    fun provideHomeViewModel(useCase: GetStreamingLinkUseCase): HomeViewModel = HomeViewModel(useCase)
}