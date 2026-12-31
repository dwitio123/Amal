package tgs.app.amal.ui.screen.doa.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.theme.*

@Composable
fun DoaCategorySection() {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Kategori Doa Pilihan",
                color = PrimaryGreen,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )

            Text(
                "320+ Doa Shahih",
                color = TextSecondary,
                fontSize = 12.sp
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DoaCategoryCard(
                title = "Keluar & Masuk Rumah",
                description = "8 Doa • Bismillah tawakkaltu",
                icon = Icons.Outlined.Home,
                modifier = Modifier.weight(1f)
            )

            DoaCategoryCard(
                title = "Sebelum & Bangun Tidur",
                description = "12 Doa • Bismika amutu",
                icon = Icons.Outlined.NightlightRound,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DoaCategoryCard(
                title = "Rezeki & Kemudahan",
                description = "15 Doa • Pelancar usaha",
                icon = Icons.Outlined.Payments,
                modifier = Modifier.weight(1f)
            )

            DoaCategoryCard(
                title = "Perlindungan & Selamat",
                description = "18 Doa • Tangkal mudharat",
                icon = Icons.Outlined.Shield,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DoaCategoryCard(
                title = "Orang Tua & Keluarga",
                description = "10 Doa • Birrul walidain",
                icon = Icons.Outlined.Groups,
                modifier = Modifier.weight(1f)
            )

            DoaCategoryCard(
                title = "Safar & Perjalanan",
                description = "9 Doa • Naik kendaraan",
                icon = Icons.Outlined.FlightTakeoff,
                modifier = Modifier.weight(1f)
            )
        }
    }
}