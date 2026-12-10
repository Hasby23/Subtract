package com.example.subtract.ui.upsert

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.subtract.data.SubscriptionRepository
import com.example.subtract.modal.BillingCycle
import com.example.subtract.modal.Subscription
import com.example.subtract.modal.SubscriptionCategory
import com.example.subtract.navigation.AddEditSubscriptionRoute
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.ZoneOffset

data class AddEditUiState(
    val subscriptionId: Int? = null,
    val name: String = "",
    val price: String = "",
    val billingCycle: BillingCycle = BillingCycle.MONTHLY,
    val category: SubscriptionCategory = SubscriptionCategory.OTHER,
    val nextRenewalDate: Long = defaultRenewalDateMillis(),
    val isActive: Boolean = true,
    val notes: String = "",
    val nameError: String? = null,
    val priceError: String? = null,
) {
    val isEditing: Boolean get() = subscriptionId != null
}

sealed interface AddEditEvent {
    data object NavigateBack : AddEditEvent
}

class AddEditScreenViewModel(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<AddEditSubscriptionRoute>()

    private val _uiState = MutableStateFlow(AddEditUiState(subscriptionId = route.subscriptionId))
    val uiState: StateFlow<AddEditUiState> = _uiState.asStateFlow()

    private val _events = Channel<AddEditEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        route.subscriptionId?.let { id ->
            viewModelScope.launch {
                SubscriptionRepository.getSubscriptionById(id)?.let { existing ->
                    _uiState.value = AddEditUiState(
                        subscriptionId = existing.id,
                        name = existing.name,
                        price = formatEditablePrice(existing.price),
                        billingCycle = BillingCycle.from(existing.billingCycle),
                        category = SubscriptionCategory.from(existing.category),
                        nextRenewalDate = existing.nextRenewalDate,
                        isActive = existing.isActive,
                        notes = existing.notes,
                    )
                }
            }
        }
    }

    fun onNameChange(name: String) {
        _uiState.update { it.copy(name = name, nameError = null) }
    }

    fun onPriceChange(price: String) {
        val sanitized = sanitizeDecimalInput(price)
        if (sanitized != null) {
            _uiState.update { it.copy(price = sanitized, priceError = null) }
        }
    }

    fun onBillingCycleChange(billingCycle: BillingCycle) {
        _uiState.update { it.copy(billingCycle = billingCycle) }
    }

    fun onCategoryChange(category: SubscriptionCategory) {
        _uiState.update { it.copy(category = category) }
    }

    fun onNextRenewalDateSelected(utcDateMillis: Long) {
        val localMillis = utcDateMillisToLocalStartOfDay(utcDateMillis)
        _uiState.update { it.copy(nextRenewalDate = localMillis) }
    }

    fun onIsActiveChange(isActive: Boolean) {
        _uiState.update { it.copy(isActive = isActive) }
    }

    fun onNotesChange(notes: String) {
        _uiState.update { it.copy(notes = notes) }
    }

    fun onSaveClick() {
        val current = _uiState.value
        val trimmedName = current.name.trim()
        val parsedPrice = current.price.toDoubleOrNull()

        val nameError = if (trimmedName.isEmpty()) "Name is required" else null
        val priceError = when {
            current.price.isBlank() -> "Price is required"
            (parsedPrice == null) || (parsedPrice <= 0.0) -> "Enter a valid amount greater than 0"
            else -> null
        }

        if (nameError != null || priceError != null) {
            _uiState.update { it.copy(nameError = nameError, priceError = priceError) }
            return
        }

        viewModelScope.launch {
            SubscriptionRepository.upsertSubscription(
                Subscription(
                    id = current.subscriptionId ?: 0,
                    name = trimmedName,
                    price = parsedPrice!!,
                    billingCycle = current.billingCycle.label,
                    category = current.category.label,
                    nextRenewalDate = current.nextRenewalDate,
                    isActive = current.isActive,
                    notes = current.notes.trim(),
                ),
            )
            _events.send(AddEditEvent.NavigateBack)
        }
    }

    fun onDeleteClick() {
        val id = _uiState.value.subscriptionId ?: return
        viewModelScope.launch {
            SubscriptionRepository.deleteSubscription(id)
            _events.send(AddEditEvent.NavigateBack)
        }
    }
}

private fun defaultRenewalDateMillis(): Long {
    return LocalDate.now()
        .plusMonths(1)
        .atStartOfDay(ZoneId.systemDefault())
        .toInstant()
        .toEpochMilli()
}

private fun utcDateMillisToLocalStartOfDay(utcMillis: Long): Long {
    return Instant.ofEpochMilli(utcMillis)
        .atZone(ZoneOffset.UTC)
        .toLocalDate()
        .atStartOfDay(ZoneId.systemDefault())
        .toInstant()
        .toEpochMilli()
}

internal fun localMillisToUtcPickerMillis(localMillis: Long): Long {
    return Instant.ofEpochMilli(localMillis)
        .atZone(ZoneId.systemDefault())
        .toLocalDate()
        .atStartOfDay(ZoneOffset.UTC)
        .toInstant()
        .toEpochMilli()
}

private fun formatEditablePrice(price: Double): String {
    return if (price % 1.0 == 0.0) {
        price.toLong().toString()
    } else {
        price.toString()
    }
}

private fun sanitizeDecimalInput(input: String): String? {
    if (input.isEmpty()) return ""
    var dotSeen = false
    for (ch in input) {
        when {
            ch.isDigit() -> Unit
            ch == '.' && !dotSeen -> dotSeen = true
            else -> return null
        }
    }
    return input
}
