package com.example.subtract.data

import android.content.Context
import com.example.subtract.data.local.SubtractDatabase
import com.example.subtract.data.local.SubscriptionDao
import com.example.subtract.modal.Subscription
import kotlinx.coroutines.flow.Flow

object SubscriptionRepository {
    private lateinit var subscriptionDao: SubscriptionDao

    fun initialize(context: Context) {
        if (!::subscriptionDao.isInitialized) {
            subscriptionDao = SubtractDatabase.getInstance(context).subscriptionDao()
        }
    }

    val subscriptions: Flow<List<Subscription>>
        get() {
            check(::subscriptionDao.isInitialized) {
                "SubscriptionRepository must be initialized before use."
            }
            return subscriptionDao.observeAll()
        }

    suspend fun getSubscriptionById(id: Int): Subscription? {
        return subscriptionDao.getById(id)
    }

    suspend fun upsertSubscription(subscription: Subscription) {
        subscriptionDao.upsert(subscription)
    }

    suspend fun deleteSubscription(id: Int) {
        subscriptionDao.deleteById(id)
    }
}
