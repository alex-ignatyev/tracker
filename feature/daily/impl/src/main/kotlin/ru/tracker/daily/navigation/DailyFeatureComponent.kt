package ru.tracker.daily.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DelicateDecomposeApi
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import ru.tracker.daily.presentation.daily.DailyComponentImpl
import ru.tracker.daily.presentation.task.TaskComponentImpl

@OptIn(DelicateDecomposeApi::class)
class DailyFeatureComponent(
    componentContext: ComponentContext,
) : ComponentContext by componentContext {

    private val navigation = StackNavigation<DealyFeatureConfig>()

    val stack: Value<ChildStack<*, DealyFeatureScreen>> = childStack(
        source = navigation,
        serializer = DealyFeatureConfig.serializer(),
        initialConfiguration = DealyFeatureConfig.Daily,
        key = "DailyFeatureComponent",
        handleBackButton = true,
        childFactory = ::feature,
    )

    private fun feature(dealyFeatureConfig: DealyFeatureConfig, componentContext: ComponentContext): DealyFeatureScreen =
        when (dealyFeatureConfig) {
            is DealyFeatureConfig.Daily -> DealyFeatureScreen.Daily(DailyComponentImpl(componentContext, ::openTask))
            is DealyFeatureConfig.Task -> DealyFeatureScreen.Task(TaskComponentImpl(componentContext, dealyFeatureConfig.id, ::onBack))
        }

    fun openTask(id: Int) {
        navigation.push(DealyFeatureConfig.Task(id))
    }

    fun onBack() {
        navigation.pop()
    }
}