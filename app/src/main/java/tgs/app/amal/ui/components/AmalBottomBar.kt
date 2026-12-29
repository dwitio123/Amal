package tgs.app.amal.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.screen.home.components.DailyTargetCard
import tgs.app.amal.ui.theme.AmalTheme
import tgs.app.amal.ui.theme.PrimaryGreen
import tgs.app.amal.ui.theme.SoftGreen
import tgs.app.amal.ui.theme.TextSecondary

@Composable
fun AmalBottomBar() {

    var selectedIndex by remember {
        mutableIntStateOf(0)
    }

    val items = listOf(
        BottomNavItem(
            "Beranda", Icons.Outlined.Home
        ), BottomNavItem(
            "Ibadah", Icons.Outlined.CalendarToday
        ), BottomNavItem(
            "Doa & Dzikir", Icons.Outlined.FavoriteBorder
        ), BottomNavItem(
            "Belajar", Icons.Outlined.MenuBook
        )
    )

    NavigationBar(
        containerColor = Color.White, tonalElevation = 0.dp
    ) {

        items.forEachIndexed { index, item ->

            NavigationBarItem(
                selected = selectedIndex == index, onClick = {
                selectedIndex = index
            }, icon = {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.title,
                    modifier = Modifier.size(22.dp)
                )
            }, label = {
                Text(
                    text = item.title, fontSize = 11.sp
                )
            }, colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryGreen,
                selectedTextColor = PrimaryGreen,
                unselectedIconColor = TextSecondary,
                unselectedTextColor = TextSecondary,
                indicatorColor = SoftGreen
            )
            )
        }
    }
}

data class BottomNavItem(
    val title: String, val icon: ImageVector
)

@Preview(showBackground = true)
@Composable
private fun AmalBottomBarPreview() {
    AmalTheme {
        AmalBottomBar()
    }
}