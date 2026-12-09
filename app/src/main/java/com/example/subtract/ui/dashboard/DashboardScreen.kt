package com.example.subtract.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.subtract.modal.Subscription
import com.example.subtract.modal.SubscriptionCategory
import java.text.DecimalFormat
import java.time.Instant
import java.time.YearMonth
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlin.math.roundToInt

private val numberFormat = ThreadLocal.withInitial { DecimalFormat("#,###.##") }
private val monthYearFormatter = DateTimeFormatter.ofPattern("MMM yyyy")
private val renewalDateFormatter = DateTimeFormatter.ofPattern("d MMM yyyy")

@Composable
fun DashboardScreen(
    uiState: DashboardUiState,
    onSeeDetailsClick: () -> Unit,
    onAddSubscriptionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 88.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(
            key = "total_spending"
        ) {
            TotalSpending(
                activeCount = uiState.activeCount,
                totalMonthly = uiState.totalMonthlySpend,
                projectedYearly = uiState.projectedYearlySpend
            )
        }

        item(
            key = "spend_by_category"
        ) {
            SpendByCategory(
                onSeeDetailsClick = onSeeDetailsClick,
                categoryData = uiState.categorySummaries
            )
        }

        items(
            items = uiState.categorySummaries.chunked(2),
            key = { row -> row.joinToString(separator = "|") { it.category } }
        ) { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowItems.forEach { item ->
                    CategoryCard(
                        item = item,
                        modifier = Modifier.weight(1f)
                    )
                }
                if (rowItems.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        item(key = "upcoming_renewal_header") {
            Text(
                text = "Upcoming Renewal",
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        if (uiState.upcomingRenewals.isEmpty()) {
            item(key = "upcoming_renewal_empty") {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "No upcoming renewals",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        TextButton(onClick = onAddSubscriptionClick) {
                            Text(text = "Add Subscription")
                        }
                    }
                }
            }
        } else {
            items(
                items = uiState.upcomingRenewals,
                key = { it.id }
            ) { data ->
                UpcomingRenewalCard(data = data)
            }
        }
    }
}

@Composable
fun TotalSpending(
    activeCount: Int,
    totalMonthly: Double,
    projectedYearly: Double,
    modifier: Modifier = Modifier,
) {
    val dotColor = if (activeCount == 0) Color(0xFFEF4444) else Color(0xFF22C55E)
    val statusText = when (activeCount) {
        0 -> "No Active Subscription"
        1 -> "1 Active Subscription"
        else -> "$activeCount Active Subscriptions"
    }

    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        ),
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.08f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(color = dotColor, shape = CircleShape)
                )
                Text(
                    text = statusText,
                    style = MaterialTheme.typography.labelMedium
                )
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Total Monthly Spend",
                color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.78f),
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Rp.${doubleFormatNumber(totalMonthly)}",
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.headlineLarge
            )
        }
        Row(
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.08f)
                )
                .padding(horizontal = 12.dp, vertical = 4.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Projected: ",
                style = MaterialTheme.typography.labelMedium
            )
            Text(
                text = "Rp.${doubleFormatNumber(projectedYearly)}/yr",
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Composable
fun SpendByCategory(
    onSeeDetailsClick: () -> Unit,
    categoryData: List<CategorySummary>,
    modifier: Modifier = Modifier,
) {
    val currentMonthLabel = remember {
        YearMonth.now().format(monthYearFormatter)
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Spend by Category",
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.bodyLarge,
            )
            Spacer(Modifier.width(8.dp))
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
            ) {
                Text(
                    text = currentMonthLabel,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    style = MaterialTheme.typography.labelSmall
                )
            }
            Spacer(Modifier.weight(1f))
            Text(
                text = "See Details",
                textAlign = TextAlign.End,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onSeeDetailsClick)
                    .padding(horizontal = 4.dp, vertical = 2.dp)
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            categoryData.forEach { data ->
                if (data.percentage > 0f) {
                    val category = SubscriptionCategory.from(data.category)
                    Box(
                        modifier = Modifier
                            .height(8.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(category.badgeFg)
                            .weight(data.percentage)
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryCard(
    item: CategorySummary,
    modifier: Modifier = Modifier
) {
    val category = SubscriptionCategory.from(item.category)
    val subLabel = if (item.count == 1) "1 Sub" else "${item.count} Subs"

    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(12.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                CategoryIconBadge(
                    category = category,
                    boxSize = 28.dp
                )
                Text(
                    text = "${(item.percentage * 100).roundToInt()}%",
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier
                        .background(
                            color = category.badgeBg,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 2.dp),
                    color = category.badgeFg
                )
            }
            Text(
                text = category.label,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium
            )
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Rp.${doubleFormatNumber(item.totalMonthly)}",
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = subLabel,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}

@Composable
private fun UpcomingRenewalCard(
    data: Subscription,
    modifier: Modifier = Modifier
) {
    val category = SubscriptionCategory.from(data.category)
    val formattedRenewalDate = remember(data.nextRenewalDate) {
        formatRenewalDate(data.nextRenewalDate)
    }

    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CategoryIconBadge(
                category = category,
                boxSize = 48.dp
            )
            Spacer(Modifier.width(12.dp))
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = data.name,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "${category.label} · $formattedRenewalDate",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(Modifier.width(8.dp))
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "Rp.${doubleFormatNumber(data.price)}",
                    textAlign = TextAlign.End,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "/${data.billingCycle}",
                    textAlign = TextAlign.End,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelSmall,
                )
            }
        }
    }
}

@Composable
internal fun CategoryIconBadge(
    category: SubscriptionCategory,
    boxSize: Dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(boxSize)
            .background(
                color = category.badgeBg,
                shape = RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = category.icon,
            contentDescription = category.label,
            modifier = Modifier.size(16.dp),
            tint = category.badgeFg
        )
    }
}

fun formatRenewalDate(epochMillis: Long): String {
    return Instant.ofEpochMilli(epochMillis)
        .atZone(ZoneId.systemDefault())
        .toLocalDate()
        .format(renewalDateFormatter)
}

fun doubleFormatNumber(number: Double): String {
    return numberFormat.get()?.format(number) ?: number.toString()
}
