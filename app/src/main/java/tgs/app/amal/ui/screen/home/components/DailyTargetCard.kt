package tgs.app.amal.ui.screen.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Mosque
import androidx.compose.material.icons.outlined.Timelapse
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.components.AmalCard
import tgs.app.amal.ui.theme.AmalTheme
import tgs.app.amal.ui.theme.Gold
import tgs.app.amal.ui.theme.PrimaryGreen
import tgs.app.amal.ui.theme.SecondaryGreen
import tgs.app.amal.ui.theme.SoftGold
import tgs.app.amal.ui.theme.SoftGreen
import tgs.app.amal.ui.theme.TextPrimary
import tgs.app.amal.ui.theme.TextSecondary

@Composable
fun DailyTargetCard() {

    AmalCard {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Target Amal Harian",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )

                Text(
                    text = "Istiqomah di jalan kebaikan", fontSize = 12.sp, color = TextSecondary
                )
            }

            Text(
                text = "4", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen
            )

            Text(
                text = "/5 Selesai", fontSize = 11.sp, color = TextSecondary
            )
        }

        Spacer(Modifier.height(14.dp))

        LinearProgressIndicator(
            progress = { 0.8f },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape),
            color = PrimaryGreen,
            trackColor = SoftGreen
        )

        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween
        ) {

            TargetItem(
                icon = Icons.Outlined.Mosque,
                title = "Shalat Wajib",
                subtitle = "4/5",
                background = PrimaryGreen,
                iconColor = Color.White
            )

            TargetItem(
                icon = Icons.Outlined.MenuBook,
                title = "Tilawah",
                subtitle = "Juz 15",
                background = SecondaryGreen,
                iconColor = Color.White
            )

            TargetItem(
                icon = Icons.Outlined.Timelapse,
                title = "Dzikir",
                subtitle = "Petang",
                background = SoftGold,
                iconColor = Gold
            )

            TargetItem(
                icon = Icons.Outlined.VolunteerActivism,
                title = "Doa Harian",
                subtitle = "2 Selesai",
                background = SoftGreen,
                iconColor = PrimaryGreen
            )
        }
    }
}

@Composable
fun TargetItem(
    icon: ImageVector, title: String, subtitle: String, background: Color, iconColor: Color
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { }) {

        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(background),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconColor,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = title, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = TextPrimary
        )

        Spacer(Modifier.height(2.dp))

        Text(
            text = subtitle, fontSize = 11.sp, color = TextSecondary
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DailyTargetCardPreview() {
    AmalTheme {
        DailyTargetCard()
    }
}