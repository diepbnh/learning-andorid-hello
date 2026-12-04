package com.example.hello.ui.components.carousel

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.hello.ui.theme.colors
import kotlinx.coroutines.launch

@Composable
fun AppThumbnailCarousel(
    images: List<Int>, // drawable ids, e.g. R.drawable.car01
    modifier: Modifier = Modifier,
    height: Dp = 180.dp,
    thumbHeight: Dp = 56.dp,
    visibleThumbs: Int = 4,
    autoplay: Boolean = true,
    cornerRadius: Dp = 16.dp,       // big image
    thumbCornerRadius: Dp = 8.dp,   // thumbnails
) {
    val pagerState = rememberPagerState(pageCount = { images.size })
    val thumbState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    LaunchedEffect(pagerState.currentPage) {
        thumbState.animateScrollToItem(maxOf(0, pagerState.currentPage - 1))
    }
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        AppCarousel(
            pageCount = images.size,
            modifier = Modifier.clip(RoundedCornerShape(cornerRadius)),//image big
            pagerState = pagerState,
            pageSpacing = 0.dp,
            showDots = false,
            peek = 0.dp,
            autoplay = autoplay
        ) { page ->
            Image(
                painter = painterResource(images[page]),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(height)
            )
        }
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
        ) {
            val gap = 8.dp
            val thumbWidth = (maxWidth - gap * (visibleThumbs - 1)) / visibleThumbs
            LazyRow(
                state = thumbState, horizontalArrangement = Arrangement.spacedBy(gap)
            ) {
                items(images.size) { index ->
                    val isCurrent = index == pagerState.currentPage
                    Image(
                        painter = painterResource(images[index]),
                        contentDescription = "Photo ${index + 1}",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .width(thumbWidth)
                            .height(thumbHeight)
                            .clip(RoundedCornerShape(thumbCornerRadius))
                            .border(
                                2.dp, if (isCurrent) colors.primary else Color.Transparent,
                                RoundedCornerShape(thumbCornerRadius)
                            )
                            .alpha(if (isCurrent) 1f else 0.6f)
                            .clickable {
                                scope.launch {
                                    pagerState.animateScrollToPage(index)
                                }
                            }
                    )

                }

            }
        }

    }

}