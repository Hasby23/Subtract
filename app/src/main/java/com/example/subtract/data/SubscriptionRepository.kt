package com.example.subtract.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.subtract.modal.Subscription
import com.example.subtract.modal.dummySubscriptions
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object SubscriptionRepository {
    @RequiresApi(Build.VERSION_CODES.O)
    private val _subscriptions = MutableStateFlow(dummySubscriptions)
    @RequiresApi(Build.VERSION_CODES.O)
    val subscriptions: StateFlow<List<Subscription>> = _subscriptions.asStateFlow()

    @RequiresApi(Build.VERSION_CODES.O)
    fun getSubscriptionById(id: Int): Subscription? {
        return _subscriptions.value.find { it.id == id }
    }

    @RequiresApi(Build.VERSION_CODES.O)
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

    @RequiresApi(Build.VERSION_CODES.O)
    fun deleteSubscription(id: Int) {
        _subscriptions.update { currentList ->
            currentList.filterNot { it.id == id }
        }
    }
}