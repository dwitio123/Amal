package tgs.app.amal.ui.screen.ibadah.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.theme.*

enum class PrayerStatus {
    COMPLETED,
    CURRENT,
    UPCOMING,
    SUNRISE
}

@Composable
fun PrayerScheduleSection() {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Jadwal Shalat Hari Ini",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "WIB (+07:00)",
                fontSize = 12.sp
            )
        }

        PrayerScheduleCard(
            name = "Subuh",
            time = "04:36",
            icon = Icons.Outlined.WbTwilight,
            status = PrayerStatus.COMPLETED
        )

        PrayerScheduleCard(
            name = "Terbit / Syuruq",
            time = "05:51",
            icon = Icons.Outlined.WbSunny,
            status = PrayerStatus.SUNRISE
        )

        PrayerScheduleCard(
            name = "Dzuhur",
            time = "11:54",
            icon = Icons.Outlined.WbSunny,
            status = PrayerStatus.COMPLETED
        )

        PrayerScheduleCard(
            name = "Ashar",
            time = "15:18",
            icon = Icons.Outlined.WbSunny,
            status = PrayerStatus.CURRENT
        )

        PrayerScheduleCard(
            name = "Maghrib",
            time = "17:53",
            icon = Icons.Outlined.WbTwilight,
            status = PrayerStatus.UPCOMING
        )

        PrayerScheduleCard(
            name = "Isya",
            time = "19:03",
            icon = Icons.Outlined.DarkMode,
            status = PrayerStatus.UPCOMING
        )
    }
}

@Composable
fun PrayerScheduleCard(
    name: String,
    time: String,
    icon: ImageVector,
    status: PrayerStatus
) {
    var isCompleted by remember(status) {
        mutableStateOf(status == PrayerStatus.COMPLETED)
    }

    val isCurrent = status == PrayerStatus.CURRENT && !isCompleted
    val isSunrise = status == PrayerStatus.SUNRISE

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCurrent || isSunrise) {
                IbadahLightGreen
            } else {
                Color.White
            }
        ),
        elevation = CardDefaults.cardElevation(
            if (isCurrent) 3.dp else 0.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (isCurrent) IbadahGreen
                        else IbadahLightGreen
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = when {
                        isCurrent -> Color.White
                        isSunrise -> IbadahGold
                        else -> IbadahGreen
                    }
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = if (isCurrent) "$name •" else name,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Medium
                )

                Text(
                    text = time,
                    fontSize = 14.sp,
                    fontWeight = if (isCurrent) {
                        FontWeight.Bold
                    } else {
                        FontWeight.Normal
                    }
                )
            }

            when {
                isCompleted -> {
                    Surface(
                        color = IbadahMint,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "✓ Selesai",
                            fontSize = 12.sp,
                            modifier = Modifier.padding(
                                horizontal = 12.dp,
                                vertical = 5.dp
                            )
                        )
                    }
                }

                isCurrent -> {
                    Surface(
                        onClick = { isCompleted = true },
                        color = IbadahGreen,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "□ Tandai",
                            color = Color.White,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(
                                horizontal = 12.dp,
                                vertical = 7.dp
                            )
                        )
                    }
                }

                else -> {
                    Text(
                        text = if (isSunrise) {
                            "Batas Subuh"
                        } else {
                            "Mendatang"
                        },
                        fontSize = 12.sp
                    )
                }
            }

            if (!isSunrise) {
                Spacer(Modifier.width(12.dp))

                Icon(
                    imageVector = when {
                        isCompleted -> Icons.Outlined.NotificationsOff
                        isCurrent -> Icons.Outlined.NotificationsActive
                        else -> Icons.Outlined.VolumeUp
                    },
                    contentDescription = "Notifikasi",
                    tint = when {
                        isCompleted -> Color.LightGray
                        isCurrent -> IbadahGold
                        else -> IbadahGreen
                    },
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}