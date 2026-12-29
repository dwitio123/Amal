package tgs.app.amal.ui.screen.home.components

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
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tgs.app.amal.ui.components.AmalCard
import tgs.app.amal.ui.theme.AmalTheme
import tgs.app.amal.ui.theme.Gold
import tgs.app.amal.ui.theme.PrimaryGreen
import tgs.app.amal.ui.theme.SoftGold
import tgs.app.amal.ui.theme.SoftGreen
import tgs.app.amal.ui.theme.TextPrimary
import tgs.app.amal.ui.theme.TextSecondary

@Composable
fun GreetingCard() {

    AmalCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Outlined.LocationOn,
                contentDescription = null,
                tint = Gold,
                modifier = Modifier.size(18.dp)
            )

            Spacer(Modifier.width(4.dp))

            Text(
                text = "Jakarta Selatan,\nIndonesia",
                fontSize = 11.sp,
                color = TextSecondary,
                modifier = Modifier.weight(1f)
            )

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SoftGreen
            ) {
                Text(
                    text = "● Menuju Ashar • 15:18",
                    modifier = Modifier.padding(
                        horizontal = 10.dp,
                        vertical = 6.dp
                    ),
                    fontSize = 10.sp,
                    color = PrimaryGreen
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Ahlan wa Sahlan,",
                    fontSize = 12.sp,
                    color = TextSecondary
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = "Assalamu'alaikum,\nAhmad",
                    fontSize = 22.sp,
                    lineHeight = 28.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PrimaryGreen
                )
            }

            Surface(
                color = SoftGold,
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = "42 mnt\nlagi",
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 5.dp
                    ),
                    fontSize = 11.sp,
                    color = TextPrimary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GreetingCardPreview() {
    AmalTheme {
        GreetingCard()
    }
}