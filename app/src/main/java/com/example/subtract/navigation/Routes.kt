package com.example.subtract.navigation

import kotlinx.serialization.Serializable

@Serializable
data object DashboardRoute

@Serializable
data object AllSubscriptionsRoute

@Serializable
data class AddEditSubscriptionRoute(
    val subscriptionId: Int? = null // null = adding new, non-null = editing existing
)