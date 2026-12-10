package com.example.subtract.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.subtract.data.SubscriptionRepository
import com.example.subtract.modal.Subscription
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class CategorySummary(
    val category: String,
    val totalMonthly: Double,
    val count: Int,
    val percentage: Float,
)

data class DashboardUiState(
    val totalMonthlySpend: Double = 0.0,
    val projectedYearlySpend: Double = 0.0,
    val activeCount: Int = 0,
    val categorySummaries: List<CategorySummary> = emptyList(),
    val upcomingRenewals: List<Subscription> = emptyList()
)

class DashboardViewModel: ViewModel() {
    val uiState: StateFlow<DashboardUiState> = SubscriptionRepository.subscriptions.map { allSubs ->
        val activeSubs = allSubs.filter { it.isActive }
        val totalMonthly = activeSubs.sumOf { it.monthlyCost() }
        val projectedYearly = activeSubs.sumOf { it.yearlyCost() }

        val summaries = activeSubs
            .groupBy { it.category }
            .map { (category, subs) ->
                val categoryTotalMonthly = subs.sumOf { it.monthlyCost() }
                CategorySummary(
                    category = category,
                    totalMonthly = categoryTotalMonthly,
                    count = subs.size,
                    percentage = if (totalMonthly > 0) (categoryTotalMonthly / totalMonthly).toFloat() else 0f
                )
            }

        DashboardUiState(
            totalMonthlySpend = totalMonthly,
            projectedYearlySpend = projectedYearly,
            activeCount = activeSubs.size,
            categorySummaries = summaries,
            upcomingRenewals = activeSubs.sortedBy { it.nextRenewalDate }.take(3)
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DashboardUiState()
    )
}