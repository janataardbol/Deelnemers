package be.janataardbol.deelnemers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import be.janataardbol.deelnemers.ui.DeelnemersScreen
import be.janataardbol.deelnemers.ui.theme.DeelnemersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DeelnemersTheme {
                DeelnemersScreen()
            }
        }
    }
}
