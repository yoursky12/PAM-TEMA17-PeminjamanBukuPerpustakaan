package com.example.pertemuan7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.pertemuan7.data.DriverFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(
                driverFactory = DriverFactory(applicationContext),
                geminiApiKey = BuildConfig.GEMINI_API_KEY,
            )
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}
