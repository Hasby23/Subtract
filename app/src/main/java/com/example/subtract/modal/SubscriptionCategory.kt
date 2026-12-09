package com.example.subtract.modal

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Subscriptions
import androidx.compose.material.icons.rounded.Work
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class SubscriptionCategory(
    val label: String,
    val icon: ImageVector,
    val badgeBg: Color,
    val badgeFg: Color,
) {
    ENTERTAINMENT(
        label = "Entertainment",
        icon = Icons.Rounded.Subscriptions,
        badgeBg = Color(0xFFF5F3FF),
        badgeFg = Color(0xFF7C3AED),
    ),
    PRODUCTIVITY(
        label = "Productivity",
        icon = Icons.Rounded.Work,
        badgeBg = Color(0xFFEFF6FF),
        badgeFg = Color(0xFF2563EB),
    ),
    HEALTH(
        label = "Health",
        icon = Icons.Rounded.Favorite,
        badgeBg = Color(0xFFFFE4E6),
        badgeFg = Color(0xFFE11D48),
    ),
    OTHER(
        label = "Other",
        icon = Icons.Rounded.Category,
        badgeBg = Color(0xFFF1F5F9),
        badgeFg = Color(0xFF475569),
    );

    companion object {
        fun from(raw: String): SubscriptionCategory =
            entries.find { it.label.equals(raw.trim(), ignoreCase = true) } ?: OTHER
    }
}