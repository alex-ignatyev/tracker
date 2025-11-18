package ru.mikhailgorbach.data.di.repository

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.mikhailgorbach.data.repository.attribute.AttributesRepository
import ru.mikhailgorbach.data.repository.attribute.AttributesRepositoryImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface RepositoryModule {

    @Binds
    @Singleton
    fun bindAttributesRepository(
        impl: AttributesRepositoryImpl
    ): AttributesRepository

}