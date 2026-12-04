package com.example.hello.ui.components.carousel

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.hello.ui.theme.colors
import androidx.compose.runtime.getValue

//pager dots
@Composable
fun AppPagerDots(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier,
    activeColor: Color = colors.primary,
    inactiveColor: Color = colors.light,
    dotSize: Dp = 8.dp,
    activeSize: Dp = 20.dp,
    spacing: Dp = 6.dp,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(spacing, Alignment.CenterHorizontally)
    )
    {
        repeat(pageCount) { index ->
            val isCurrent = index == currentPage
            val width by animateDpAsState (
                    targetValue = if (isCurrent) activeSize else dotSize,
            label = "dotWidth"
            )
            Box(
                modifier = Modifier
                    .size(width=width, height = dotSize)
                    .background(if (isCurrent) activeColor else inactiveColor, CircleShape)
            )

        }
    }
}