package ru.tracker.daily.presentation.task

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.tracker.ui.theme.ThreadTheme
import com.tracker.ui.util.AllPreviews
import com.tracker.ui.util.noRippleClickable
import ru.tracker.daily.domain.model.GoalType
import ru.tracker.daily.util.Task

@Composable
internal fun TaskScreen(
    component: TaskComponent
) {
    val state by component.state.subscribeAsState()
    TaskLayout(state, doIntent = component::handleIntent)
}

@Composable
private fun TaskLayout(
    state: State,
    doIntent: (Intent) -> Unit,
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        topBar = {
            Toolbar(
                title = state.task?.title.orEmpty(),
                onBack = { doIntent(Intent.OnBack) },
                onDeleteTask = { doIntent(Intent.DeleteTask) },
                onDeleteTasksInSeries = { doIntent(Intent.DeleteTaskInSeries) },
            )
        },
        content = { paddings ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddings)
            ) {
                Progress(
                    task = state.task,
                    modifier = Modifier.align(Alignment.Center),
                    doIntent = doIntent,
                )
            }
        })
}

@Composable
fun Toolbar(
    title: String,
    onBack: () -> Unit,
    onDeleteTask: () -> Unit,
    onDeleteTasksInSeries: () -> Unit,
) {
    Row(
        modifier = Modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Default.KeyboardArrowLeft,
            tint = Color.White,
            modifier = Modifier.noRippleClickable(onBack),
            contentDescription = null
        )
        Text(
            text = title,
            modifier = Modifier.weight(1f),
            style = TextStyle(
                fontSize = 16.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
            )
        )
        Icon(
            imageVector = Icons.Default.Delete,
            tint = Color.Green,
            modifier = Modifier.noRippleClickable(onDeleteTask),
            contentDescription = null
        )
        Icon(
            imageVector = Icons.Default.Delete,
            tint = Color.Red,
            modifier = Modifier.noRippleClickable(onDeleteTasksInSeries),
            contentDescription = null
        )
    }
}

@Composable
fun Progress(
    task: Task?,
    modifier: Modifier = Modifier,
    doIntent: (Intent) -> Unit,
) {
    if (task == null) return

    var count by remember { mutableIntStateOf(task.progress) }
    val goal = remember { task.goal }

    val targetProgress = remember(count, task.goal) {
        when {
            goal <= 0 -> 0f
            count <= 0 -> 0f
            count >= goal -> 1f
            else -> count.toFloat() / goal
        }
    }

    val animatedSweep by animateFloatAsState(
        targetValue = targetProgress * 360f,
        animationSpec = tween(600),
        label = "progressAnim"
    )

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(240.dp)) {

            drawArc(
                color = Color(0xFF3A3A3A),
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(
                    width = 10.dp.toPx(),
                    cap = StrokeCap.Round
                )
            )

            drawArc(
                color = task.color,
                startAngle = -90f,
                sweepAngle = animatedSweep,
                useCenter = false,
                style = Stroke(
                    width = 10.dp.toPx(),
                    cap = StrokeCap.Round
                )
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (count > 0) {
                    IconButton(
                        onClick = {
                            --count
                            doIntent(Intent.UpdateTask(task.copy(progress = count)))
                        }
                    ) {
                        Text("-", color = Color.White, fontSize = 26.sp)
                    }
                }
                Text(
                    text = count.toString(),
                    color = Color.White,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold
                )
                if (count != goal) {
                    IconButton(
                        onClick = {
                            ++count
                            doIntent(Intent.UpdateTask(task.copy(progress = count)))
                        }
                    ) {
                        Text("+", color = Color.White, fontSize = 26.sp)
                    }
                }
            }

            Text(
                text = "/$goal",
                color = Color.Gray,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
@AllPreviews
private fun TaskPreview() {
    ThreadTheme {
        TaskLayout(
            State(
                task = Task(
                    icon = "R",
                    title = "Title",
                    description = "Description",
                    color = Color(0xFF5DAF79),
                    progress = 3,
                    goal = 25,
                    goalType = GoalType.COUNT
                )
            ),
            doIntent = {}
        )
    }
}