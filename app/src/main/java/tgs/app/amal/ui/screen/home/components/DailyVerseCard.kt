package tgs.app.amal.ui.screen.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.PlayCircleOutline
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.components.AmalCard
import tgs.app.amal.ui.components.SmallIconButton
import tgs.app.amal.ui.theme.Gold
import tgs.app.amal.ui.theme.PrimaryGreen
import tgs.app.amal.ui.theme.SoftGreen
import tgs.app.amal.ui.theme.TextPrimary

@Composable
fun DailyVerseCard() {

    AmalCard {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(16.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Gold)
            )

            Spacer(Modifier.width(6.dp))

            Text(
                text = "Ayat Pilihan Hari Ini",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                modifier = Modifier.weight(1f)
            )

            Surface(
                color = SoftGreen,
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    text = "QS. Al-Insyirah [94:6]",
                    modifier = Modifier.padding(5.dp),
                    fontSize = 10.sp,
                    color = PrimaryGreen
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(SoftGreen)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "إِنَّ مَعَ الْعُسْرِ يُسْرًا",
                fontSize = 28.sp,
                lineHeight = 42.sp,
                color = PrimaryGreen,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "\"Sesungguhnya bersama kesulitan ada kemudahan.\"",
                fontSize = 14.sp,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center,
                color = TextPrimary
            )
        }

        Spacer(Modifier.height(12.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Outlined.PlayCircleOutline,
                contentDescription = "Putar murottal",
                tint = PrimaryGreen,
                modifier = Modifier.size(20.dp)
            )

            Spacer(Modifier.width(6.dp))

            Text(
                text = "Dengarkan Murottal",
                fontSize = 12.sp,
                color = PrimaryGreen,
                modifier = Modifier.weight(1f)
            )

            SmallIconButton(
                icon = Icons.Outlined.BookmarkBorder,
                description = "Simpan"
            )

            Spacer(Modifier.width(6.dp))

            SmallIconButton(
                icon = Icons.Outlined.Share,
                description = "Bagikan"
            )
        }
    }
}