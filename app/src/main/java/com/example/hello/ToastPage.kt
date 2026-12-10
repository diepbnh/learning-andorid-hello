package com.example.hello


import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.hello.ui.components.button.AppButton
import com.example.hello.ui.components.layout.AppPage
import com.example.hello.ui.components.layout.AppTopBar
import com.example.hello.ui.components.layout.AppTopBarIconSize
import com.example.hello.ui.components.toast.AppToastType
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.hello.ui.components.toast.AppToast

@Composable
fun ToastPage(modifier: Modifier = Modifier, navController: NavController) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var toastType by remember { mutableStateOf(AppToastType.Black)  }
    var toastIcon by remember { mutableStateOf<ImageVector?>(null)  }


    AppPage(
        modifier = modifier,
        scrollable = true,
        topBar = {

        AppTopBar(
            title = "Toast Page",
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        modifier = Modifier.size(AppTopBarIconSize)
                    )
                }
            }
        )
    },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                AppToast(
                    message = data.visuals.message,
                    type = toastType,
                    icon = toastIcon,
                )
            }
        }
    ) {
        Text("Basic toast:", fontWeight = FontWeight.Bold)
        Spacer(modifier= Modifier.height(12.dp))
        AppButton(
            text = "Show toast",
            onClick = {
                scope.launch { snackbarHostState.showSnackbar("This is a toast") }
            },
        )

        Spacer(modifier= Modifier.height(20.dp))
        Text("AppToast:", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))
        AppButton(
            text = "Save",
            onClick = {
                toastType=AppToastType.Black
                toastIcon=null
                scope.launch { snackbarHostState.showSnackbar("Save successfully") }
            }
        )
        Spacer(modifier = Modifier.height(20.dp))

        Text("AppToast and Icon:", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))
        AppButton(
            text = "Delete",
            onClick = {
                toastType=AppToastType.Danger
                toastIcon=Icons.Default.Warning
                scope.launch {
                    snackbarHostState.showSnackbar("Delete successfully")
                }
            },
        )

    }

}