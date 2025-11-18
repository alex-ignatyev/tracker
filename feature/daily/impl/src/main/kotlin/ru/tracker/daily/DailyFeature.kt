package ru.tracker.daily

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import ru.tracker.daily.navigation.DailyFeatureComponent
import ru.tracker.daily.navigation.DealyFeatureScreen
import ru.tracker.daily.presentation.daily.DailyScreen
import ru.tracker.daily.presentation.task.TaskScreen

@Composable
fun DailyFeature(context: DefaultComponentContext, modifier: Modifier = Modifier) {
    val comp = remember { DailyFeatureComponent(context) }
    Children(
        stack = comp.stack,
        modifier = modifier,
        animation = stackAnimation(fade()),
    ) {
        when (val child = it.instance) {
            is DealyFeatureScreen.Daily -> DailyScreen(child.component)
            is DealyFeatureScreen.Task -> TaskScreen(child.component)
        }
    }
}