package com.example.hello.ui.components.list


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.hello.ui.theme.colors

enum class BulletListType {
    Dot, Number, Check
}

@Composable
fun AppBulletList(
    items: List<String>,
    modifier: Modifier = Modifier,
    type: BulletListType = BulletListType.Dot,
    bulletColor: Color = colors.primary,
    itemSpacing: Dp = 10.dp
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(itemSpacing)
    ) {
        items.forEachIndexed { index, item ->
            Row(
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                    .width(24.dp)
                        .height(24.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    when (type) {
                        BulletListType.Dot -> Box(//type dotted
                            modifier = Modifier
                                .size(8.dp)
                                .background(bulletColor, shape = CircleShape)

                        )

                        BulletListType.Number -> Text(//type number
                            text = "${index + 1}.",
                            color = bulletColor,
                            fontWeight = FontWeight.SemiBold,
                        )

                        BulletListType.Check -> Icon(//type icon check
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = bulletColor,
                            modifier = Modifier
                                .size(20.dp)

                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = item, modifier = Modifier.weight(1f))

            }

        }
    }
}


