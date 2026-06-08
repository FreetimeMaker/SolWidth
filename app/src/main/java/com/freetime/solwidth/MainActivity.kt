package com.freetime.solwidth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.window.core.layout.WindowWidthSizeClass
import com.freetime.solwidth.navigation.SolWidthNavKey
import com.freetime.solwidth.ui.screens.*
import com.freetime.solwidth.ui.theme.SolWidthTheme
import com.freetime.solwidth.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SolWidthTheme {
                val app = LocalContext.current.applicationContext as SolWidthApp
                val viewModel: MainViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return MainViewModel(app.preferencesManager, app.sharingManager) as T
                        }
                    }
                )
                MainContent(viewModel)
            }
        }
    }
}

@Composable
fun MainContent(viewModel: MainViewModel) {
    val backStack: NavBackStack<NavKey> = rememberNavBackStack(SolWidthNavKey.Donation)
    val currentKey = backStack.last()
    val adaptiveInfo = currentWindowAdaptiveInfo()
    val showNavRail = adaptiveInfo.windowSizeClass.windowWidthSizeClass != WindowWidthSizeClass.COMPACT
    val isMainScreen = currentKey != SolWidthNavKey.Donation

    Surface(modifier = Modifier.fillMaxSize()) {
        if (showNavRail && isMainScreen) {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail {
                    NavigationRailItem(
                        selected = currentKey == SolWidthNavKey.Dashboard,
                        onClick = { if (currentKey != SolWidthNavKey.Dashboard) backStack.add(SolWidthNavKey.Dashboard) },
                        icon = { Icon(Icons.Rounded.Dashboard, contentDescription = "Dashboard") },
                        label = { Text("Dashboard") }
                    )
                    NavigationRailItem(
                        selected = currentKey == SolWidthNavKey.Analytics,
                        onClick = { if (currentKey != SolWidthNavKey.Analytics) backStack.add(SolWidthNavKey.Analytics) },
                        icon = { Icon(Icons.Rounded.BarChart, contentDescription = "Analytics") },
                        label = { Text("Analytics") }
                    )
                    NavigationRailItem(
                        selected = currentKey == SolWidthNavKey.Rewards,
                        onClick = { if (currentKey != SolWidthNavKey.Rewards) backStack.add(SolWidthNavKey.Rewards) },
                        icon = { Icon(Icons.Rounded.Payments, contentDescription = "Rewards") },
                        label = { Text("Rewards") }
                    )
                    NavigationRailItem(
                        selected = currentKey == SolWidthNavKey.Settings,
                        onClick = { if (currentKey != SolWidthNavKey.Settings) backStack.add(SolWidthNavKey.Settings) },
                        icon = { Icon(Icons.Rounded.Settings, contentDescription = "Settings") },
                        label = { Text("Settings") }
                    )
                }
                NavContent(backStack = backStack, modifier = Modifier.weight(1f), viewModel = viewModel)
            }
        } else {
            Scaffold(
                bottomBar = {
                    if (isMainScreen) {
                        NavigationBar {
                            NavigationBarItem(
                                selected = currentKey == SolWidthNavKey.Dashboard,
                                onClick = { if (currentKey != SolWidthNavKey.Dashboard) backStack.add(SolWidthNavKey.Dashboard) },
                                icon = { Icon(Icons.Rounded.Dashboard, contentDescription = "Dashboard") },
                                label = { Text("Dashboard") }
                            )
                            NavigationBarItem(
                                selected = currentKey == SolWidthNavKey.Analytics,
                                onClick = { if (currentKey != SolWidthNavKey.Analytics) backStack.add(SolWidthNavKey.Analytics) },
                                icon = { Icon(Icons.Rounded.BarChart, contentDescription = "Analytics") },
                                label = { Text("Analytics") }
                            )
                            NavigationBarItem(
                                selected = currentKey == SolWidthNavKey.Rewards,
                                onClick = { if (currentKey != SolWidthNavKey.Rewards) backStack.add(SolWidthNavKey.Rewards) },
                                icon = { Icon(Icons.Rounded.Payments, contentDescription = "Rewards") },
                                label = { Text("Rewards") }
                            )
                            NavigationBarItem(
                                selected = currentKey == SolWidthNavKey.Settings,
                                onClick = { if (currentKey != SolWidthNavKey.Settings) backStack.add(SolWidthNavKey.Settings) },
                                icon = { Icon(Icons.Rounded.Settings, contentDescription = "Settings") },
                                label = { Text("Settings") }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                NavContent(backStack = backStack, modifier = Modifier.padding(innerPadding), viewModel = viewModel)
            }
        }
    }
}

@Composable
fun NavContent(backStack: NavBackStack<NavKey>, modifier: Modifier = Modifier, viewModel: MainViewModel) {
    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                is SolWidthNavKey.Donation -> NavEntry<NavKey>(key) { 
                    DonationScreen(onContinue = { 
                        backStack.add(SolWidthNavKey.Dashboard) 
                    }) 
                }
                is SolWidthNavKey.Dashboard -> NavEntry<NavKey>(key) { DashboardScreen(viewModel) }
                is SolWidthNavKey.Analytics -> NavEntry<NavKey>(key) { AnalyticsScreen(viewModel) }
                is SolWidthNavKey.Rewards -> NavEntry<NavKey>(key) { RewardsScreen(viewModel) }
                is SolWidthNavKey.Settings -> NavEntry<NavKey>(key) { SettingsScreen(viewModel) }
                else -> NavEntry<NavKey>(key) { Text("Unknown") }
            }
        }
    )
}
