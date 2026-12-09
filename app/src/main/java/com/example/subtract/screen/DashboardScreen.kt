package com.example.subtract.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Subscriptions
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.subtract.modal.Subscription
import com.example.subtract.ui.dashboard.CategorySummary
import com.example.subtract.ui.dashboard.DashboardUiState
import java.text.DecimalFormat
import kotlin.math.round

@Composable
fun DashboardScreen(
    uiState: DashboardUiState,
    onSeeDetailsClick: () -> Unit,
    onAddSubscriptionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TotalSpending(
            activeCount = uiState.activeCount,
            totalMonthly = uiState.totalMonthlySpend,
            projectedYearly = uiState.projectedYearlySpend
        )
        SpendByCategory(
            onSeeDetailsClick = onSeeDetailsClick,
            categoryData = uiState.categorySummaries,
        )
        CategoryCardList(
            categoryData = uiState.categorySummaries,
        )
        UpcomingRenewal()
        UpcomingRenewalList(
            upcomingRenewals = uiState.upcomingRenewals
        )
    }
}

@Composable
fun TotalSpending(
    activeCount: Int,
    totalMonthly: Double,
    projectedYearly: Double,
    modifier: Modifier = Modifier,

){
    val dotColor = if (activeCount == 0) Color.Red else Color.Green
    val statusText = if (activeCount == 0) {
        "No Active Subscription"
    } else {
        "$activeCount Active Subscriptions"
    }

    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        ),
    ) {
        Column(
            modifier = modifier
                .padding(12.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .background(
                        color = Color(0xffffffff).copy(alpha = 0.05f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 8.dp),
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
                color = Color(0xffC7C4D8),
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
                    color = Color(0xffffffff).copy(alpha = 0.05f),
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

data class CategoryData(
    val label: String,
    val icon: ImageVector,
    val badgeBg: Color,
    val badgeFg: Color
)

@Composable
fun SpendByCategory(
    onSeeDetailsClick: () -> Unit,
    categoryData: List<CategorySummary>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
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
                    text = "Oct 2024",
                    modifier = Modifier.padding(horizontal = 8.dp),
                    style = MaterialTheme.typography.labelSmall
                )
            }
            Text(
                text = "See Details",
                textAlign = TextAlign.End,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = onSeeDetailsClick)
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            categoryData.forEach { data ->
                val category = when (data.category) {
                    "Entertainment" -> CategoryData(
                        label = "Entertainment",
                        icon = Icons.Rounded.Subscriptions,
                        badgeBg = Color(0xFFF5F3FF),
                        badgeFg = Color(0xFF7C3AED)
                    )
                    "Productivity" -> CategoryData(
                        label = "Productivity",
                        icon = Icons.Rounded.Work,
                        badgeBg = Color(0xFFEFF6FF),
                        badgeFg = Color(0xFF2563EB)
                    )
                    "Health" -> CategoryData(
                        label = "Health",
                        icon = Icons.Rounded.Favorite,
                        badgeBg = Color(0xFFFFE4E6),
                        badgeFg = Color(0xFFE11D48)
                    )
                    else -> CategoryData(
                        label = "Other",
                        icon = Icons.Rounded.Category,
                        badgeBg = Color(0xFFF1F5F9),
                        badgeFg = Color(0xFF475569)
                    )
                }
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

@Composable
fun CategoryCardList(
    categoryData: List<CategorySummary>,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier,
    ) {
        items(
            items = categoryData,
        ) { item ->
            val cardDesignData = when (item.category) {
                "Entertainment" -> CategoryData(
                    label = "Entertainment",
                    icon = Icons.Rounded.Subscriptions,
                    badgeBg = Color(0xFFF5F3FF),
                    badgeFg = Color(0xFF7C3AED)
                )
                "Productivity" -> CategoryData(
                    label = "Productivity",
                    icon = Icons.Rounded.Work,
                    badgeBg = Color(0xFFEFF6FF),
                    badgeFg = Color(0xFF2563EB)
                )
                "Health" -> CategoryData(
                    label = "Health",
                    icon = Icons.Rounded.Favorite,
                    badgeBg = Color(0xFFFFE4E6),
                    badgeFg = Color(0xFFE11D48)
                )
                else -> CategoryData(
                    label = "Other",
                    icon = Icons.Rounded.Category,
                    badgeBg = Color(0xFFF1F5F9),
                    badgeFg = Color(0xFF475569)
                )
            }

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
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(
                                    color = cardDesignData.badgeBg,
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = cardDesignData.icon,
                                contentDescription = cardDesignData.label,
                                modifier = Modifier.size(16.dp),
                                tint = cardDesignData.badgeFg
                            )
                        }
                        Text(
                            text = "${round(item.percentage * 100)}%",
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier
                                .background(
                                    color = cardDesignData.badgeBg,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(horizontal = 8.dp),
                            color = cardDesignData.badgeFg
                        )
                    }
                    Text(
                        text = cardDesignData.label,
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
                            text = "${item.count} Subs",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun UpcomingRenewal(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxWidth(),
    ) {
        Text(
            text = "Upcoming Renewal",
            fontWeight = FontWeight.SemiBold,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun UpcomingRenewalList(
    upcomingRenewals: List<Subscription>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(bottom = 88.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(
            items = upcomingRenewals.take(3)
        ) { data ->
            val category = when (data.category) {
                "Entertainment" -> CategoryData(
                    label = "Entertainment",
                    icon = Icons.Rounded.Subscriptions,
                    badgeBg = Color(0xFFF5F3FF),
                    badgeFg = Color(0xFF7C3AED)
                )
                "Productivity" -> CategoryData(
                    label = "Productivity",
                    icon = Icons.Rounded.Work,
                    badgeBg = Color(0xFFEFF6FF),
                    badgeFg = Color(0xFF2563EB)
                )
                "Health" -> CategoryData(
                    label = "Health",
                    icon = Icons.Rounded.Favorite,
                    badgeBg = Color(0xFFFFE4E6),
                    badgeFg = Color(0xFFE11D48)
                )
                else -> CategoryData(
                    label = "Other",
                    icon = Icons.Rounded.Category,
                    badgeBg = Color(0xFFF1F5F9),
                    badgeFg = Color(0xFF475569)
                )
            }
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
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
                    Spacer(Modifier.width(12.dp))
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = data.name,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "${data.category} - ${data.nextRenewalDate}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Spacer(Modifier.weight(1f))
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
    }

}

fun doubleFormatNumber(number: Double): String {
    val decimalFormat = DecimalFormat("#,###.##")
    return decimalFormat.format(number)
}