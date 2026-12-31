package tgs.app.amal.ui.screen.doa

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tgs.app.amal.ui.screen.doa.components.*
import tgs.app.amal.ui.theme.AmalTheme
import tgs.app.amal.ui.theme.BackgroundMint

@Composable
fun DoaScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundMint)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        DoaSearchBar()

        DoaFilterSection()

        DzikirRecommendationCard()

        TasbihCard()

        FavoriteDoaSection()

        DoaCategorySection()

        AdabDoaCard()

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun DoaScreenPreview() {
    AmalTheme {
        DoaScreen()
    }
}