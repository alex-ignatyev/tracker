package ru.tracker.daily.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tracker.ui.theme.ThreadTheme
import com.tracker.ui.util.AllPreviews
import com.tracker.ui.util.noRippleClickable
import ru.tracker.daily.util.Day
import ru.tracker.daily.util.getFakeWeekDays
import ru.tracker.daily.presentation.daily.Intent
import ru.tracker.daily.presentation.daily.Intent.SelectDay
import ru.tracker.daily.presentation.daily.State
import ru.tracker.daily.util.toDay
import java.time.LocalDate

@Composable
internal fun Days(
    state: State,
    doIntent: (Intent) -> Unit
) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        items(
            items = state.days,
            itemContent = {
                Day(it, it.dayId == state.selectedDay?.dayId, doIntent)
            }
        )
    }
}

@Composable
private fun Day(
    day: Day,
    isSelected: Boolean,
    doIntent: (Intent) -> Unit
) {
    Column(
        modifier = Modifier
            .background(
                color = if (isSelected) {
                    if (day.isDone) {
                        Color.Green.copy(alpha = 0.2f)
                    } else {
                        Color.Gray
                    }
                } else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(4.dp)
            .noRippleClickable {
                doIntent(SelectDay(day))
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = day.dayOfWeek,
            style = TextStyle(
                color = Color.White,
                fontSize = 12.sp
            ),
        )

        Text(
            text = day.date.toString(),
            modifier = Modifier.padding(vertical = 2.dp),
            style = TextStyle(
                color = Color.White,
                fontSize = 14.sp
            ),
        )

        Box(
            modifier = Modifier
                .background(if (day.isDone) Color.Green.copy(alpha = 0.5f) else Color.LightGray, shape = RoundedCornerShape(12.dp))
                .size(20.dp),
        ) {
            Icon(
                imageVector = Icons.Default.Done,
                tint = Color.White,
                modifier = Modifier.padding(2.dp),
                contentDescription = null
            )
        }
    }
}

@Composable
@AllPreviews
private fun DaysPreview() {
    ThreadTheme {
        Days(
            state = State(
                selectedDay = LocalDate.now().toDay(),
                days = getFakeWeekDays()
            ),
            doIntent = {}
        )
    }
}
