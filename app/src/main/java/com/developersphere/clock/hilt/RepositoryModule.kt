package com.developersphere.clock.hilt

import com.developersphere.clock.data.repository.AlarmRepositoryImp
import com.developersphere.clock.domain.AlarmRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAlarmRepository(
        alarmRepositoryImpl: AlarmRepositoryImp
    ): AlarmRepository
}