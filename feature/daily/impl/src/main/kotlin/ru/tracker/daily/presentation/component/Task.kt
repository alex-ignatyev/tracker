package ru.tracker.daily.presentation.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tracker.ui.theme.ThreadTheme
import com.tracker.ui.util.AllPreviews
import com.tracker.ui.util.noRippleClickable
import kotlinx.coroutines.launch
import ru.tracker.daily.util.Task
import ru.tracker.daily.util.getFakeTasks
import ru.tracker.daily.presentation.daily.Intent
import ru.tracker.daily.presentation.daily.Intent.OpenTask
import ru.tracker.daily.presentation.daily.Intent.UpdateTask
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.roundToInt

@Composable
internal fun Tasks(
    tasks: List<Task>?,
    doIntent: (Intent) -> Unit,
) {
    if (tasks == null) return

    LazyColumn(
        modifier = Modifier.fillMaxWidth()
    ) {
        items(
            items = tasks,
            key = { it.id to it.dayId }
        ) { task ->
            Task(
                modifier = Modifier
                    .padding(vertical = 8.dp),
                task = task,
                onTaskProgressChanged = { doIntent(UpdateTask(it)) },
                onTask = { doIntent(OpenTask(it)) }
            )
        }
    }
}

@Composable
fun Task(
    modifier: Modifier = Modifier,
    task: Task,
    onTaskProgressChanged: (Task) -> Unit,
    onTask: (task: Task) -> Unit
) {
    val progressAnim = remember { Animatable(task.progress / task.goal.toFloat()) }
    val scope = rememberCoroutineScope()

    // Синхронизация при изменении task
    LaunchedEffect(task.progress, task.goal) {
        progressAnim.snapTo(task.progress / task.goal.toFloat())
    }

    Box(
        modifier = modifier
            .height(48.dp)
            .fillMaxWidth()
            .noRippleClickable { onTask(task) }
            .clip(RoundedCornerShape(12.dp))
            .drawBehind {
                // Фон
                drawRoundRect(
                    color = task.color.copy(alpha = 0.2f),
                    size = size
                )
                // Заливка
                val fillWidth = size.width * progressAnim.value
                drawRoundRect(
                    color = task.color,
                    topLeft = Offset.Zero,
                    size = Size(fillWidth, size.height)
                )
            }
            .pointerInput(Unit) {
                detectDragGestures(
                    onDrag = { change, dragAmount ->
                        change.consume()
                        scope.launch {
                            val width = size.width.toFloat()
                            val newRaw = (progressAnim.value * width + dragAmount.x).coerceIn(0f, width)
                            progressAnim.snapTo(newRaw / width)
                        }
                    },
                    onDragEnd = {
                        scope.launch {
                            val rawPoints = progressAnim.value * task.goal
                            val lower = floor(rawPoints).toInt()
                            val upper = ceil(rawPoints).toInt()
                            val newProgress = if (rawPoints >= lower + 0.5f) upper else lower
                            val target = newProgress / task.goal.toFloat()
                            progressAnim.animateTo(
                                targetValue = target,
                                animationSpec = tween(durationMillis = 300)
                            )
                            onTaskProgressChanged(task.copy(progress = newProgress))
                        }
                    }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        // Прогресс
        val displayed = (progressAnim.value * task.goal).roundToInt()
        Content(task = task, displayedProgress = displayed)
    }
}

@Composable
private fun Content(task: Task, displayedProgress: Int) {

    val icon by remember { mutableStateOf(task.icon) }
    val goal by remember { mutableIntStateOf(task.goal) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icon,
            color = Color.White,
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = task.title,
                color = Color.White
            )
            if (task.description.isNotBlank()) {
                Text(
                    text = task.description,
                    color = Color.Gray,
                    fontSize = 10.sp,
                    lineHeight = 14.sp
                )
            }
        }
        Column(
            horizontalAlignment = Alignment.End
        ) {
            if (task.streak >= 2) {
                Text(
                    text = "🔥 ${task.streak} дней",
                    fontSize = 8.sp,
                    color = Color.White
                )
            }
            Text(
                text = "$displayedProgress/$goal",
                fontSize = 14.sp,
                color = Color.White,
                style = TextStyle(
                    lineHeight = 2.sp
                ),
            )
        }
    }
}

@Composable
@AllPreviews
private fun TasksPreview() {
    ThreadTheme {
        Tasks(getFakeTasks(), {})
    }
}
