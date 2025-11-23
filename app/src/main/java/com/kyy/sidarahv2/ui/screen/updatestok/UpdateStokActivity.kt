package com.kyy.sidarahv2.ui.screen.updatestok

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.kyy.sidarahv2.ui.screen.updatestok.PengambilanStokScreen
import com.kyy.sidarahv2.ui.theme.SidarahTheme

class PengambilanStokActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SidarahTheme(
                darkTheme = isSystemInDarkTheme()
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {
                    PengambilanStokScreen(
                        onBack = { finish() },
                        onAmbilClick = { kategori, jumlah ->
                            // TODO: Tambahkan logika pengambilan stok
                            finish()
                        },
                        onBatalClick = { finish() }
                    )
                }
            }
        }
    }
}