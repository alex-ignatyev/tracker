package ru.tracker.daily.presentation.create.block

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tracker.ui.theme.ThreadTheme
import com.tracker.ui.util.AllPreviews
import com.tracker.ui.util.noRippleClickable
import ru.tracker.daily.util.getFakeWeekDays
import ru.tracker.daily.presentation.daily.State
import ru.tracker.daily.util.toDay
import java.time.LocalDate

@Composable
fun MainInfoBlock(
    emoji: String,
    name: String,
    description: String,
    color: Color,
    modifier: Modifier = Modifier,
    onEmojiChange: (String) -> Unit,
    onNameChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onColorClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = Color.LightGray,
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Emoji(
                    emoji = emoji,
                    onEmojiChange = onEmojiChange
                )
                Fields(
                    name = name,
                    description = description,
                    onNameChange = onNameChange,
                    onDescriptionChange = onDescriptionChange
                )
            }
            Color(
                color = color,
                modifier = Modifier.padding(start = 8.dp),
                onColorClick = onColorClick
            )
        }
    }
}

@Composable
private fun Emoji(
    emoji: String,
    onEmojiChange: (String) -> Unit
) {
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    var textValue by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .clickable {
                focusRequester.requestFocus()
                keyboardController?.show()
            },
        contentAlignment = Alignment.Center
    ) {
        // Невидимое текстовое поле для ввода эмоджи
        BasicTextField(
            value = textValue,
            onValueChange = {
                textValue = it
                onEmojiChange(it.ifBlank { emoji })
                textValue = ""
            },
            modifier = Modifier
                .size(1.dp)
                .focusRequester(focusRequester)
                .onFocusChanged { state ->
                    if (!state.isFocused) {
                        keyboardController?.hide()
                    }
                },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done,
                autoCorrect = true,
                capitalization = KeyboardCapitalization.Sentences
            ),
            decorationBox = { innerTextField ->
                Box { innerTextField() }
            }
        )

        Text(
            text = emoji,
            fontSize = 40.sp,
            modifier = Modifier.padding(4.dp)
        )
    }
}

@Composable
private fun Fields(
    name: String,
    description: String,
    onNameChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var nameFocus by remember { mutableStateOf(false) }
    var descriptionFocus by remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        BasicTextField(
            value = name,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 4.dp, end = 4.dp)
                .onFocusChanged { state ->
                    nameFocus = state.isFocused
                },
            decorationBox = { innerTextField ->
                if (!nameFocus && name.isBlank()) Text(
                    text = "Название",
                    style = TextStyle(
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                )
                innerTextField()
            },
            singleLine = true,
            textStyle = TextStyle(
                fontSize = 14.sp,
                color = Color.White
            ),
            onValueChange = onNameChange
        )

        BasicTextField(
            value = description,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 4.dp, top = 4.dp, end = 4.dp)
                .onFocusChanged { state ->
                    descriptionFocus = state.isFocused
                },
            decorationBox = { innerTextField ->
                if (!descriptionFocus && description.isBlank()) Text(
                    text = "Описание",
                    style = TextStyle(
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                )
                innerTextField()
            },
            singleLine = true,
            textStyle = TextStyle(
                fontSize = 14.sp,
                color = Color.White
            ),
            onValueChange = onDescriptionChange
        )
    }
}

@Composable
private fun Color(
    color: Color,
    modifier: Modifier = Modifier,
    onColorClick: () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .noRippleClickable(onColorClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Цвет",
            modifier = Modifier.weight(1f),
            style = TextStyle(
                color = Color.DarkGray,
                fontWeight = FontWeight.W600,
            ),
        )

        Box(
            modifier = Modifier
                .background(
                    color = color,
                    shape = RoundedCornerShape(12.dp)
                )
                .size(width = 36.dp, height = 16.dp)
        )

        Icon(
            imageVector = Icons.AutoMirrored.Default.KeyboardArrowRight,
            tint = Color.DarkGray,
            modifier = Modifier
                .padding(2.dp),
            contentDescription = null
        )
    }
}

@Composable
@AllPreviews
private fun MainInfoPreview(
    @PreviewParameter(MainInfoPreviewParamProvider::class) state: State
) {
    ThreadTheme {
        MainInfoBlock(
            "🎯",
            name = "",
            description = "",
            color = Color.Blue,
            modifier = Modifier,
            onEmojiChange = {},
            onNameChange = {},
            onDescriptionChange = {},
            onColorClick = {}
        )
    }
}

private class MainInfoPreviewParamProvider : PreviewParameterProvider<State> {

    override val values: Sequence<State> = sequenceOf(
        State(
            title = "Сегодня",
            selectedDay = LocalDate.now().toDay(),
            days = getFakeWeekDays()
        )
    )
}
