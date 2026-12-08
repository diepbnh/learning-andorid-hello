package com.example.hello.ui.components.list

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.hello.ui.theme.colors

data class AppListItem(
    val text: String,
    val icon: ImageVector? = null,
    @param:DrawableRes val image: Int? = null,
    val iconColor: Color? = null,
    val textColor: Color? = null,
)

@Composable
fun AppList(
    items: List<AppListItem>,
    modifier: Modifier = Modifier,
    showDivider: Boolean = true,
    showOuterDivider: Boolean = true,
    iconColor: Color = colors.primary,//default 
    imageRadius: Dp = 6.dp
) {
    Column(modifier = modifier) {
        if (showOuterDivider) {
            HorizontalDivider(thickness = 1.dp, color = colors.light)
        }

        items.forEachIndexed { index, item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (item.image != null) {
                    Image(
                        painter = painterResource(item.image),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(imageRadius))
                    )
                } else if (item.icon != null) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = null,
                        tint = item.iconColor ?: iconColor, //truyen mau tu ben trong
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Only add a gap when the row has an icon or image
                if (item.image != null || item.icon != null) {
                    Spacer(modifier = Modifier.width(12.dp))
                }

                Text(
                    text = item.text,
                    color = item.textColor ?: colors.text,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )
            }
            val isLast = index == items.lastIndex

            // Between rows: showDivider · below last row: showOuterDivider

            if ((showDivider && !isLast) || (showOuterDivider && isLast)
            ) {
                HorizontalDivider(thickness = 1.dp, color = colors.light)
            }
        }
    }
}