package ru.mikhailgorbach.data.di.datasource

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.mikhailgorbach.data.service.attribute.PreferenceDataSource
import ru.mikhailgorbach.data.service.attribute.PreferenceDataSourceImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface DataSourceModule {

    @Binds
    @Singleton
    fun bindPreferenceDataSource(
        impl: PreferenceDataSourceImpl
    ): PreferenceDataSource

}