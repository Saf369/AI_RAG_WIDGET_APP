package com.example.widget_app.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BrutalistButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = BrutalBlack,
    contentColor: Color = BrutalWhite,
    borderColor: Color = BrutalBlack,
    shadowOffset: Dp = 4.dp
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val currentBg = if (isPressed) contentColor else backgroundColor
    val currentText = if (isPressed) backgroundColor else contentColor

    Box(
        modifier = modifier
            .drawBehind {
                if (!isPressed) {
                    drawRect(
                        color = borderColor,
                        topLeft = Offset(shadowOffset.toPx(), shadowOffset.toPx()),
                        size = size
                    )
                }
            }
            .border(3.dp, borderColor, RectangleShape)
            .background(currentBg)
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
            .padding(vertical = 16.dp, horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text.uppercase(),
            style = MaterialTheme.typography.bodyLarge,
            color = currentText,
            fontWeight = FontWeight.Black
        )
    }
}

@Composable
fun BrutalistCard(
    modifier: Modifier = Modifier,
    backgroundColor: Color = BrutalWhite,
    borderColor: Color = BrutalBlack,
    shadowOffset: Dp = 6.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .drawBehind {
                drawRect(
                    color = borderColor,
                    topLeft = Offset(shadowOffset.toPx(), shadowOffset.toPx()),
                    size = size
                )
            }
            .border(3.dp, borderColor, RectangleShape)
            .background(backgroundColor)
            .padding(16.dp)
    ) {
        Column { content() }
    }
}

@Composable
fun BrutalistToggle(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .width(80.dp)
            .height(40.dp)
            .border(3.dp, BrutalBlack, RectangleShape)
            .background(if (checked) BrutalAccent else BrutalWhite)
            .clickable { onCheckedChange(!checked) }
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(40.dp)
                .align(if (checked) Alignment.CenterEnd else Alignment.CenterStart)
                .border(3.dp, BrutalBlack, RectangleShape)
                .background(BrutalBlack)
        )
        Text(
            text = if (checked) "ON" else "OFF",
            modifier = Modifier.align(Alignment.Center),
            style = MaterialTheme.typography.labelLarge,
            color = if (checked) BrutalBlack else BrutalBlack, // Visibility handling
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun BrutalistSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Slider(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        colors = SliderDefaults.colors(
            thumbColor = BrutalBlack,
            activeTrackColor = BrutalBlack,
            inactiveTrackColor = Color.LightGray
        )
    )
}

@Composable
fun BrutalistHeader(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(BrutalBlack)
            .padding(12.dp)
    ) {
        Text(
            text = text.uppercase(),
            color = BrutalWhite,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Black
        )
    }
}
