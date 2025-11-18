package ru.mikhailgorbach.thread

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.popTo
import com.arkivanov.decompose.value.Value
import ru.mikhailgorbach.navigation.AppNavigationComponent
import ru.mikhailgorbach.navigation.Feature
import ru.mikhailgorbach.navigation.FeatureConfig

class AppNavigationComponentImpl(
    componentContext: ComponentContext,
) : AppNavigationComponent, ComponentContext by componentContext {

    private val navigation = StackNavigation<FeatureConfig>()

    override val stack: Value<ChildStack<*, Feature>> = childStack(
        source = navigation,
        serializer = FeatureConfig.serializer(),
        initialConfiguration = FeatureConfig.Daily,
        handleBackButton = true,
        childFactory = ::feature,
    )

    private fun feature(featureConfig: FeatureConfig, componentContext: ComponentContext): Feature =
        when (featureConfig) {
            is FeatureConfig.Daily -> Feature.Daily
        }

    /* private fun dailyComponent(componentContext: ComponentContext): DailyComponent = DailyComponentImpl(
        componentContext = componentContext,
        onItemSelected = { item: String ->

        },
    ) */

    override fun onBackClicked(toIndex: Int) {
        navigation.popTo(index = toIndex)
    }
}