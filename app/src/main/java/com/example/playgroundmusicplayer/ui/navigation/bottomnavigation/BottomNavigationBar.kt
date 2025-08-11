package com.example.playgroundmusicplayer.ui.navigation.bottomnavigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.playgroundmusicplayer.ui.navigation.Routes

//@Composable
//fun BottomNavigationBar(
//    modifier: Modifier = Modifier,
//    navigationItems: List<BottomNavigationItem>,
//    selectedIndex: Int,
//    onSelect: (Int, String) -> Unit
//) {
//    NavigationBar(
//        modifier,
//        containerColor = Color.Transparent,
//        tonalElevation = 0.dp
//    ) {
//        navigationItems.forEachIndexed { index, item ->
//            NavigationBarItem(
//                selected = selectedIndex == index,
//                onClick = { onSelect(index, item.route) },
//                icon = { Icon(imageVector = item.icon, contentDescription = item.title) },
//                label = { Text(item.title) },
//                colors = NavigationBarItemDefaults.colors(
//                    selectedIconColor = Color.White,
//                    selectedTextColor = Color.White,
//                    unselectedIconColor = Color.Gray,
//                    unselectedTextColor = Color.Gray
//                )
//            )
//        }
//    }
//}

@Composable
fun CustomBottomNavigation(
    modifier: Modifier = Modifier,
    navigationItems: List<BottomNavigationItem>,
    selectedIndex: Int,
    onSelect: (Int, Routes) -> Unit
) {
    LazyRow(
        Modifier
            .fillMaxWidth()
            .height(60.dp)
            .padding(bottom = 10.dp)
            .background(color = Color.Transparent),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        items(count = navigationItems.size) { index ->
            Column(Modifier
                .clickable {
                    onSelect(index, navigationItems[index].routes)
                }) {
                Icon(
                    modifier = Modifier.size(32.dp),
                    imageVector = navigationItems[index].icon,
                    tint = if (selectedIndex == index) Color.White else Color.LightGray,
                    contentDescription = navigationItems[index].title
                )
                Text(
                    navigationItems[index].title,
                    style = MaterialTheme.typography.labelMedium.copy(color = if (selectedIndex == index) Color.White else Color.LightGray)
                )
            }
        }
    }
}