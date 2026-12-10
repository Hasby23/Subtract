package com.example.subtract.modal

enum class BillingCycle(val label: String) {
    MONTHLY("Monthly"),
    YEARLY("Yearly");

    companion object {
        fun from(raw: String): BillingCycle =
            entries.find { it.label.equals(raw.trim(), ignoreCase = true) } ?: MONTHLY
    }
}
