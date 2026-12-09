package com.example.subtract.modal

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.ZoneId

data class Subscription(
    val id: Int = 0,
    val name: String,
    val price: Double,
    val billingCycle: String,
    val category: String,
    val nextRenewalDate: Long,
    val isActive: Boolean = true,
    val notes: String = ""
)

@RequiresApi(Build.VERSION_CODES.O)
private fun dateMillis(year: Int, month: Int, day: Int): Long {
    return LocalDate.of(year, month, day)
        .atStartOfDay(ZoneId.systemDefault())
        .toInstant()
        .toEpochMilli()
}

@RequiresApi(Build.VERSION_CODES.O)
val dummySubscriptions = listOf(
    Subscription(
        id = 1,
        name = "Netflix",
        price = 186000.0,
        billingCycle = "Monthly",
        category = "Entertainment",
        nextRenewalDate = dateMillis(2026, 12, 12),
        isActive = true,
        notes = "Ultra HD 4K family plan"
    ),
    Subscription(
        id = 2,
        name = "Spotify Duo",
        price = 71400.0,
        billingCycle = "Monthly",
        category = "Entertainment",
        nextRenewalDate = dateMillis(2026, 12, 15),
        isActive = true,
        notes = "Shared with partner"
    ),
    Subscription(
        id = 3,
        name = "YouTube Premium",
        price = 69000.0,
        billingCycle = "Monthly",
        category = "Entertainment",
        nextRenewalDate = dateMillis(2026, 12, 24),
        isActive = true,
        notes = "Includes YouTube Music"
    ),
    Subscription(
        id = 4,
        name = "Google One (2TB)",
        price = 1350000.0,
        billingCycle = "Yearly",
        category = "Productivity",
        nextRenewalDate = dateMillis(2027, 1, 5),
        isActive = true,
        notes = "Annual cloud backup + Gemini Advanced"
    ),
    Subscription(
        id = 5,
        name = "ChatGPT Plus",
        price = 320000.0,
        billingCycle = "Monthly",
        category = "Productivity",
        nextRenewalDate = dateMillis(2026, 12, 18),
        isActive = true,
        notes = "Work & coding assistant"
    ),
    Subscription(
        id = 6,
        name = "Notion Plus",
        price = 160000.0,
        billingCycle = "Monthly",
        category = "Productivity",
        nextRenewalDate = dateMillis(2026, 12, 28),
        isActive = true
    ),
    Subscription(
        id = 7,
        name = "Gym Membership",
        price = 450000.0,
        billingCycle = "Monthly",
        category = "Health",
        nextRenewalDate = dateMillis(2026, 12, 14),
        isActive = true,
        notes = "Auto-debit BCA"
    ),
    Subscription(
        id = 8,
        name = "Disney+ Hotstar",
        price = 119000.0,
        billingCycle = "Monthly",
        category = "Entertainment",
        nextRenewalDate = dateMillis(2027, 1, 10),
        isActive = false,
        notes = "Paused until next season"
    )
)