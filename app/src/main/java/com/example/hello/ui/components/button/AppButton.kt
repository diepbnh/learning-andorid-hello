package com.example.hello.ui.components.button

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp//button size, spacing
import com.example.hello.ui.components.loading.AppIconLoading

import com.example.hello.ui.theme.colors

@Composable

fun AppButton(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    loading: Boolean = false,//icon loading
    backgroundColor: Color = colors.primary,//default color
    size: AppButtonSize = AppButtonSize.Medium// default size
) {
    Button(
        onClick = { if (!loading) onClick() },
        modifier = modifier
            .height(size.height)
            .widthIn(min = 200.dp),
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor, contentColor = colors.white
        )
    )
    {
        if (loading) {
            AppIconLoading(
                color = colors.white
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            fontSize = size.fontSize
        )
    }
}