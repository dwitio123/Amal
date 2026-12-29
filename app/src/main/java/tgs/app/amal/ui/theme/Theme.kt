package tgs.app.amal.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = PrimaryGreen,
    onPrimary = Color.White,
    primaryContainer = SoftGreen,
    onPrimaryContainer = PrimaryGreen,

    secondary = SecondaryGreen,
    onSecondary = Color.White,
    secondaryContainer = SoftGreen,
    onSecondaryContainer = SecondaryGreen,

    tertiary = Gold,
    onTertiary = Color.White,
    tertiaryContainer = SoftGold,
    onTertiaryContainer = TextPrimary,

    background = BackgroundMint,
    onBackground = TextPrimary,

    surface = Color.White,
    onSurface = TextPrimary,

    surfaceVariant = SoftGreen,
    onSurfaceVariant = TextSecondary,

    outline = Color(0xFFB5C9BF),

    error = Color(0xFFBA1A1A),
    onError = Color.White
)

@Composable
fun AmalTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}