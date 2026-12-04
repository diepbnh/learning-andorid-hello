package com.example.hello.ui.components.carousel

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun AppImageCarousel(
    images: List<Int>, // drawable ids, e.g. R.drawable.car01
    modifier: Modifier = Modifier,
    height: Dp = 180.dp,
    cornerRadius: Dp = 16.dp,
    peek: Dp = 0.dp,
    loop: Boolean = true,
    showDots: Boolean=true,
    autoplay: Boolean = true
) {
    AppCarousel(
        pageCount = images.size,
        modifier = modifier,
        loop = loop,
        peek = peek,
        showDots = showDots,
        autoplay = autoplay
    ) {
        page ->
        Image(
            painter = painterResource(images[page]),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .clip(RoundedCornerShape(cornerRadius))
        )
    }

}