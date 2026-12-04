package com.example.hello

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.hello.ui.components.card.AppCard
import com.example.hello.ui.components.carousel.AppCarousel
import com.example.hello.ui.components.carousel.AppImageCarousel
import com.example.hello.ui.components.carousel.AppThumbnailCarousel
import com.example.hello.ui.components.layout.AppDrawer
import com.example.hello.ui.components.layout.AppPage
import com.example.hello.ui.components.layout.AppTopBar
import com.example.hello.ui.theme.colors
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds


@Composable
fun CarouselPage(modifier: Modifier = Modifier, navController: NavController) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()//open
    AppDrawer(
        navController = navController,
        drawerState = drawerState,
        currentRoute = "carousel"
    ) {

        AppPage(
            modifier = modifier,
            scrollable = true,
            topBar = {
                AppTopBar(
                    title = "Carousel",
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } })
                        {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menu"
                            )
                        }
                    }
                )
            }
        ) {
            Text(text = "Slider 1", fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(10.dp))
            Carousel1()

            Spacer(modifier = Modifier.height(5.dp))

            Text(text = "Slider 2", fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(10.dp))
            Carousel2()

            Spacer(modifier = Modifier.height(15.dp))

            Text(text = "Slider 3", fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(10.dp))
            Carousel3()

            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Slider 4", fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(10.dp))
            Carousel4()

            Spacer(modifier = Modifier.height(60.dp))
            Text(text = "Component Carousel:", fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Component Carousel 1:", fontWeight = FontWeight.SemiBold)
            ComponentCarousel01()

            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Component Carousel 2:", fontWeight = FontWeight.SemiBold)
            ComponentCarousel02()

            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Component Carousel 3:", fontWeight = FontWeight.SemiBold)
            ComponentCarousel03()

            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Component Carousel 4:", fontWeight = FontWeight.SemiBold)
            ComponentCarousel04()
        }

    }

}

@Composable
private fun Carousel1() {
    val cars = listOf(R.drawable.car01, R.drawable.car02, R.drawable.car03, R.drawable.car04)
    val pagerState = rememberPagerState(pageCount = { cars.size })//page
    LaunchedEffect(pagerState.settledPage) {
        delay(3.seconds)

        val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
        pagerState.animateScrollToPage(
            page = nextPage,
            animationSpec = tween(
                600,
                easing = FastOutSlowInEasing
            )

        )//scroll to next page
    }


    HorizontalPager(
        state = pagerState,
        pageSpacing = 10.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(16.dp))

    ) { page ->//page is index
        Image(
            painter = painterResource(cars[page]),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth()
        )
    }

    //pagination
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(
            6.dp,
            Alignment.CenterHorizontally
        ) // gap + center
    ) {
        repeat(pagerState.pageCount) { index ->
            val isCurrent = index == pagerState.currentPage
            Box(
                modifier = Modifier
                    .size(
                        width = if (isCurrent) 20.dp else 8.dp,
                        height = 8.dp
                    ) // current dot is longer
                    .background(if (isCurrent) colors.primary else colors.light, CircleShape)
            )
        }
    }
}

@Composable
private fun Carousel2() {
    val cars = listOf(R.drawable.car01, R.drawable.car02, R.drawable.car03, R.drawable.car04)
    val pagerState = rememberPagerState(pageCount = { cars.size })//page

    LaunchedEffect(pagerState.settledPage) {
        delay(3.seconds)
        val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
        pagerState.animateScrollToPage(
            page = nextPage,
            animationSpec = tween(
                600,
                easing = LinearOutSlowInEasing
            )

        )//scroll to next page
    }


    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = 32.dp),
        pageSpacing = 10.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)

    ) { page ->//page is index
        Image(
            painter = painterResource(cars[page]),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(16.dp))
        )
    }
}

@Composable

