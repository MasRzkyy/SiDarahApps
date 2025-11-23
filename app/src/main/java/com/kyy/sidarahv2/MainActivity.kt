package com.kyy.sidarahv2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.kyy.sidarahv2.ui.screen.welcome.*
import com.kyy.sidarahv2.ui.theme.SidarahTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SidarahTheme {
        // Langsung buka WelcomeActivity
        startActivity(Intent(this, WelcomeActivity::class.java))

        // Tutup MainActivity agar tidak kembali ke sini
        finish()
            }
        }
    }
}
