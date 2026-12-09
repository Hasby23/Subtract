package com.example.subtract.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AddEditScreen(
    subscriptionId: Int?,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column() {
        Text(
            text = "Hello, This is AddEditScreen"
        )
    }
}