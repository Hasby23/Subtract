package com.example.subtract.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Subscriptions
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Subscriptions
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem<T : Any>(
    val label: String,
    val route: T,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(
        label = "Dashboard",
        route = DashboardRoute,
        selectedIcon = Icons.Rounded.Dashboard,
        unselectedIcon = Icons.Outlined.Dashboard
    ),
    BottomNavItem(
        label = "Subscriptions",
        route = AllSubscriptionsRoute,
        selectedIcon = Icons.Rounded.Subscriptions,
        unselectedIcon = Icons.Outlined.Subscriptions
    )
)