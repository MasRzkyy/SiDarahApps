package com.kyy.sidarahv2.ui.screen.mainapp

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.kyy.sidarahv2.R
import com.kyy.sidarahv2.ui.theme.components.ExpenseChartComponent
import com.kyy.sidarahv2.ui.theme.components.StockChartComponent
import com.kyy.sidarahv2.ui.theme.components.StatCardRow
import com.kyy.sidarahv2.ui.theme.components.AppDrawerContent

import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(navController: NavController) { // Ganti nama fungsi
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet(drawerState = drawerState) {
                Box(
                    modifier = Modifier.widthIn(min = 200.dp, max = 240.dp)
                ) {

                    AppDrawerContent(
                        navController = navController,
                        onDrawerClose = {
                            scope.launch { drawerState.close()
                            }
                        }
                    )
                }
            }
        },
        drawerState = drawerState,
        gesturesEnabled = true
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_login),
                                contentDescription = "Logo",
                                tint = Color.Unspecified,
                                modifier = Modifier.size(24.dp)
                            )
                            Text(
                                text = "Si Darah",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            },
            containerColor = Color(0xFFF0F0F0)
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start
            ) {
                // Gunakan komponen StockChartComponent
                StockChartComponent()

                Spacer(modifier = Modifier.height(24.dp))

                // Gunakan komponen ExpenseChartComponent
                ExpenseChartComponent()

                Spacer(modifier = Modifier.height(24.dp))

                // Gunakan komponen StatCardRow
                StatCardRow()
            }
        }
    }
}