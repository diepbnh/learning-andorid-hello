package com.example.hello.ui.components.chip


import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.hello.ui.theme.colors
import androidx.compose.material3.Icon


@Composable
fun AppAssistChip(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    @DrawableRes image: Int? = null,
    shape: Shape = RoundedCornerShape(10.dp),
    iconColor: Color = colors.primary
) {
    AssistChip(
        onClick = onClick,
        label = { Text(text) },
        shape = shape,
        leadingIcon = when {
            //images
            image != null -> {
                {
                    Image(
                        painter = painterResource(id = image),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                    )
                }
            }

            icon != null -> {
                {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            else -> null
        },
        modifier = modifier.height(40.dp),
        colors = AssistChipDefaults.assistChipColors(
            labelColor = colors.text,
            leadingIconContentColor = iconColor,
        ),
        border = AssistChipDefaults.assistChipBorder(
            enabled = true,
            borderColor = colors.primary,
        )
    )
}

