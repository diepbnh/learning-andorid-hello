package com.example.hello.ui.components.tabs

import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabIndicatorScope
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.hello.ui.theme.colors

@Composable
fun AppTabs(
    tabs: List<String>,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    scrollable: Boolean = false,
) {
    val indicator : @Composable TabIndicatorScope.()->Unit
    ={
        TabRowDefaults.PrimaryIndicator(
            modifier = Modifier.tabIndicatorOffset(selectedTabIndex,matchContentSize = true),
            width = Dp.Unspecified,
            height = 3.dp,
            color = colors.primary
        )
    }
    val divider = @Composable {
        HorizontalDivider(color = colors.light)
    }
    val tabItems = @Composable {
        tabs.forEachIndexed { index, title ->
            Tab(
                selected = selectedTabIndex == index,
                onClick = { onTabSelected(index) },
                text = { Text(title) },
                selectedContentColor = colors.primary,
                unselectedContentColor = colors.text.copy(alpha = 0.7f)

            )
        }
    }
    if(scrollable){
        PrimaryScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            modifier= modifier,
            containerColor = Color.Transparent,
            contentColor = colors.primary,
            indicator = indicator,
            divider = divider,
            edgePadding = 0.dp,
            minTabWidth = 0.dp,
            tabs = tabItems
        )
    }
    else{
        PrimaryTabRow(
            selectedTabIndex = selectedTabIndex,
            modifier= modifier,
            containerColor = Color.Transparent,
            contentColor = colors.primary,
            indicator = indicator,
            divider = divider,
            tabs = tabItems
        )
    }
}