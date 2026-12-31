package tgs.app.amal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import tgs.app.amal.ui.components.AmalBottomBar
import tgs.app.amal.ui.components.AmalTab
import tgs.app.amal.ui.screen.doa.DoaScreen
import tgs.app.amal.ui.screen.home.HomeScreen
import tgs.app.amal.ui.screen.home.components.AmalTopBar
import tgs.app.amal.ui.screen.ibadah.IbadahScreen
import tgs.app.amal.ui.theme.AmalTheme
import tgs.app.amal.ui.theme.BackgroundMint

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmalTheme {
                AmalApp()
            }
        }
    }
}

@Composable
internal fun AmalApp(initialTab: AmalTab = AmalTab.BERANDA) {
    var selectedTab by rememberSaveable { mutableStateOf(initialTab) }
    val tabState = rememberSaveableStateHolder()

    BackHandler(enabled = selectedTab != AmalTab.BERANDA) {
        selectedTab = AmalTab.BERANDA
    }

    Scaffold(
        containerColor = BackgroundMint,
        topBar = { AmalTopBar(title = selectedTab.title) },
        bottomBar = {
            AmalBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { innerPadding ->
        tabState.SaveableStateProvider(selectedTab.name) {
            val modifier = Modifier.padding(innerPadding)
            when (selectedTab) {
                AmalTab.BERANDA -> HomeScreen(modifier)
                AmalTab.IBADAH -> IbadahScreen(modifier)
                AmalTab.DOA_DZIKIR -> DoaScreen(modifier)
            }
        }
    }
}
