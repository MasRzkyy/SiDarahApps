package com.kyy.sidarahv2.ui.screen.welcome

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.kyy.sidarahv2.ui.screen.login.*
import com.kyy.sidarahv2.ui.screen.register.RegisterActivity
import com.kyy.sidarahv2.ui.theme.SidarahTheme

class WelcomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SidarahTheme() {
            WelcomeScreen(
            onLoginClick = {
                startActivity(Intent(this, LoginActivity::class.java))
            },
            onRegisterClick = {
                startActivity(Intent(this, RegisterActivity::class.java))
            }
        )
            }
        }
    }
}
