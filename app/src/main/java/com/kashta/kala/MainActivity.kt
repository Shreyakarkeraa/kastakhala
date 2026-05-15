package com.kashta.kala

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import com.kashta.kala.ui.theme.KashtaKalaTheme
import com.kashta.kala.ui.screens.CatalogScreen
import com.kashta.kala.ui.screens.EstimatorScreen
import com.kashta.kala.ui.screens.QuotesScreen
import com.kashta.kala.ui.screens.PortfolioScreen

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Catalog : Screen("catalog", "Catalog", Icons.Default.Home)
    object Estimator : Screen("estimator", "Estimator", Icons.Default.Star)
    object Quotes : Screen("quotes", "Quotes", Icons.Default.Favorite)
    object Portfolio : Screen("portfolio", "Portfolio", Icons.Default.Person)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KashtaKalaTheme {
                KashtaKalaApp()
            }
        }
    }
}

@Composable
fun KashtaKalaApp() {
    val screens = listOf(Screen.Catalog, Screen.Estimator, Screen.Quotes, Screen.Portfolio)
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Catalog) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                screens.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) },
                        selected = currentScreen == screen,
                        onClick = { currentScreen = screen }
                    )
                }
            }
        }
    ) { innerPadding ->
        when (currentScreen) {
            Screen.Catalog -> CatalogScreen(Modifier.padding(innerPadding))
            Screen.Estimator -> EstimatorScreen(Modifier.padding(innerPadding))
            Screen.Quotes -> QuotesScreen(Modifier.padding(innerPadding))
            Screen.Portfolio -> PortfolioScreen(Modifier.padding(innerPadding))
        }
    }
}