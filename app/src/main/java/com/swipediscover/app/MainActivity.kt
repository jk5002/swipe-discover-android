package com.swipediscover.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.swipediscover.app.ui.screen.DiscoverScreen
import com.swipediscover.app.ui.screen.LandingScreen
import com.swipediscover.app.ui.screen.ProfileScreen
import com.swipediscover.app.ui.screen.SettingsScreen
import com.swipediscover.app.ui.screen.TripBoardScreen
import com.swipediscover.app.ui.theme.Indigo
import com.swipediscover.app.ui.theme.Slate
import com.swipediscover.app.ui.theme.SwipeDiscoverTheme
import com.swipediscover.app.viewmodel.AppViewModel

sealed class Screen(val route: String) {
    object Landing : Screen("landing")
    object Discover : Screen("discover")
    object TripBoard : Screen("trip_board")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
}

data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val icon: ImageVector
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val appViewModel: AppViewModel = viewModel()
            val isDarkTheme by appViewModel.isDarkTheme.collectAsState()
            SwipeDiscoverTheme(darkTheme = isDarkTheme) {
                SwipeDiscoverApp(viewModel = appViewModel)
            }
        }
    }
}

@Composable
fun SwipeDiscoverApp(viewModel: AppViewModel) {
    val navController = rememberNavController()
    val isAuthenticated by viewModel.isAuthenticated.collectAsState()

    val bottomNavItems = listOf(
        BottomNavItem(Screen.Discover, "Discover", Icons.Filled.Explore),
        BottomNavItem(Screen.TripBoard, "Trip Board", Icons.Filled.Favorite),
        BottomNavItem(Screen.Profile, "Profile", Icons.Filled.Person)
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = isAuthenticated && currentDestination?.route in listOf(
        Screen.Discover.route,
        Screen.TripBoard.route,
        Screen.Profile.route
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 8.dp
                    ) {
                        bottomNavItems.forEach { item ->
                            val selected = currentDestination?.hierarchy?.any {
                                it.route == item.screen.route
                            } == true

                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(item.screen.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = item.icon,
                                        contentDescription = item.label,
                                        modifier = Modifier.size(22.dp)
                                    )
                                },
                                label = {
                                    Text(
                                        text = item.label,
                                        fontSize = 11.sp,
                                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Indigo,
                                    selectedTextColor = Indigo,
                                    unselectedIconColor = Slate,
                                    unselectedTextColor = Slate,
                                    indicatorColor = Indigo.copy(alpha = 0.12f)
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                NavHost(
                    navController = navController,
                    startDestination = if (isAuthenticated) Screen.Discover.route else Screen.Landing.route
                ) {
                    composable(Screen.Landing.route) {
                        LandingScreen(
                            onGoogleSignIn = {
                                viewModel.signInWithGoogle()
                                navController.navigate(Screen.Discover.route) {
                                    popUpTo(Screen.Landing.route) { inclusive = true }
                                }
                            },
                            onEmailRegister = {
                                viewModel.registerWithEmail()
                                navController.navigate(Screen.Discover.route) {
                                    popUpTo(Screen.Landing.route) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(Screen.Discover.route) {
                        DiscoverScreen(viewModel = viewModel)
                    }

                    composable(Screen.TripBoard.route) {
                        TripBoardScreen(viewModel = viewModel)
                    }

                    composable(Screen.Profile.route) {
                        ProfileScreen(
                            viewModel = viewModel,
                            onNavigateToSettings = {
                                navController.navigate(Screen.Settings.route)
                            },
                            onSignOut = {
                                navController.navigate(Screen.Landing.route) {
                                    popUpTo(0) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(Screen.Settings.route) {
                        SettingsScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
