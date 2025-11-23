package com.kyy.sidarahv2.ui.screen.addstok

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.kyy.sidarahv2.ui.theme.SidarahTheme // Sesuaikan dengan nama theme Anda

class TambahStokActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SidarahTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TambahStokScreen(
                        onBack = { finish() },
                        onTambahClick = { kategori, jumlah ->
                            // TODO: Handle simpan data
                            // Contoh:
                            // viewModel.tambahStok(kategori, jumlah)
                            // finish()
                        },
                        onCancelClick = { finish() }
                    )
                }
            }
        }
    }
}