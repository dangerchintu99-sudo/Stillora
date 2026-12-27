package com.stillora.camera.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.stillora.camera.ui.screens.CameraCoachScreen
import com.stillora.camera.ui.screens.FilmLabScreen
import com.stillora.camera.ui.screens.LibraryScreen
import com.stillora.camera.ui.screens.ProCameraScreen
import com.stillora.camera.ui.screens.SettingsScreen

sealed class StilloraDestination(val route: String, val label: String, val icon: @Composable () -> Unit) {
    object CameraCoach : StilloraDestination("camera_coach", "Coach", { CameraCoachIcon() })
    object ProCamera : StilloraDestination("pro_camera", "Pro", { ProCameraIcon() })
    object FilmLab : StilloraDestination("film_lab", "Lab", { FilmLabIcon() })
    object Library : StilloraDestination("library", "Library", { LibraryIcon() })
    object Settings : StilloraDestination("settings", "Settings", { SettingsIcon() })
}

@Composable
fun StilloraNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = StilloraDestination.CameraCoach.route
) {
    NavHost(navController, startDestination) {
        composable(StilloraDestination.CameraCoach.route) {
            CameraCoachScreen(onNavigate = { destination ->
                navController.navigate(destination.route) { popUpTo(StilloraDestination.CameraCoach.route) { inclusive = false } }
            })
        }
        composable(StilloraDestination.ProCamera.route) {
            ProCameraScreen(onNavigate = { destination ->
                navController.navigate(destination.route) { popUpTo(StilloraDestination.ProCamera.route) { inclusive = false } }
            })
        }
        composable(StilloraDestination.FilmLab.route) {
            FilmLabScreen(onNavigate = { destination ->
                navController.navigate(destination.route) { popUpTo(StilloraDestination.FilmLab.route) { inclusive = false } }
            })
        }
        composable(StilloraDestination.Library.route) {
            LibraryScreen(onNavigate = { destination ->
                navController.navigate(destination.route) { popUpTo(StilloraDestination.Library.route) { inclusive = false } }
            })
        }
        composable(StilloraDestination.Settings.route) {
            SettingsScreen(onNavigate = { destination ->
                navController.navigate(destination.route) { popUpTo(StilloraDestination.Settings.route) { inclusive = false } }
            })
        }
    }
}

// Navigation icons
@Composable
fun CameraCoachIcon() {
    androidx.compose.material3.Icon(
        imageVector = androidx.compose.material.icons.Icons.Filled.AutoAwesome,
        contentDescription = "Camera Coach",
        modifier = androidx.compose.ui.Modifier.size(24.dp),
        tint = androidx.compose.material3.MaterialTheme.colorScheme.onSurface
    )
}

@Composable
fun ProCameraIcon() {
    androidx.compose.material3.Icon(
        imageVector = androidx.compose.material.icons.Icons.Filled.CameraAlt,
        contentDescription = "Pro Camera",
        modifier = androidx.compose.ui.Modifier.size(24.dp),
        tint = androidx.compose.material3.MaterialTheme.colorScheme.onSurface
    )
}

@Composable
fun FilmLabIcon() {
    androidx.compose.material3.Icon(
        imageVector = androidx.compose.material.icons.Icons.Filled.Palette,
        contentDescription = "Film Lab",
        modifier = androidx.compose.ui.Modifier.size(24.dp),
        tint = androidx.compose.material3.MaterialTheme.colorScheme.onSurface
    )
}

@Composable
fun LibraryIcon() {
    androidx.compose.material3.Icon(
        imageVector = androidx.compose.material.icons.Icons.Filled.PhotoLibrary,
        contentDescription = "Library",
        modifier = androidx.compose.ui.Modifier.size(24.dp),
        tint = androidx.compose.material3.MaterialTheme.colorScheme.onSurface
    )
}

@Composable
fun SettingsIcon() {
    androidx.compose.material3.Icon(
        imageVector = androidx.compose.material.icons.Icons.Filled.Settings,
        contentDescription = "Settings",
        modifier = androidx.compose.ui.Modifier.size(24.dp),
        tint = androidx.compose.material3.MaterialTheme.colorScheme.onSurface
    )
}