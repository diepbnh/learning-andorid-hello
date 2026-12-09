package com.example.hello

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.hello.ui.components.card.AppCard
import com.example.hello.ui.components.layout.AppPage
import com.example.hello.ui.components.layout.AppTopBar
import com.example.hello.ui.components.layout.AppTopBarIconSize
import com.example.hello.ui.theme.colors
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.hello.ui.components.tabs.AppSegment
import com.example.hello.ui.components.tabs.AppTabs


@Composable
fun TabsPage(modifier: Modifier = Modifier, navController: NavController) {
    AppPage(
        modifier = modifier, scrollable = true, topBar = {
            AppTopBar(
                title = "Tabs & Segment Page", navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            modifier = Modifier.size(AppTopBarIconSize)
                        )
                    }
                }
            )
        }
    )
    {
        //tabs 1
        Text("Tab", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(10.dp))
        BasicTabs()
        Spacer(modifier = Modifier.height(25.dp))

        //tabs 2 scroll
        Text("Scroll Tab", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(10.dp))
        ScrollTabs()
        Spacer(modifier = Modifier.height(35.dp))

        //segment tab
        Text("Segment Tab", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))
        SegmentTabs()

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Component Tab:",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
        )
        Spacer(modifier = Modifier.height(20.dp))
        //component
        ComponentTabs()
        Spacer(modifier = Modifier.height(20.dp))
        ComponentSegment()
        Spacer(modifier = Modifier.height(20.dp))

    }
}

@Composable
private fun BasicTabs() {
    val tabs = listOf("Overview", "Orders", "Reviews")
    var selectedTab by remember { mutableIntStateOf(0) }
    PrimaryTabRow(
        selectedTabIndex = selectedTab,
        containerColor = Color.Transparent,
        contentColor = colors.primary,
        indicator = {
            TabRowDefaults.PrimaryIndicator(
                modifier = Modifier
                    .tabIndicatorOffset(selectedTab, matchContentSize = true),
                width = Dp.Unspecified,
                height = 3.dp,
                color = colors.primary
            )
        }, divider = { HorizontalDivider(color = colors.light) }
    ) {
        tabs.forEachIndexed { index, title ->
            Tab(
                selected = selectedTab == index,
                onClick = { selectedTab = index },
                text = { Text(title) },
                selectedContentColor = colors.primary,
                unselectedContentColor = colors.text.copy(alpha = 0.7f)
            )

        }
    }
    Spacer(modifier = Modifier.height(12.dp))
    AppCard {
        when (selectedTab) {
            0 -> Text("Product 1")
            1 -> Text("Product 2")
            else -> Text("Product 3")
        }
    }
}

@Composable
private fun ScrollTabs() {
    val categories = listOf(
        "All", "Phones",
        "Laptops", "Tablets", "Watches", "Audio", "Cameras"
    )
    var selected by remember { mutableIntStateOf(0) }
    Spacer(modifier = Modifier.height(12.dp))
    PrimaryScrollableTabRow(
        selectedTabIndex = selected,
        containerColor = Color.Transparent,
        contentColor = colors.primary,
        edgePadding = 0.dp,
        minTabWidth = 0.dp,
        indicator = {
            TabRowDefaults.PrimaryIndicator(
                modifier = Modifier.tabIndicatorOffset(selected, matchContentSize = true),
                width = Dp.Unspecified,
                height = 3.dp,
                color = colors.primary
            )
        }, divider = { HorizontalDivider(color = colors.light) }
    ) {
        categories.forEachIndexed { index, category ->
            Tab(
                selected = selected == index,
                onClick = { selected = index },
                text = { Text(category) },
                selectedContentColor = colors.primary,
                unselectedContentColor = colors.text.copy(alpha = 0.7f)
            )

        }

    }
}

@Composable
private fun SegmentTabs() {
    Text("Android has no segment component, so we build our own.")
    val options = listOf("Day", "Week", "Month")
    var selected by remember { mutableIntStateOf(0) }

    Spacer(modifier = Modifier.height(24.dp))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.light, RoundedCornerShape(50))
            .padding(vertical = 7.dp, horizontal = 4.dp)

    ) {
        options.forEachIndexed { index, label ->

            val isSelected = selected == index
            Text(
                text = label,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
                color = if (isSelected) colors.white else colors.text,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(50))
                    .background(if (isSelected) colors.primary else Color.Transparent)
                    .clickable { selected = index }
                    .padding(vertical = 8.dp)
            )
        }
    }
}

// components
@Composable
private fun ComponentTabs() {
    var tab by remember { mutableIntStateOf(0) }
    AppTabs(
        tabs = listOf("Overview", "Orders", "Reviews","ABC","DEF"),
        selectedTabIndex = tab,
        onTabSelected = { tab = it },
        scrollable = true
    )
    Spacer(modifier = Modifier.height(12.dp))
    AppCard {
        when (tab) {
            0 -> Text("Product 1")
            1 -> Text("Product 2")
            2 -> Text("Product 3")
            3 -> Text("Product 4")
            else -> Text("Product 5")
        }

    }
}
@Composable
private fun ComponentSegment(){
    Spacer(modifier = Modifier.height(12.dp))

    var tab by remember { mutableIntStateOf(1) }
    AppSegment(
        options = listOf("Day", "Week", "Month"),
        selectedIndex= tab,
        onOptionSelected = { tab = it}
    )

}