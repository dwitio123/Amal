package tgs.app.amal.ui.screen.home

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import tgs.app.amal.ui.components.AmalBottomBar
import tgs.app.amal.ui.components.AmalCard
import tgs.app.amal.ui.screen.home.components.AmalTopBar
import tgs.app.amal.ui.screen.home.components.DailyTargetCard
import tgs.app.amal.ui.screen.home.components.DailyVerseCard
import tgs.app.amal.ui.screen.home.components.DailyWisdomCard
import tgs.app.amal.ui.screen.home.components.GreetingCard
import tgs.app.amal.ui.screen.home.components.LastReadCard
import tgs.app.amal.ui.theme.*
import tgs.app.amal.ui.theme.BackgroundMint

@Composable
fun HomeScreen() {

    Scaffold(containerColor = BackgroundMint, topBar = {
        AmalTopBar()
    }, bottomBar = {
        AmalBottomBar()
    }) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Spacer(modifier = Modifier.height(2.dp))

            GreetingCard()

            DailyVerseCard()

            DailyTargetCard()

            LastReadCard()

            DailyWisdomCard()

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview(
    name = "Amal Home Screen", showBackground = true, showSystemUi = true, device = "id:pixel_7"
)
@Composable
fun HomeScreenPreview() {
    AmalTheme {
        HomeScreen()
    }
}