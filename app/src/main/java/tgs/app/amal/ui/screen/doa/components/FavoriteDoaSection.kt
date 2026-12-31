package tgs.app.amal.ui.screen.doa.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.StarBorder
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
fun FavoriteDoaSection() {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Outlined.StarBorder,
                contentDescription = null,
                tint = Gold,
                modifier = Modifier.size(20.dp)
            )

            Spacer(Modifier.width(6.dp))

            Text(
                "Doa Favorit Tersimpan",
                color = PrimaryGreen,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )

            TextButton(onClick = {}) {
                Text("Kelola (3)", color = Gold)
            }
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FavoriteDoaCard(
                    category = "Keluarga",
                    title = "Rabbana hablana min azwajina",
                    description = "Penyejuk hati keluarga sakinah",
                    source = "Al-Furqan: 74",
                    categoryColor = SoftGold
                )
            }

            item {
                FavoriteDoaCard(
                    category = "Perlindungan",
                    title = "Bismillahil ladzi la yadhurru",
                    description = "Doa memohon perlindungan",
                    source = "HR. Abu Dawud",
                    categoryColor = SoftGreen
                )
            }
        }
    }
}

@Composable
private fun FavoriteDoaCard(
    category: String,
    title: String,
    description: String,
    source: String,
    categoryColor: Color
) {
    Card(
        modifier = Modifier.width(260.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    category,
                    modifier = Modifier
                        .background(
                            categoryColor,
                            RoundedCornerShape(50)
                        )
                        .padding(horizontal = 8.dp, vertical = 3.dp),
                    fontSize = 11.sp
                )

                Spacer(Modifier.weight(1f))

                Icon(
                    Icons.Outlined.BookmarkBorder,
                    contentDescription = null,
                    tint = Gold,
                    modifier = Modifier.size(18.dp)
                )
            }

            Text(
                title,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )

            Text(
                description,
                color = TextSecondary,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(4.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    source,
                    color = TextSecondary,
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    Icons.Outlined.ChevronRight,
                    contentDescription = null,
                    tint = PrimaryGreen
                )
            }
        }
    }
}