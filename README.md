# Subtract

An Android subscription tracker built with Jetpack Compose, Material 3, and Room. Subtract helps you monitor recurring expenses, break down spending by category, and keep track of upcoming renewal dates locally on your device.

## Features

- **Spending Dashboard**
  - Displays active subscription count, total monthly spend, and projected yearly spend (accounting for both monthly and yearly billing cycles).
  - Visualizes spending distribution with a stacked category bar and 2-column category summary cards (`Entertainment`, `Productivity`, `Health`, `Other`).
  - Lists the next 3 upcoming renewals for active subscriptions.
- **All Subscriptions**
  - Search subscriptions by name or notes.
  - Filter by category (`All`, `Entertainment`, `Productivity`, `Health`, `Other`).
  - Distinguishes active and paused subscriptions while still showing renewal/end dates.
- **Add, Edit & Delete Subscriptions**
  - Create or update subscriptions with name, price (`Rp.`), billing cycle (`Monthly` / `Yearly`), category, renewal date picker, active/paused toggle, and optional notes.
  - Delete confirmation dialog when editing an existing subscription.
- **Local Persistence**
  - Stores all subscription data offline in a local SQLite database via Room.
- **Material 3 Theme & Adaptive Icon**
  - Custom indigo light and dark color schemes with edge-to-edge support and a custom adaptive + monochrome launcher icon.

## Tech Stack

- **Language:** Kotlin (`2.4.21`)
- **UI:** Jetpack Compose (`BOM 2026.02.01`), Material 3, Material Icons Extended
- **Architecture:** MVVM with `StateFlow` (`lifecycle-viewmodel-compose`, `lifecycle-runtime-compose`)
- **Database:** Room (`2.8.5`) with KSP (`2.3.15`)

## Project Structure

```text
app/src/main/java/com/example/subtract/
├── SubtractApplication.kt             # Initializes repository / Room database
├── MainActivity.kt                    # Edge-to-edge Scaffold, bottom bar, FAB, and NavHost
├── data/
│   ├── SubscriptionRepository.kt      # Single source of truth wrapping Room DAO
│   └── local/
│       ├── SubtractDatabase.kt        # Room database singleton
│       └── SubscriptionDao.kt         # Room DAO queries & upsert/delete operations
├── modal/
│   ├── BillingCycle.kt                # Monthly / Yearly enum
│   ├── Subscription.kt                # Room @Entity and monthly/yearly cost helpers
│   └── SubscriptionCategory.kt        # Category labels, icons, and badge colors
├── navigation/
│   ├── BottomNavItem.kt               # Bottom navigation bar items
│   └── Routes.kt                      # Type-safe @Serializable navigation routes
└── ui/
    ├── dashboard/
    │   ├── DashboardScreen.kt         # Dashboard UI & formatting helpers
    │   └── DashboardViewModel.kt      
    ├── subscriptions/
    │   ├── AllSubscriptionsScreen.kt  # Searchable & filterable subscription list
    │   └── AllSubscriptionsViewModel.kt
    ├── upsert/
    │   ├── AddEditScreen.kt           # Create/edit form, DatePickerDialog, delete dialog
    │   └── AddEditScreenViewModel.kt  
    └── theme/
        ├── Color.kt
        ├── Theme.kt                   # Light & dark Material 3 color schemes
        └── Type.kt
```

## Getting Started

### Prerequisites

- Android Studio (supporting AGP `9.5.3` / Android SDK `37`)
- JDK 11 or newer
- Android device or emulator running Android 8.0 (API 26) or higher

### Build & Run

1. Open the project in Android Studio and let Gradle sync.
2. Select a target device or emulator and click **Run**, or build a debug APK from the terminal:

```bash
./gradlew :app:assembleDebug
```

On Windows PowerShell:

```powershell
.\gradlew.bat :app:assembleDebug
```
