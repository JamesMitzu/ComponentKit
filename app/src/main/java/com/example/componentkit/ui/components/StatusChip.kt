package com.example.componentkit.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

enum class StatusType {
    SUCCESS, WARNING, ERROR, INFO
}

@Composable
fun StatusChip(
    text: String,
    type: StatusType,
    modifier: Modifier = Modifier
) {
    val (backgroundColor, textColor) = when (type) {
        StatusType.SUCCESS -> Color(0xFFE6F4EA) to Color(0xFF137333)
        StatusType.WARNING -> Color(0xFFFEF7E0) to Color(0xFFB06000)
        StatusType.ERROR -> Color(0xFFFCE8E6) to Color(0xFFC5221F)
        StatusType.INFO -> Color(0xFFE8F0FE) to Color(0xFF1A73E8)
    }

    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(backgroundColor)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.labelMedium
        )
    }
}
