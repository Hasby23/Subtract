package com.example.subtract.ui.subscriptions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.subtract.data.SubscriptionRepository
import com.example.subtract.modal.Subscription
import com.example.subtract.modal.SubscriptionCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AllSubscriptionsUiState(
    val subscriptions: List<Subscription> = emptyList(),
    val activeCount: Int = 0,
    val searchQuery: String = "",
    val selectedCategory: String? = null
)

class AllSubscriptionsViewModel : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _selectedCategory = MutableStateFlow<String?>(null)

    val uiState: StateFlow<AllSubscriptionsUiState> = combine(
        SubscriptionRepository.subscriptions,
        _searchQuery,
        _selectedCategory
    ) { subs, query, category ->
        val trimmedQuery = query.trim()
        val filtered = subs
            .filter { sub ->
                val matchesQuery = trimmedQuery.isEmpty() ||
                    sub.name.contains(trimmedQuery, ignoreCase = true) ||
                    sub.notes.contains(trimmedQuery, ignoreCase = true)
                val matchesCategory = category == null ||
                    SubscriptionCategory.from(sub.category).label.equals(category, ignoreCase = true)
                matchesQuery && matchesCategory
            }
            .sortedWith(
                compareByDescending<Subscription> { it.isActive }
                    .thenBy { it.nextRenewalDate }
            )

        AllSubscriptionsUiState(
            subscriptions = filtered,
            activeCount = subs.count { it.isActive },
            searchQuery = query,
            selectedCategory = category
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AllSubscriptionsUiState()
    )

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun onCategorySelect(category: String?) {
        _selectedCategory.value = category
    }

    fun deleteSubscription(id: Int) {
        viewModelScope.launch {
            SubscriptionRepository.deleteSubscription(id)
        }
    }
}
