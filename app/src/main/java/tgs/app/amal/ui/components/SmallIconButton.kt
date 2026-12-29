package tgs.app.amal.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tgs.app.amal.ui.theme.AmalTheme
import tgs.app.amal.ui.theme.PrimaryGreen
import tgs.app.amal.ui.theme.SoftGreen

@Composable
fun SmallIconButton(
    icon: ImageVector,
    description: String
) {
    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(SoftGreen)
            .clickable { },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            tint = PrimaryGreen,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SmallIconButtonPreview() {
    AmalTheme {
        SmallIconButton(
            icon = Icons.Outlined.BookmarkBorder,
            description = "Simpan"
        )
    }
}