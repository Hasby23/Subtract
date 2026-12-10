package com.example.subtract.modal

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "subscriptions")
data class Subscription(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val price: Double,
    val billingCycle: String,
    val category: String,
    val nextRenewalDate: Long,
    val isActive: Boolean = true,
    val notes: String = "",
) {
    fun monthlyCost(): Double = when (BillingCycle.from(billingCycle)) {
        BillingCycle.MONTHLY -> price
        BillingCycle.YEARLY -> price / 12.0
    }

    fun yearlyCost(): Double = when (BillingCycle.from(billingCycle)) {
        BillingCycle.MONTHLY -> price * 12.0
        BillingCycle.YEARLY -> price
    }
}
