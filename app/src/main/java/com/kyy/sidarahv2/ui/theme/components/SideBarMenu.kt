package com.kyy.sidarahv2.ui.theme.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import android.content.Intent
import com.kyy.sidarahv2.ui.screen.addstok.TambahStokActivity
import com.kyy.sidarahv2.ui.screen.updatestok.PengambilanStokActivity
import androidx.compose.ui.platform.LocalContext
import com.kyy.sidarahv2.ui.screen.profile.ProfileDetailActivity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDrawerContent(
    navController: NavController,
    onDrawerClose: () -> Unit // Callback untuk menutup drawer
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Header Drawer
        Text(
            text = "Menu",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface, // Gunakan warna tema
            modifier = Modifier.padding(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Menu Item 1: Home
        DrawerMenuItem(
            icon = Icons.Filled.Home,
            label = "Home",
            onClick = {
                navController.navigate("mainapp") {
                    popUpTo("mainapp") { inclusive = true }
                }
                onDrawerClose() // Tutup drawer setelah navigasi
            }
        )

        // Menu Item 2: Profile
        DrawerMenuItem(
            icon = Icons.Filled.Person,
            label = "Profile",
            onClick = {
                val intent = Intent(context, ProfileDetailActivity::class.java)
                context.startActivity(intent)
                onDrawerClose()
            }
        )

        // Menu Item 3: Settings
        DrawerMenuItem(
            icon = Icons.Filled.Settings,
            label = "Tambah Stok Darah",
            onClick = {
                val intent = Intent(context, TambahStokActivity::class.java)
                context.startActivity(intent)
                onDrawerClose()
            }
        )

        DrawerMenuItem(
            icon = Icons.Filled.Settings,
            label = "Ambil Stok Darah",
            onClick = {
                val intent = Intent(context, PengambilanStokActivity::class.java)
                context.startActivity(intent)
                onDrawerClose()
            }
        )

        Spacer(modifier = Modifier.weight(1f)) // Dorong item ke bawah

        Divider() // Garis pemisah sebelum logout

        // Logout
        DrawerMenuItem(
            icon = Icons.Filled.ExitToApp,
            label = "Logout",
            onClick = {
                navController.navigate("welcome") {
                    popUpTo("mainapp") { inclusive = true }
                }
                onDrawerClose()
            },
            isDangerous = true
        )
    }
}