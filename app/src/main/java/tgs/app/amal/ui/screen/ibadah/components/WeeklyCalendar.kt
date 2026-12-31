package tgs.app.amal.ui.screen.ibadah.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.theme.IbadahGold
import tgs.app.amal.ui.theme.IbadahGreen
import tgs.app.amal.ui.theme.IbadahLightGold
import tgs.app.amal.ui.theme.IbadahMint

@Composable
fun WeeklyCalendar() {
    val days = listOf(
        "Sen", "Sel", "Rab", "Kam", "Jum", "Sab", "Aha"
    )

    var selectedDate by remember { mutableIntStateOf(16) }

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "April 2025",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "$selectedDate Syawal 1446 H",
                fontSize = 12.sp,
                color = IbadahGold
            )
        }

        Spacer(Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            days.forEachIndexed { index, day ->
                val date = index + 14

                CalendarDay(
                    day = day,
                    date = date,
                    isSelected = date == selectedDate,
                    isCompleted = date < 16,
                    modifier = Modifier.weight(1f),
                    onClick = { selectedDate = date }
                )
            }
        }
    }
}

@Composable
private fun CalendarDay(
    day: String,
    date: Int,
    isSelected: Boolean,
    isCompleted: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val contentColor = if (isSelected) {
        Color.White
    } else {
        Color.Black
    }

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(
                if (isSelected) IbadahGreen else Color.White
            )
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = day,
            fontSize = 12.sp,
            color = contentColor
        )

        Text(
            text = date.toString(),
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = contentColor
        )

        if (isCompleted) {
            Icon(
                imageVector = Icons.Outlined.CheckCircle,
                contentDescription = null,
                tint = if (isSelected) IbadahMint else IbadahGreen,
                modifier = Modifier.size(14.dp)
            )
        } else {
            Box(
                modifier = Modifier
                    .size(14.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(
                            if (isSelected) IbadahLightGold
                            else Color.LightGray,
                            CircleShape
                        )
                )
            }
        }
    }
}