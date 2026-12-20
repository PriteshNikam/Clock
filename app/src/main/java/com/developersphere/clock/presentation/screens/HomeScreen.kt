package com.developersphere.clock.presentation.screens

import android.content.res.Resources
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.developersphere.clock.presentation.common_compose.CommonBottomAppBar
import com.developersphere.clock.presentation.navigation.AppNavHost
import com.developersphere.clock.ui.theme.BackGroundColor

@Composable
fun HomeScreen() {
    val navController = rememberNavController()
    Scaffold(
        containerColor = BackGroundColor,
        bottomBar = {
            CommonBottomAppBar(navController)
        }
    ) {
        Box(modifier = Modifier.padding(it)){
            AppNavHost(navController)
        }
    }
}

@Preview
@Composable
fun PreviewHomeScreen() {
    HomeScreen()
}