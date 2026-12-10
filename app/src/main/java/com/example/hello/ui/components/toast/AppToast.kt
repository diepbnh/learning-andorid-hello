package com.example.hello.ui.components.toast

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.hello.ui.theme.colors

enum class AppToastType {
    Danger, Black
}


@Composable
fun AppToast(
    message: String,
    modifier: Modifier = Modifier,
    type: AppToastType = AppToastType.Black,
    icon: ImageVector? = null,
) {
    val backgroundColor = when (type) {
        AppToastType.Danger -> colors.danger
        AppToastType.Black -> colors.black
    }
    Row(
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth()
            .background(backgroundColor, shape = RoundedCornerShape(10.dp))
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically,

        ) {
        if (icon != null) {
            Icon(imageVector = icon, contentDescription = "Show toast", tint = colors.white)
            Spacer(modifier = Modifier.width(12.dp))
        }
        Text(text = message, color = colors.white)
    }
}