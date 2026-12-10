package com.example.subtract.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.subtract.modal.Subscription

@Database(
    entities = [Subscription::class],
    version = 1,
    exportSchema = false,
)
abstract class SubtractDatabase : RoomDatabase() {
    abstract fun subscriptionDao(): SubscriptionDao

    companion object {
        @Volatile
        private var INSTANCE: SubtractDatabase? = null

        fun getInstance(context: Context): SubtractDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context.applicationContext).also { INSTANCE = it }
            }
        }

        private fun buildDatabase(appContext: Context): SubtractDatabase {
            return Room.databaseBuilder(
                appContext,
                SubtractDatabase::class.java,
                "subtract.db",
            ).build()
        }
    }
}
