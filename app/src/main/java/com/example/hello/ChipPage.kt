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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.example.hello.ui.components.chip.AppAssistChip
import com.example.hello.ui.components.chip.AppChip
import com.example.hello.ui.components.chip.AppTag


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
        Text(text = "Assist Chip:", fontWeight = FontWeight.Bold)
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
        GroupInputChip()
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Component Chip:", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        ComponentChip()
        ComponentAssist()
        ComponentTags()
        ComponentSuggestionChip()

    }
}

@Composable
private fun GroupFilterChip() {
    Text(text = "Filter Chip:", fontWeight = FontWeight.Bold)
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

@Composable
private fun GroupInputChip() {
    Spacer(modifier = Modifier.height(16.dp))
    Text(text = "Tags:", fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(16.dp))
    val tags = remember { mutableStateListOf("Android", "Compose", "Kotlin") }
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEach { tag ->
            InputChip(
                selected = false,
                onClick = { tags.remove(tag) },
                label = { Text(tag) },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Remove $tag",
                        modifier = Modifier.size(22.dp)
                    )
                },
                colors = InputChipDefaults.inputChipColors(
                    labelColor = colors.text,
                    selectedContainerColor = colors.primary,
                    selectedLabelColor = colors.white,
                    selectedLeadingIconColor = colors.white,
                    trailingIconColor = colors.danger
                ),
                border = InputChipDefaults.inputChipBorder(
                    enabled = true,
                    borderColor = colors.primary,
                    selected = false
                )
            )
        }
    }

}

@Composable
private fun ComponentChip() {
    val carTypes = listOf("All", "Sedan", "SUV", "Truck", "Electric")
    var selectedType by remember { mutableStateOf("All") }
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        carTypes.forEach { type ->
            AppChip(
                text = type,
                selected = type == selectedType,
                onClick = { selectedType = type },
                modifier = Modifier.widthIn(min = 110.dp)
            )
        }
    }
}

@Composable
private fun ComponentAssist() {
    Spacer(modifier = Modifier.height(16.dp))
    Text(text = "Component Assist Chip:", fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(16.dp))

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        AppAssistChip(
            text = "Assist Chip",
            onClick = {},
            icon = Icons.Default.DateRange
        )
        AppAssistChip(
            text = "Assist Chip",
            onClick = {},
        )
        AppAssistChip(
            text = "ABC",
            onClick = {},
        )
        AppAssistChip(
            text = "ABC",
            onClick = {},
            icon = Icons.Default.Warning
        )
        AppAssistChip(
            text = "ABCD",
            onClick = {},
            icon = Icons.Default.Email
        )
        AppAssistChip(
            text = "Car 01",
            onClick = {},
            image = R.drawable.car01
        )
    }

}

@Composable
private fun ComponentTags() {
    Spacer(modifier = Modifier.height(16.dp))
    Text(text = "Tags:", fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(16.dp))
    val tags = remember { mutableStateListOf("Android", "compose", "Kotlin", "ABC", "DEF") }
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEach { tag ->
            AppTag(
                text = tag,
                onRemove = { tags.remove(tag) }
            )
        }
    }
}

@Composable
private fun ComponentSuggestionChip() {
    Spacer(modifier = Modifier.height(16.dp))
    Text(text = "Suggestion Chip:", fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(16.dp))

    val replies = listOf("Android", "compose", "Kotlin", "ABC", "DEF")
    var message by remember { mutableStateOf("") }
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        replies.forEach { reply ->
            SuggestionChip(
                onClick = { message = reply },
                label = { Text(reply) },
                icon = {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                },
                modifier = Modifier.height(40.dp),
                shape = RoundedCornerShape(10.dp),
                colors = SuggestionChipDefaults.suggestionChipColors(
                    labelColor = colors.text,
                    iconContentColor = colors.primary
                ),
                border = SuggestionChipDefaults.suggestionChipBorder(
                    enabled = true,
                    borderColor = colors.primary
                )
            )
        }
    }
}