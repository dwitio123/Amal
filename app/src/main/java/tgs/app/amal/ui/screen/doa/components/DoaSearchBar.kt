package tgs.app.amal.ui.screen.doa.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import tgs.app.amal.ui.theme.*

@Composable
fun DoaSearchBar() {
    var query by remember { mutableStateOf("") }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.weight(1f),
            placeholder = {
                Text("Cari doa atau dzikir...")
            },
            leadingIcon = {
                Icon(Icons.Outlined.Search, null)
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = PrimaryGreen,
                unfocusedBorderColor = Color.Transparent
            )
        )

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color.White
        ) {
            IconButton(
                onClick = {},
                modifier = Modifier.size(52.dp)
            ) {
                Icon(
                    Icons.Outlined.BookmarkBorder,
                    contentDescription = "Doa favorit",
                    tint = Gold
                )
            }
        }
    }
}