package com.example.hello.ui.components.loading

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.hello.ui.theme.colors

@Composable
fun AppLoadingDialog(
    onDismissRequest: () -> Unit,//close dialog
    text: String = "Loading...",// default text
) {
    Dialog(onDismissRequest = onDismissRequest) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(colors.backgroundCard)
                .widthIn(min = 250.dp)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ){
            AppIconLoading()
            Spacer(modifier = Modifier.height(16.dp))
            Text(text)
        }

    }
}