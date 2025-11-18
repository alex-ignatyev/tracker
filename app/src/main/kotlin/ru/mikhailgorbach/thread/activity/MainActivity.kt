package ru.mikhailgorbach.thread.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.arkivanov.decompose.defaultComponentContext
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.tracker.ui.theme.ThreadTheme
import dagger.hilt.android.AndroidEntryPoint
import ru.mikhailgorbach.navigation.Feature
import com.tracker.ui.util.startSlideUpAnimation
import org.koin.androidx.viewmodel.ext.android.viewModel
import ru.mikhailgorbach.thread.AppNavigationComponentImpl
import ru.tracker.daily.DailyFeature

@AndroidEntryPoint
internal class MainActivity : ComponentActivity() {

    // private val viewModel: MainViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        startSplashAnimation()
        super.onCreate(savedInstanceState)
        setContent {
            ThreadTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RootContent()
                }
            }
        }
    }

    @Composable
    private fun RootContent( modifier: Modifier = Modifier) {
        val componentContext = defaultComponentContext()
        val component = AppNavigationComponentImpl(componentContext)

        Children(
            stack = component.stack,
            modifier = modifier,
            animation = stackAnimation(fade()),
        ) {
            when (val child = it.instance) {
                is Feature.Daily -> DailyFeature(componentContext)
            }
        }
    }

    private fun startSplashAnimation() {
        installSplashScreen().apply {
             // setKeepOnScreenCondition { viewModel.keepSplashOn.value }
            setOnExitAnimationListener { splashScreenView ->
                enableEdgeToEdge(
                    statusBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb()),
                    navigationBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb())
                )
                splashScreenView.iconView.startSlideUpAnimation(
                    doOnEnd = {
                        splashScreenView.remove()
                    }
                )
            }
        }
    }
}