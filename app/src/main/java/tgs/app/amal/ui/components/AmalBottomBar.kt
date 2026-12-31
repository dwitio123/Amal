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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.theme.AmalTheme
import tgs.app.amal.ui.theme.PrimaryGreen
import tgs.app.amal.ui.theme.SoftGreen
import tgs.app.amal.ui.theme.TextSecondary

enum class AmalTab(val title: String) {
    BERANDA("Beranda"),
    IBADAH("Ibadah"),
    DOA_DZIKIR("Doa & Dzikir")
}

private data class BottomNavItem(
    val title: String,
    val icon: ImageVector,
    val tab: AmalTab? = null
)

private val items = listOf(
    BottomNavItem(AmalTab.BERANDA.title, Icons.Outlined.Home, AmalTab.BERANDA),
    BottomNavItem(AmalTab.IBADAH.title, Icons.Outlined.CalendarToday, AmalTab.IBADAH),
    BottomNavItem(AmalTab.DOA_DZIKIR.title, Icons.Outlined.FavoriteBorder, AmalTab.DOA_DZIKIR),
    BottomNavItem("Belajar", Icons.Outlined.MenuBook)
)

@Composable
fun AmalBottomBar(
    selectedTab: AmalTab,
    onTabSelected: (AmalTab) -> Unit
) {
    NavigationBar(containerColor = Color.White, tonalElevation = 0.dp) {
        items.forEach { item ->
            NavigationBarItem(
                selected = selectedTab == item.tab,
                enabled = item.tab != null,
                onClick = { item.tab?.let(onTabSelected) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,
                        modifier = Modifier.size(22.dp)
                    )
                },
                label = { Text(item.title, fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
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

@Preview(showBackground = true)
@Composable
private fun AmalBottomBarPreview() {
    AmalTheme {
        AmalBottomBar(selectedTab = AmalTab.BERANDA, onTabSelected = {})
    }
}
