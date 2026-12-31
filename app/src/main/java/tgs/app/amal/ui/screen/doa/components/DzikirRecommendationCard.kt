package tgs.app.amal.ui.screen.doa.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.theme.*

@Composable
fun DzikirRecommendationCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = PrimaryGreen
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .background(
                            SecondaryGreen,
                            RoundedCornerShape(50)
                        )
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Outlined.WbSunny,
                        contentDescription = null,
                        tint = SoftGreen,
                        modifier = Modifier.size(14.dp)
                    )

                    Spacer(Modifier.width(4.dp))

                    Text(
                        "REKOMENDASI WAKTU SUBUH",
                        color = SoftGreen,
                        fontSize = 10.sp
                    )
                }

                Spacer(Modifier.weight(1f))

                Icon(
                    Icons.Outlined.AutoAwesome,
                    contentDescription = null,
                    tint = SoftGold
                )
            }

            Column {
                Text(
                    "Dzikir Pagi Al-Ma'tsurat",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    "12 menit • 24 susunan bacaan maktsur",
                    color = SoftGreen.copy(alpha = 0.7f),
                    fontSize = 12.sp
                )
            }

            Text(
                "Lindungi ketentraman jiwa dan awali hari " +
                        "dengan perlindungan penuh berkah serta " +
                        "limpahan ketenangan.",
                color = SoftGreen,
                fontSize = 13.sp,
                lineHeight = 19.sp
            )

            Button(
                onClick = {},
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = SoftGold,
                    contentColor = Color(0xFF392A0E)
                )
            ) {
                Text("Mulai Dzikir Sekarang")

                Spacer(Modifier.width(8.dp))

                Icon(
                    Icons.Outlined.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}