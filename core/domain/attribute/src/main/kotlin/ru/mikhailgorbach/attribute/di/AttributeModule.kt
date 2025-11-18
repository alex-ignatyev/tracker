package ru.mikhailgorbach.attribute.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.mikhailgorbach.attribute.IsOnboardingPassed
import ru.mikhailgorbach.attribute.base.AttributeProvider
import ru.mikhailgorbach.attribute.base.AttributeProviderImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface AttributeProviderModule {

    @Binds
    fun bindAttributeProvider(
        impl: AttributeProviderImpl
    ): AttributeProvider

}

@Module
@InstallIn(SingletonComponent::class)
internal object AttributeModule {

    @Provides
    @Singleton
    fun provideInOnboardingPassed(
        provider: AttributeProvider
    ) = IsOnboardingPassed(provider)

}