private fun Carousel3() {
    val slidersText = listOf(
        SliderText("Tip 1", "Content 1"),
        SliderText("Tip 2", "Content 2"),
        SliderText("Tip 3", "Content 3")
    )
    val loopCount = 1000
    val pagerState = rememberPagerState(
        initialPage = slidersText.size * loopCount / 2,
        pageCount = { slidersText.size * loopCount }
    )
    LaunchedEffect(pagerState.settledPage) {
        delay(3.seconds)
        pagerState.animateScrollToPage(
            page = pagerState.currentPage + 1,
            animationSpec = tween(600, easing = FastOutSlowInEasing)
        )
    }

    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = 32.dp),
        pageSpacing = 10.dp,
        modifier = Modifier
            .fillMaxWidth()
    ) { page ->
        val item = slidersText[page % slidersText.size]
        AppCard(
            modifier = Modifier.height(100.dp)
        ) {
            Text(text = item.title, fontWeight = FontWeight.SemiBold)
            Text(text = item.content)
        }

    }

    //pagination
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(
            6.dp,
            Alignment.CenterHorizontally
        ) // gap + center
    ) {
        repeat(slidersText.size) { index ->
            val isCurrent = index == pagerState.currentPage %
                    slidersText.size
            Box(
                modifier = Modifier
                    .size(
                        width = if (isCurrent) 20.dp else 8.dp,
                        height = 8.dp
                    ) // current dot is longer
                    .background(if (isCurrent) colors.primary else colors.light, CircleShape)
            )
        }
    }

}

data class SliderText(val title: String, val content: String)

@Composable

private fun Carousel4() {
    val cars = listOf(
        R.drawable.car01,
        R.drawable.car02,
        R.drawable.car03,
        R.drawable.car04,
        R.drawable.car05,
        R.drawable.car06
    )
    val pagerState = rememberPagerState(pageCount = { cars.size })
    val scope = rememberCoroutineScope()//need to call animateScroll
    val thumbState = rememberLazyListState()

    // thumbnail row follows the big image
    LaunchedEffect(pagerState.currentPage) {
        thumbState.animateScrollToItem(maxOf(0, pagerState.currentPage - 1))
    }
    //images autoplay
    LaunchedEffect(pagerState.settledPage) {
        delay(3.seconds)
        val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
        pagerState.animateScrollToPage(
            page = nextPage,
            animationSpec = tween(
                600,
                easing = FastOutSlowInEasing
            )

        )

    }

    //1. big image
    HorizontalPager(
        state = pagerState,
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(16.dp))

    ) { page ->
        Image(
            painter = painterResource(cars[page]),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
    //2. thumbasil:B2

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp)
    ) {
        val thumbWidth = (maxWidth - 8.dp * 3) / 4
        LazyRow(
            state = thumbState,
            horizontalArrangement = Arrangement.spacedBy(8.dp)

        ) {
            items(cars.size) { index ->
                val isCurrent = index == pagerState.currentPage
                Image(
                    painter = painterResource(cars[index]),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .width(thumbWidth)
                        .height(56.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(
                            2.dp,
                            if (isCurrent) colors.primary else Color.Transparent,
                            RoundedCornerShape(8.dp)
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

//Component
@Composable
private fun ComponentCarousel01() {
    val motos = listOf(
        R.drawable.moto01,
        R.drawable.moto02,
        R.drawable.moto03,
        R.drawable.moto04,
        R.drawable.moto05,
        R.drawable.moto06
    )
    Spacer(modifier = Modifier.height(8.dp))
    AppImageCarousel(images = motos)
}

@Composable
private fun ComponentCarousel02() {
    val motos = listOf(
        R.drawable.moto01,
        R.drawable.moto02,
        R.drawable.moto03,
        R.drawable.moto04,
        R.drawable.moto05,
        R.drawable.moto06
    )
    Spacer(modifier = Modifier.height(8.dp))
    AppImageCarousel(images = motos, peek = 32.dp, showDots = false)
}

@Composable
private fun ComponentCarousel03() {
    val groupText = listOf(
        SliderText("Heading 1", "Content 1"),
        SliderText("Heading 2", "Content 2"),
        SliderText("Heading 3", "Content 3")
    )
    Spacer(modifier = Modifier.height(8.dp))
    AppCarousel(
        pageCount = groupText.size,
        pageSpacing = 10.dp,
        loop = true
    ) { page ->
        AppCard(
            modifier = Modifier.height(100.dp)
        ) {
            Text(text = groupText[page].title, fontWeight = FontWeight.SemiBold)
            Text(text = groupText[page].content)
        }

    }

}

@Composable
private fun ComponentCarousel04() {
    val motoList = listOf(
        R.drawable.moto06,
        R.drawable.moto05,
        R.drawable.moto04,
        R.drawable.moto03,
        R.drawable.moto02,
        R.drawable.moto01
    )
    Spacer(modifier = Modifier.height(8.dp))
    AppThumbnailCarousel(images = motoList)

}