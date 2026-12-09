package com.example.subtract.ui.subscriptions

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.subtract.data.SubscriptionRepository
import com.example.subtract.modal.Subscription
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class AllSubscriptionsUiState(
    val subscriptions: List<Subscription> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: String? = ""
)

class AllSubscriptionsViewModel : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _selectedCategory = MutableStateFlow<String?>("All")

    @RequiresApi(Build.VERSION_CODES.O)
    val uiState: StateFlow<AllSubscriptionsUiState> = combine(
        SubscriptionRepository.subscriptions,
        _searchQuery,
        _selectedCategory
    ) { subs, query, category ->
        val filtered = subs.filter { sub ->
            val matchesQuery = query.isBlank() ||
                    sub.name.contains(query.trim(), ignoreCase = true)
            val matchesCategory = category == null || sub.category == category
            matchesQuery && matchesCategory
        }

        AllSubscriptionsUiState(
            subscriptions = filtered,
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

    @RequiresApi(Build.VERSION_CODES.O)
    fun deleteSubscription(id: Int) {
        SubscriptionRepository.deleteSubscription(id)
    }
}