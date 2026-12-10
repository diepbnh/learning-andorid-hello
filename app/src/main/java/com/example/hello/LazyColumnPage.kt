package com.example.hello

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.hello.ui.components.layout.AppPage
import com.example.hello.ui.components.layout.AppTopBar
import androidx.compose.material.icons.Icons
import com.example.hello.ui.components.layout.AppTopBarIconSize
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.hello.ui.components.button.AppFloatingButton
import com.example.hello.ui.theme.colors

@Composable
fun LazyColumnPage(modifier: Modifier, navController: NavController) {
    AppPage(
        modifier = modifier,
        scrollable = false,
        contentPadding = PaddingValues(0.dp),
        contentWindowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal),
        topBar = {
            AppTopBar(
                title = "Lazy Column Page",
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
        floatingButton = {
            AppFloatingButton(
                icon = Icons.Default.KeyboardArrowUp, onClick = {},
                contentDescription = "Scroll to top",
                modifier = Modifier.navigationBarsPadding()


            )
        },
    ) {
        val navBarBottom =
            WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 24.dp, end = 24.dp, bottom = navBarBottom + 24.dp, top = 16.dp
            )
        ) {
            items(contacts, key = { it.id }) { contact ->
                ContactRow(
                    avatarText = contact.name.take(1),
                    name = contact.name,
                    phone = contact.phone
                )
                HorizontalDivider(color = colors.light)
            }
        }

    }
}


@Composable
private fun ContactRow(avatarText: String, name: String, phone: String? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        //avatar
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(colors.primary, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(avatarText, color = colors.white, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(name, fontWeight = FontWeight.Bold)
            if (!phone.isNullOrBlank()) { // has a real phone number
                Text(phone, fontSize = 13.sp, color = colors.text.copy(alpha = 0.6f))
            }

        }
    }
}

data class Contact(val id: Int, val name: String, val phone: String)

private val contacts = listOf(
    Contact(1, "An Nguyen", "0901 234 567"),
    Contact(2, "Anh Tran", "0902 345 678"),
    Contact(3, "Bao Le", "0903 456 789"),
    Contact(4, "Binh Pham", "0904 567 890"),
    Contact(5, "Chi Vo", "0905 678 901"),
    Contact(6, "Cuong Dang", "0906 789 012"),
    Contact(7, "Dung Bui", "0907 890 123"),
    Contact(8, "Duc Ho", "0908 901 234"),
    Contact(9, "Giang Ngo", "0909 012 345"),
    Contact(10, "Hai Do", "0910 123 456"),
    Contact(11, "Hanh Ly", "0911 234 567"),
    Contact(12, "Hoa Truong", "0912 345 678"),
    Contact(13, "Khanh Phan", "0913 456 789"),
    Contact(14, "Lan Vu", "0914 567 890"),
    Contact(15, "Linh Dinh", "0915 678 901"),
    Contact(16, "Long Mai", "0916 789 012"),
    Contact(17, "Minh Cao", "0917 890 123"),
    Contact(18, "My Luong", "0918 901 234"),
    Contact(19, "Nam Ta", "0919 012 345"),
    Contact(20, "Ngoc Lam", "0920 123 456"),
    Contact(21, "Phuong Ha", "0921 234 567"),
    Contact(22, "Quan Kieu", "0922 345 678"),
    Contact(23, "Son Trinh", "0923 456 789"),
    Contact(24, "Thao Duong", "0924 567 890"),
    Contact(25, "Trang Lu", "0925 678 901"),
    Contact(26, "Tuan Quach", "0926 789 012"),
    Contact(27, "Vy Tang", "0927 890 123"),
    Contact(28, "Yen Chau", "0928 901 234"),
)
