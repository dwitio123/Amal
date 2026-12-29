package tgs.app.amal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import tgs.app.amal.ui.screen.home.HomeScreen
import tgs.app.amal.ui.theme.AmalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmalTheme {
                HomeScreen()
            }
        }
    }
}