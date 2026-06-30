package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                LuminousApp()
            }
        }
    }
}

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Onboarding : Screen("onboarding", "Onboarding", Icons.Filled.Home)
    object Login : Screen("login", "Login", Icons.Filled.Home)
    object Home : Screen("home", "Home", Icons.Filled.Home)
    object Location : Screen("location", "Location", Icons.Filled.LocationOn)
    object Family : Screen("family", "Family", Icons.Filled.Group)
    object Profile : Screen("profile", "Profile", Icons.Filled.Person)
    object AppManagement : Screen("app_management", "App Management", Icons.Filled.Home)
    object ScreenTime : Screen("screen_time", "Screen Time", Icons.Filled.Home)
    object Notifications : Screen("notifications", "Notifications", Icons.Filled.Home)
    object DevicePermissions : Screen("device_permissions", "Device Permissions", Icons.Filled.Home)
    object ContentSecurity : Screen("content_security", "Content Security", Icons.Filled.Home)
    object RemoteCamera : Screen("remote_camera", "Remote Camera", Icons.Filled.Home)
    object NotificationSettings : Screen("notification_settings", "Notification Settings", Icons.Filled.Home)
}

val bottomNavItems = listOf(
    Screen.Home,
    Screen.Location,
    Screen.Family,
    Screen.Profile
)

@Composable
fun LuminousApp() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination
            val currentRoute = currentDestination?.route

            // Show bottom bar only on main tabs
            if (bottomNavItems.any { it.route == currentRoute }) {
                NavigationBar {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.label) },
                            label = { Text(screen.label) },
                            selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Onboarding.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Onboarding.route) { OnboardingScreen(navController) }
            composable(Screen.Login.route) { LoginScreen(navController) }
            composable(Screen.Home.route) { DashboardScreen(navController) }
            composable(Screen.Location.route) { PlaceholderScreen("Location", navController) }
            composable(Screen.Family.route) { PlaceholderScreen("Family", navController) }
            composable(Screen.Profile.route) { ProfileScreen(navController) }
            composable(Screen.AppManagement.route) { AppManagementScreen(navController) }
            composable(Screen.ScreenTime.route) { ScreenTimeScreen(navController) }
            composable(Screen.Notifications.route) { PlaceholderScreen("Notifications", navController) }
            composable(Screen.DevicePermissions.route) { DevicePermissionsScreen(navController) }
            composable(Screen.ContentSecurity.route) { ContentSecurityScreen(navController) }
            composable(Screen.RemoteCamera.route) { RemoteCameraScreen(navController) }
            composable(Screen.NotificationSettings.route) { NotificationSettingsScreen(navController) }
            composable("generic_detail/{title}") { backStackEntry ->
                val title = backStackEntry.arguments?.getString("title") ?: "Detail"
                PlaceholderScreen(title, navController)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceholderScreen(title: String, navController: NavController? = null) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (navController != null && title != "Location" && title != "Family") {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(Icons.Filled.ArrowBackIosNew, contentDescription = "Back")
                        }
                    }
                }
            )
        }
    ) { padding ->
        androidx.compose.foundation.layout.Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("This is the $title screen.")
        }
    }
}
