package com.example.hello

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.hello.ui.components.badge.AppStatusBadge
import com.example.hello.ui.components.badge.AppBadgeColor
import com.example.hello.ui.components.card.AppCard
import com.example.hello.ui.components.layout.AppPage
import com.example.hello.ui.components.layout.AppTopBar
import com.example.hello.ui.components.layout.AppTopBarIconSize
import com.example.hello.ui.theme.colors

@Composable
fun BadgePage(modifier: Modifier = Modifier, navController: NavController) {
    AppPage(
        modifier = modifier, scrollable = true, topBar = {
            AppTopBar(title = "Badge", navigationIcon = {
                IconButton(
                    onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        modifier = Modifier.size(AppTopBarIconSize)
                    )
                }
            }, actions = {
                IconButton(
                    onClick = { navController.navigate("home") }) {
                    BadgedBox(
                        badge = {
                            Badge(
                                containerColor = colors.danger, modifier = Modifier.size(10.dp)

                            )
                        }) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            modifier = Modifier.size(AppTopBarIconSize)
                        )
                    }
                }
            }

            )
        }) {
        //show group component
        DividerDemo()
        OrDivider()
        StatusGroup()
        GroupStatusBadge()
        GroupIconBadge()
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Component Badge:",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
        )
        GroupBadge()
    }

}

@Composable
private fun DividerDemo() {
    Text(text = "Divider:", fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(20.dp))
    Text("Profile")
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = colors.light
    )
    Text("Settings")
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = colors.light
    )
    Text("Help")
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = colors.light
    )

}

@Composable
private fun OrDivider() {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f), thickness = 1.dp, color = colors.primary
        )
        Text("OR OR OR", modifier = Modifier.padding(horizontal = 12.dp))
        HorizontalDivider(
            modifier = Modifier.weight(1f), thickness = 1.dp, color = colors.primary
        )
    }
    Spacer(modifier = Modifier.height(20.dp))

}

@Composable
private fun StatusGroup() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(62.dp)
            // .height(IntrinsicSize.Min)//add this line
            .background(colors.primary, RoundedCornerShape(30.dp))
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        StatusGroupText(value = "12", label = "New", modifier = Modifier.weight(1f))
        VerticalDivider(color = colors.white)
        StatusGroupText(value = "2", label = "Unread", modifier = Modifier.weight(1f))
        VerticalDivider(color = colors.white)
        StatusGroupText(value = "10", label = "Total", modifier = Modifier.weight(1f))

    }
    Spacer(modifier = Modifier.height(20.dp))
}

@Composable
private fun StatusGroupText(value: String, label: String, modifier: Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value, fontWeight = FontWeight.Bold, color = colors.white, lineHeight = 20.sp
        )
        Text(
            text = label, color = colors.white, fontSize = 12.sp, lineHeight = 20.sp
        )

    }
}

@Composable
private fun StatusBadge(text: String, color: Color) {

    Text(
        text = text,
        color = color,
        fontSize = 14.sp,
        maxLines = 1,
        fontWeight = FontWeight.SemiBold,
        overflow = TextOverflow.Ellipsis,

        modifier = Modifier
            .widthIn(max = 123.dp)
            .background(color.copy(alpha = 0.15f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 3.dp)
    )
}

@Composable
private fun GroupStatusBadge() {
    Text(text = "Status badge:", fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(15.dp))
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StatusBadge(text = "Active", color = colors.primary)
        StatusBadge(text = "Pending", color = colors.secondary)
        StatusBadge(text = "Expired ExpiredExpiredExpired", color = colors.danger)
        StatusBadge(text = "Active", color = colors.primary)
        StatusBadge(text = "Pending", color = colors.secondary)
        StatusBadge(text = "Expired", color = colors.danger)
    }
    Spacer(modifier = Modifier.height(20.dp))
    AppCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Title #1024", fontWeight = FontWeight.Bold)
                Text(text = "Dec 8, 2026", fontSize = 14.sp)
            }
            Column {
                StatusBadge(text = "Pending", color = colors.secondary)
            }
        }
    }
}

@Composable
private fun GroupIconBadge() {
    Spacer(modifier = Modifier.height(20.dp))
    Text(text = "Icon badge:", fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(20.dp))

    Row(
        modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = colors.danger,
                    contentColor = colors.white,
                    modifier = Modifier.offset(x = 2.dp, y = (-4).dp)
                ) {
                    Text("9", fontSize = 11.sp)
                }
            }) {
            Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = "Notifications",
                tint = colors.primary,
                modifier = Modifier.size(24.dp)
            )
        }
        BadgedBox(
            badge = {
                Badge(
                    containerColor = colors.danger,
                    contentColor = colors.white,
                    modifier = Modifier.offset(x = 4.dp, y = (-4).dp)
                ) {
                    Text("99+", fontSize = 11.sp)
                }
            }) {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = "Email",
                tint = colors.primary,
                modifier = Modifier.size(24.dp)
            )
        }
        BadgedBox(
            badge = {
                Badge(containerColor = colors.danger)
            }) {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = "Shop cart",
                tint = colors.primary,
                modifier = Modifier.size(24.dp)
            )
        }

    }
}

@Composable
private fun GroupBadge(){
    Spacer(modifier = Modifier.height(20.dp))
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        AppStatusBadge(text="Pending", color = AppBadgeColor.Light)
        AppStatusBadge("Active")
        AppStatusBadge("Expired", color = AppBadgeColor.Danger)
        AppStatusBadge("Pending", color = AppBadgeColor.Secondary)
    }

}
