package com.example.hello

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.hello.ui.theme.HelloTheme

import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HelloTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "login") {
                    //route navigation
                    composable("login") {
                        LoginPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable("reset_password") {
                        ResetPasswordPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "sign_up") {
                        SignUpPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "template") {
                        TemplatePage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "table") {
                        TablePage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "profile") {
                        ProfilePage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "card") {
                        CardPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "toggle_button") {
                        ToggleButtonPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "dialog") {
                        DialogPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "card2") {
                        Card2Page(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "checkbox") {
                        CheckboxPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "radio") {
                        RadioPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "menu") {
                       MenuPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "home") {
                        HomePage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "dropdown") {
                        DropdownPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "slider") {
                        SliderPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "carousel") {
                        CarouselPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "list_item") {
                        ListItemPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "list") {
                        ListPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "badge") {
                        BadgePage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "tabs") {
                        TabsPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "toast") {
                        ToastPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "lazy_column") {
                        LazyColumnPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "loading") {
                        LoadingPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }
                    composable(route = "chip") {
                        ChipPage(modifier = Modifier.fillMaxSize(), navController = navController)
                    }


                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column (
        modifier = modifier.fillMaxSize(),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Hello $name!",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HelloTheme {
        Greeting("Hong Diep")
    }
}