
package com.kyy.sidarahv2.ui.screen.profile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.kyy.sidarahv2.ui.screen.profile.ProfileDetailScreen
import com.kyy.sidarahv2.ui.theme.SidarahTheme

class ProfileDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SidarahTheme(
                darkTheme = isSystemInDarkTheme()
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {
                    ProfileDetailScreen(
                        onBack = { finish() }
                    )
                }
            }
        }
    }
}