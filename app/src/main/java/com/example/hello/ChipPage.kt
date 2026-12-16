package com.example.hello

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.hello.ui.components.layout.AppPage
import com.example.hello.ui.components.layout.AppTopBar
import com.example.hello.ui.theme.colors
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.style.TextAlign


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
        Text(text = "Assist Chip:")
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AssistChip(
                onClick = {},
                label = { Text("Assist Chip") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "",
                        modifier = Modifier.size(22.dp)
                    )
                },
                colors = AssistChipDefaults.assistChipColors(
                    labelColor = colors.text,
                    leadingIconContentColor = colors.primary,
                ),
                border = AssistChipDefaults.assistChipBorder(
                    enabled = true,
                    borderColor = colors.primary,
                )
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        GroupFilterChip()

    }
}

@Composable
private fun GroupFilterChip() {
    Text(text = "Filter Chip:")
    Spacer(modifier = Modifier.height(16.dp))
    val carTypes = listOf(
        "All", "Sedan", "SUV", "Truck", "Electric", "EZD", "EDF", "ABC"
    )
    var selectedType by remember { mutableStateOf("All") }


    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        carTypes.forEach { type ->
            val isSelected = type == selectedType

            FilterChip(
                selected = isSelected,
                onClick = { selectedType = type },
                label = {
                    Text(
                        text = type,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                },
                leadingIcon = if (isSelected) {
                    {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "",
                            modifier = Modifier.size(22.dp)
                        )
                    }
                } else {
                    null
                },
                modifier = Modifier
                    .height(40.dp)
                    .widthIn(min = 110.dp)
                    .width(IntrinsicSize.Max),

                shape = RoundedCornerShape(50),
                colors = FilterChipDefaults.filterChipColors(
                    labelColor = colors.text,
                    selectedContainerColor = colors.primary,
                    selectedLeadingIconColor = colors.white,
                    selectedLabelColor = colors.white,
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = isSelected,
                    borderColor = colors.light,
                    selectedBorderColor = colors.primary
                )
            )

        }
    }
}