package com.example.hello

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.hello.ui.components.layout.AppPage
import com.example.hello.ui.components.layout.AppTopBar
import com.example.hello.ui.components.list.AppBulletList
import com.example.hello.ui.components.list.BulletListType
import com.example.hello.ui.theme.colors

@Composable
fun ListItemPage(modifier: Modifier, navController: NavHostController) {
    AppPage(
        modifier = modifier,
        scrollable = true,
        topBar = {
            AppTopBar(
                title = "List items",
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }

    ) {
        ListItem01()

        Spacer(modifier = Modifier.height(10.dp))
        ListItem02()

        Spacer(modifier = Modifier.height(10.dp))
        ListItem03()

        Spacer(modifier = Modifier.height(20.dp))
        Text("Component:", fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(20.dp))

        ComponentList()
        ComponentNumber()
        ComponentCheck()


    }
}

@Composable
private fun ListItem01() {
    Column(
        modifier = Modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp) // margint top and bottom
    ) {
        Row {
            Box(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .size(12.dp)
                    .background(colors.primary)
                    .clip(RoundedCornerShape(50.dp))
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("Hello")
        }
        Row{
            Box(
                modifier = Modifier
                    .padding(top = 6.dp)
                    .size(12.dp)
                    .background(colors.primary, CircleShape)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("Text text text text text text text text text text text text text text")
        }
        Row{
            Box(
                modifier = Modifier
                    .padding(top = 6.dp)
                    .size(12.dp)
                    .background(colors.primary, CircleShape)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("Text text text text text text text text text text text text text text")
        }
    }
}

@Composable
private fun ListItem02() {
    val steps = listOf(
        "Step 1",
        "Step 2",
        "Step 3",
        "Step 4",
        "Step 5",
        "Step 6",
        "Step 7",
        "Step 8: Đổi hình dạng hoặc xóa dấu đầu dòng",

        )
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        steps.forEachIndexed { index, step ->//index 0,1,2..
            Row {
                Text(
                    text = "${index + 1}.",
                    color = colors.primary,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.width(24.dp)
                )
                Text(text = step,modifier = Modifier.weight(1f))
            }

        }
    }
}
@Composable
private fun ListItem03() {

    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = colors.primary,
                modifier = Modifier
                    .size(20.dp)
                    .padding(top = 3.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("Hello 1")
        }
        Row {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = colors.primary,
                modifier = Modifier
                    .size(20.dp)
                    .padding(top = 3.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("Hello 2")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.moto02),
                contentDescription = null,
               contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(4.dp))

            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("Hello 3")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.moto03),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)

            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("Hello 4 Có lẽ điều đáng sợ nhất không phải là AI thành công hay thất bại")
        }

    }
}

@Composable
private fun ComponentList(){
    AppBulletList(
        items= listOf("Item 1","Item 2","Item 3","Item 4","Item 5","Item 6"),
    )
    Spacer(modifier = Modifier.height(20.dp))
}
@Composable
private fun ComponentNumber(){
    AppBulletList(
        type = BulletListType.Number,
        items= listOf("Item 1","Item 2","Item 3","Item 4","Item 5","Item 6"),
    )
    Spacer(modifier = Modifier.height(20.dp))
}
@Composable
private fun ComponentCheck(){
    AppBulletList(
        type = BulletListType.Check,
        items= listOf("Item 1","Item 2","Item 3","Item 4","Item 5","Item 6"),
    )
    Spacer(modifier = Modifier.height(20.dp))
}