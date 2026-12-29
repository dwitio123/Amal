package tgs.app.amal.ui.screen.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Mosque
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.components.AmalCard
import tgs.app.amal.ui.theme.Gold
import tgs.app.amal.ui.theme.PrimaryGreen
import tgs.app.amal.ui.theme.TextPrimary
import tgs.app.amal.ui.theme.TextSecondary

@Composable
fun DailyWisdomCard() {

    AmalCard {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Outlined.Lightbulb,
                contentDescription = null,
                tint = Gold,
                modifier = Modifier.size(20.dp)
            )

            Spacer(Modifier.width(4.dp))

            Text(
                text = "Hikmah Hari Ini",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "Lihat Semua",
                fontSize = 11.sp,
                color = PrimaryGreen,
                modifier = Modifier.clickable { }
            )
        }

        Spacer(Modifier.height(12.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { }
        ) {

            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFE6DED0)),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Outlined.Mosque,
                    contentDescription = "Gambar artikel",
                    tint = Gold,
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(Modifier.width(10.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Adab & Ketenangan Jiwa",
                    fontSize = 10.sp,
                    color = Gold
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = "Menjaga Hati di Tengah Riuhnya Kesibukan Dunia",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 19.sp,
                    color = TextPrimary
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = "3 menit baca • Buya Ammar",
                    fontSize = 11.sp,
                    color = TextSecondary
                )
            }
        }
    }
}