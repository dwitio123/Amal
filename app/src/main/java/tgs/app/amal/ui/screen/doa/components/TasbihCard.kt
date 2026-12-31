package tgs.app.amal.ui.screen.doa.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.TouchApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.theme.*

@Composable
fun TasbihCard() {
    var count by remember { mutableIntStateOf(33) }
    val target = 100

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(SoftGreen, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Outlined.TouchApp,
                        contentDescription = null,
                        tint = PrimaryGreen
                    )
                }

                Spacer(Modifier.width(8.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "Tasbih Ringkas",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp
                    )

                    Text(
                        "Lafadz Harian",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }

                TextButton(onClick = { count = 0 }) {
                    Icon(
                        Icons.Outlined.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = TextSecondary
                    )

                    Spacer(Modifier.width(4.dp))

                    Text(
                        "Reset",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        SoftGreen,
                        RoundedCornerShape(8.dp)
                    )
                    .padding(12.dp)
            ) {
                Text(
                    "WIRID BERJALAN",
                    color = Gold,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Subhanallah wa bihamdih",
                        modifier = Modifier.weight(1f),
                        color = PrimaryGreen,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Column(
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(
                            "Target $target",
                            fontSize = 12.sp
                        )

                        Row(
                            verticalAlignment = Alignment.Bottom
                        ) {
                            Text(
                                "$count",
                                color = PrimaryGreen,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                "/$target",
                                color = TextSecondary,
                                fontSize = 16.sp
                            )
                        }
                    }
                }

                Text(
                    "Maha Suci Allah dan segala puji bagi-Nya",
                    color = TextSecondary,
                    fontSize = 12.sp,
                    fontStyle = FontStyle.Italic
                )
            }

            Button(
                onClick = {
                    if (count < target) count++
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryGreen
                )
            ) {
                Icon(
                    Icons.Outlined.AddCircleOutline,
                    contentDescription = null
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    if (count == target) {
                        "Target Tercapai"
                    } else {
                        "Sentuh untuk Menghitung"
                    }
                )
            }
        }
    }
}