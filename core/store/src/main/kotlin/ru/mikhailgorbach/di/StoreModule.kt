package ru.mikhailgorbach.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.mikhailgorbach.store.PreferencesStore
import ru.mikhailgorbach.store.PreferencesStoreImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface StoreModule {

    @Binds
    @Singleton
    fun bindPreferenceStore(
        impl: PreferencesStoreImpl
    ): PreferencesStore

}