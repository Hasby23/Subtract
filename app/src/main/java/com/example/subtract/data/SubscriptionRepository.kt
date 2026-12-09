package com.example.subtract.data

import com.example.subtract.modal.Subscription
import com.example.subtract.modal.dummySubscriptions
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object SubscriptionRepository {
    private val _subscriptions = MutableStateFlow(dummySubscriptions)
    val subscriptions: StateFlow<List<Subscription>> = _subscriptions.asStateFlow()

    fun getSubscriptionById(id: Int): Subscription? {
        return _subscriptions.value.find { it.id == id }
    }

    fun upsertSubscription(subscription: Subscription) {
        _subscriptions.update { currentList ->
            if (subscription.id == 0) {
                // Generate next ID for a new subscription
                val nextId = (currentList.maxOfOrNull { it.id } ?: 0) + 1
                currentList + subscription.copy(id = nextId)
            } else {
                // Update existing subscription
                currentList.map { if (it.id == subscription.id) subscription else it }
            }
        }
    }

    fun deleteSubscription(id: Int) {
        _subscriptions.update { currentList ->
            currentList.filterNot { it.id == id }
        }
    }
}