package com.kyy.sidarahv2.ui.theme.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDrawer(
    navController: NavController,
    drawerContent: @Composable () -> Unit // Konten utama layar (Scaffold)
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet(drawerState = drawerState) {
                Box(
                    modifier = Modifier
                        .widthIn(min = 200.dp, max = 240.dp)
                        .fillMaxSize()
                ) {
                    AppDrawerContent(
                        navController = navController,
                        onDrawerClose = {
                            scope.launch { drawerState.close() }
                        }
                    )
                }
            }
        },
        drawerState = drawerState,
        gesturesEnabled = true
    ) {
        // Render konten utama yang dilewatkan sebagai parameter
        drawerContent()
    }
}