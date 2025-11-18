package ru.mikhailgorbach.utils

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import ru.mikhailgorbach.utils.dispatchers.CoroutineDispatchers
import ru.mikhailgorbach.utils.resource.ResourceProvider

val utilsModule = module {
    singleOf(::CoroutineDispatchers)
    singleOf(::ResourceProvider)
}