package com.example.hello.ui.components.chip

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hello.ui.theme.colors

@Composable
fun AppTag(
    text: String,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
) {
    InputChip(
        selected = false,
        onClick = onRemove,
        label = { Text(text) },
        trailingIcon = {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Remove $text",
                modifier = Modifier.size(22.dp)
            )
        },
        modifier = modifier.height(40.dp),
        shape = RoundedCornerShape(10.dp),
        colors = InputChipDefaults.inputChipColors(
            labelColor = colors.text,
            trailingIconColor = colors.danger

        ), border = InputChipDefaults.inputChipBorder(
            enabled = true,
            selected = false,
            borderColor = colors.primary
        )

    )

}