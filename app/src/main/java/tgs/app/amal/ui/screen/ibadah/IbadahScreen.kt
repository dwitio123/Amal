package tgs.app.amal.ui.screen.ibadah

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tgs.app.amal.AmalApp
import tgs.app.amal.ui.components.AmalTab
import tgs.app.amal.ui.screen.ibadah.components.*
import tgs.app.amal.ui.theme.*

@Composable
fun IbadahScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(IbadahBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        LocationSection()

        NextPrayerCard()

        WeeklyCalendar()

        PrayerScheduleSection()

        SunnahCard()

        IstiqomahCard()

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun IbadahScreenPreview() {
    AmalTheme {
        AmalApp(initialTab = AmalTab.IBADAH)
    }
}
