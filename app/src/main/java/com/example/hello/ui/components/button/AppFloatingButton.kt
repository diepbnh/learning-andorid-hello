package com.example.hello.ui.components.button

import androidx.compose.material3.Icon
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.hello.ui.theme.colors

@Composable
fun AppFloatingButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String? = null
) {
    SmallFloatingActionButton(
        onClick = onClick,
        modifier = modifier,
        containerColor = colors.primary,
        contentColor = colors.white,
        ) {
        Icon(
            imageVector = icon, contentDescription = contentDescription
        )

    }
}