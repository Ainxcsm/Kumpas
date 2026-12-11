
package com.kumpas.mobile.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kumpas.mobile.ui.theme.*
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.kumpas.mobile.R
import com.kumpas.mobile.ui.screens.TranslationScreen
import com.kumpas.mobile.ui.screens.CalibrationScreen
import com.kumpas.mobile.ui.screens.CalibrationMetricsScreen

private enum class KumpasTab(
    val label: String,
    val iconRes: Int
) {
    Translation("Translation", R.drawable.translation_icon),
    Calibration("Calibration", R.drawable.user_calibration_icon),
    Metrics("Calibration metrics", R.drawable.calibration_metrics_icon)
}

@Composable
fun KumpasApp() {
    var selectedTab by remember {
        mutableStateOf(KumpasTab.Translation)
    }

    Scaffold(
        containerColor = BackgroundLight,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Navy)
                    .statusBarsPadding()
                    .height(64.dp)
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.kumpas_logo),
                    contentDescription = "Kumpas Logo",
                    modifier = Modifier.size(30.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "Kumpas",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        },

        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                contentColor = PrimaryPurple
            ) {
                KumpasTab.entries.forEach { tab ->
                    val selected = selectedTab == tab

                    NavigationBarItem(
                        selected = selected,
                        onClick = { selectedTab = tab },
                        icon = {
                            Image(
                                painter = painterResource(id = tab.iconRes),
                                contentDescription = tab.label,
                                modifier = Modifier.size(25.dp),
                                colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(
                                    if (selected) PrimaryPurple else TextSecondary
                                )
                            )
                        },
                        label = {
                            Text(
                                text = tab.label,
                                fontSize = 10.sp,
                                fontWeight = if (selected) {
                                    FontWeight.SemiBold
                                } else {
                                    FontWeight.Normal
                                }
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PrimaryPurple,
                            selectedTextColor = PrimaryPurple,
                            indicatorColor = LightPurple,
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary
                        )
                    )
                }
            }
        }

    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(BackgroundLight)
        ) {
            when (selectedTab) {
                KumpasTab.Translation -> TranslationScreen()

                KumpasTab.Calibration -> CalibrationScreen()

                KumpasTab.Metrics -> CalibrationMetricsScreen()
            }
        }
    }
}

@Composable
private fun PlaceholderScreen(title: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            color = TextSecondary
        )
    }
}
