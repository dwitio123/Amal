package tgs.app.amal.ui.screen.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tgs.app.amal.AmalApp
import tgs.app.amal.ui.screen.home.components.DailyTargetCard
import tgs.app.amal.ui.screen.home.components.DailyVerseCard
import tgs.app.amal.ui.screen.home.components.DailyWisdomCard
import tgs.app.amal.ui.screen.home.components.GreetingCard
import tgs.app.amal.ui.screen.home.components.LastReadCard
import tgs.app.amal.ui.theme.AmalTheme

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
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

@Preview(
    name = "Amal Home Screen", showBackground = true, showSystemUi = true, device = "id:pixel_7"
)
@Composable
fun HomeScreenPreview() {
    AmalTheme {
        AmalApp()
    }
}
