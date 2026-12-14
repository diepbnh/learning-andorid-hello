package com.example.hello

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.hello.ui.components.layout.AppPage
import com.example.hello.ui.components.layout.AppTopBar
import com.example.hello.ui.theme.colors
import com.example.hello.ui.theme.titleMedium

@Composable
fun ChipPage(modifier: Modifier = Modifier, navController: NavController) {
    AppPage(
        modifier = modifier,
        topBar = {
            AppTopBar(
                title = "Chip Page",
                navigationIcon = {
                    TextButton(
                        onClick = { navController.navigate("template") },
                    ) {
                        Text(
                            text = "Template",
                            color = colors.white,
                        )
                    }
                }
            )
        }
    ) {
        Text(text="Assist Chip:")

    }
}