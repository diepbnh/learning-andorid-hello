package com.example.hello

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.hello.ui.components.layout.AppPage
import com.example.hello.ui.components.layout.AppTopBar
import com.example.hello.ui.components.list.AppList
import com.example.hello.ui.components.list.AppListItem
import com.example.hello.ui.theme.colors

@Composable
fun ListPage(modifier: Modifier = Modifier, navController: NavController) {
    AppPage(
        modifier = modifier,
        scrollable = true,
        topBar = {
            AppTopBar(
                title = "List Text",
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }

            )
        }
    ) {
//show group component
        ListItems()
        ListIcon()
        ListImage()
    }

}

@Composable
private fun ListItems() {
    Text(text = "List Items:", fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
    Spacer(modifier = Modifier.height(20.dp))
    AppList(
        items = listOf(
            AppListItem(text = "Item 1"),
            AppListItem(text = "Item 2"),
            AppListItem(text = "Item 3"),
            AppListItem(text = "Item 4"),
            AppListItem(text = "Item 5"),
        )
    )
}

@Composable
private fun ListIcon() {
    Spacer(modifier = Modifier.height(25.dp))
    Text(text = "List Icon:", fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
    Spacer(modifier = Modifier.height(20.dp))
    AppList(
        items = listOf(
            AppListItem(
                text = "Item 1",
                icon = Icons.Default.Favorite,
                iconColor = colors.danger,
                textColor = colors.danger
            ),
            AppListItem(text = "Item 2", icon = Icons.Default.Menu),
            AppListItem(text = "Item 3", icon = Icons.Default.Warning),
            AppListItem(text = "Item 4", icon = Icons.Default.Email),
            AppListItem(text = "Item 5", icon = Icons.Default.AddCircle),
        ),

    )
}

@Composable
private fun ListImage() {
    Spacer(modifier = Modifier.height(25.dp))
    Text(text = "List Image:", fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
    Spacer(modifier = Modifier.height(20.dp))
    AppList(
        items = listOf(
            AppListItem(text = "Item 1", image = R.drawable.moto01),
            AppListItem(text = "Item 2", image = R.drawable.moto02),
            AppListItem(text = "Item 3", image = R.drawable.moto03),
            AppListItem(text = "Item 4", image = R.drawable.moto04),
            AppListItem(text = "Item 5"),

        )
    )
}