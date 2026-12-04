package com.example.hello.ui.components.carousel

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds
import androidx.compose.runtime.getValue
import kotlinx.coroutines.delay

private const val LOOP_COUNT = 1000

@Composable
fun AppCarousel(
    pageCount: Int,
    modifier: Modifier = Modifier,
    loop: Boolean = false,
    pagerState: PagerState = rememberPagerState(// if you pass your own pagerState, "loop" has no effect
        initialPage = if (loop) pageCount * LOOP_COUNT / 2 else 0,
        pageCount = { if (loop) pageCount * LOOP_COUNT else pageCount }),
    peek: Dp = 0.dp,
    pageSpacing: Dp = 12.dp,
    showDots: Boolean = true,
    autoplay: Boolean = true,
    autoPlayDelay: Duration = 3.seconds,
    pageContent: @Composable (page: Int) -> Unit

) {
    if (pageCount == 0) return //empty list
    //pause autoplay while the user is dragging
    val isDragged by pagerState.interactionSource.collectIsDraggedAsState()
    if (autoplay && !isDragged) {
        LaunchedEffect(pagerState.settledPage) {
            delay(autoPlayDelay)
            val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
            pagerState.animateScrollToPage(
                page = nextPage,
                animationSpec = tween(600, easing = FastOutSlowInEasing)
            )
        }
    }
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = peek),
            pageSpacing = pageSpacing,
            modifier = Modifier.fillMaxWidth()
        ) { page ->
            pageContent(page % pageCount) //always the real index, even when looping
        }
        if (showDots)
            AppPagerDots(
                pageCount = pageCount,//number of pages
                currentPage = pagerState.currentPage % pageCount,
                modifier = Modifier.padding(top = 12.dp)
            )
    }
}

