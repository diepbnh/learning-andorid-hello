package com.example.hello

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.hello.ui.components.layout.AppPage
import com.example.hello.ui.components.layout.AppTopBar
import com.example.hello.ui.components.layout.AppTopBarIconSize
import com.example.hello.ui.theme.colors
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.window.Dialog
import com.example.hello.ui.components.button.AppButton
import com.example.hello.ui.components.loading.AppIconLoading
import com.example.hello.ui.components.loading.AppLoadingDialog
import com.example.hello.ui.theme.titleMedium

@Composable
fun LoadingPage(modifier: Modifier = Modifier, navController: NavController) {
    AppPage(
        modifier = modifier,
        scrollable = true,
        topBar = {
            AppTopBar(title = "Loading Page", navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        modifier = Modifier.size(AppTopBarIconSize)
                    )
                }

            })

        })
    {
        Text("Loading: CircularProgressIndicator()", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(15.dp))
        //1. default
        CircularProgressIndicator(
            color = colors.primary
        )
        Spacer(modifier = Modifier.height(20.dp))
        CircularProgressIndicator(
            color = colors.primary,
            trackColor = colors.danger,
            modifier = Modifier.size(100.dp),
            strokeWidth = 10.dp
        )
        Spacer(modifier = Modifier.height(20.dp))
        CircularProgressIndicator(
            color = colors.primary,
            trackColor = colors.danger,
            modifier = Modifier.size(100.dp),
            strokeCap = StrokeCap.Square,
            gapSize = 40.dp,
            strokeWidth = 10.dp
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text("Progress bar: LinearProgressIndicator()", fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(15.dp))
        LinearProgressIndicator(
            color = colors.primary,
            trackColor = colors.light,
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text("Progress 60%", fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            LinearProgressIndicator(
                progress = { 0.6f },
                color = colors.primary,
                trackColor = colors.light,
                strokeCap = StrokeCap.Round,
                gapSize = 0.dp,//remove the gap between blue and  gray
                drawStopIndicator = {},//remove the blue dot at the end
                modifier = Modifier
                    .weight(1f)
                    .height(8.dp)
            )
            Spacer(modifier = Modifier.width(32.dp))
            Text("60%", fontWeight = FontWeight.SemiBold)

        }
        ButtonLoading()
        DialogLoading()
        Spacer(modifier = Modifier.height(32.dp))
        Text("Component Loading:", style = titleMedium)
        Spacer(modifier = Modifier.width(32.dp))

        ComponentLoading()
        ComponentLoadingDialog()


    }
}//end page

@Composable
private fun ButtonLoading() {
    Spacer(modifier = Modifier.height(32.dp))
    Text("Button", fontWeight = FontWeight.SemiBold)
    Spacer(modifier = Modifier.height(32.dp))
    Button(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.primary,
            contentColor = colors.white
        ),

        )
    {
        CircularProgressIndicator(
            color = colors.white,
            strokeWidth = 2.dp,
            modifier = Modifier
                .padding(end = 8.dp)
                .size(24.dp)
        )
        Text("Save")

    }
}

@Composable
private fun DialogLoading() {
    Spacer(modifier = Modifier.height(16.dp))
    var showLoading by remember { mutableStateOf(false) }
    AppButton(
        text = "Show Dialog Loading",
        onClick = { showLoading = true }
    )
    if (showLoading) {
        Dialog(onDismissRequest = { showLoading = false }) {
            Column(
                modifier = Modifier
                    .background(colors.backgroundCard, RoundedCornerShape(16.dp))
                    .widthIn(min = 250.dp)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(
                    color = colors.primary,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(25.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Loading...", color = colors.text)

            }
        }
    }
}

@Composable
private fun ComponentLoading() {
    Spacer(modifier = Modifier.height(16.dp))
    AppIconLoading()
    Spacer(modifier = Modifier.height(16.dp))
    AppIconLoading(size = 40.dp, color = colors.danger)
    Spacer(modifier = Modifier.height(16.dp))
    AppButton(
        text = "Save",
        onClick = {},
        loading = true
    )
}

@Composable
private fun ComponentLoadingDialog() {
    var showLoading by remember { mutableStateOf(false) }
    Spacer(modifier = Modifier.height(16.dp))
    AppButton(
        text = "Loading Dialog",
        onClick = { showLoading = true },
    )
    if(showLoading){
        AppLoadingDialog(onDismissRequest = { showLoading = false }, text = "Hello Diep...")
    }
}