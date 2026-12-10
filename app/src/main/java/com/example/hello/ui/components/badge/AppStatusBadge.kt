package com.example.hello.ui.components.badge

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hello.ui.theme.colors

enum class AppBadgeColor {
    Primary, Secondary, Danger, Light
}

@Composable
fun AppStatusBadge(
    text: String,
    modifier: Modifier = Modifier,
    color: AppBadgeColor = AppBadgeColor.Primary,

) {
    //background + text color
    val (backgroundColor, textColor) = when (color) {
        AppBadgeColor.Primary -> colors.primary.copy(alpha = 0.15f) to colors.primary
        AppBadgeColor.Secondary -> colors.secondary.copy(alpha = 0.15f) to colors.secondary
        AppBadgeColor.Danger -> colors.danger.copy(alpha = 0.15f) to colors.danger
        AppBadgeColor.Light -> colors.light.copy(alpha = 0.9f) to colors.text

    }
    Text(
        text=text,
        color=textColor,
        fontSize=14.sp,
        fontWeight = FontWeight.Medium,
        maxLines=1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier
            .widthIn(max=123.dp)
            .background(backgroundColor, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 3.dp)
    )
}