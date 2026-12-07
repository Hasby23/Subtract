package com.example.subtract

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Subscriptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import java.text.DecimalFormat

@Composable
fun Dashboard(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        TotalSpending(
            totalMonthly = 11000000.0,
            activeCount = 0,
        )
        SpendByCategory()
        CategoryCardList()
        UpcomingRenewal()
        UpcomingRenewalList()
    }
}

@Composable
fun TotalSpending(
    modifier: Modifier = Modifier,
    totalMonthly: Double,
    activeCount: Int,
){
    val dotColor = if (activeCount == 0) Color.Red else Color.Green
    val statusText = if (activeCount == 0) {
        "No Active Subscription"
    } else {
        "$activeCount Active Subscriptions"
    }

    val decimalFormat = DecimalFormat("#,###.##")

    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        ),
    ) {
        Column(
            modifier = modifier
                .padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 12.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .background(
                        color = Color(0xffffffff).copy(alpha = 0.05f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp),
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
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Total Monthly Spend",
                color = Color(0xffC7C4D8),
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Rp.${decimalFormat.format(totalMonthly)}",
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.displayLarge
            )
        }
        Row(
            modifier = Modifier
                .background(
                    color = Color(0xffffffff).copy(alpha = 0.05f),
                )
                .padding(horizontal = 16.dp, vertical = 4.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Projected: ",
            )
            Text(
                text = "Rp.${decimalFormat.format(totalMonthly * 12)}/yr",
            )
        }
    }
}

data class CategorySegment(
    val color: Color,
    val amount: Float
)

@Composable
fun SpendByCategory(
    modifier: Modifier = Modifier
) {
    val sampleData = listOf(
        CategorySegment(color = Color(0xFF4F46E5), amount = 38f), // Indigo
        CategorySegment(color = Color(0xFF3E3B6E), amount = 24f), // Dark Slate
        CategorySegment(color = Color(0xFF046A56), amount = 26f), // Deep Green
        CategorySegment(color = Color(0xFF6EE7B7), amount = 12f)  // Mint Green
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Spend by Category",
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier.width(8.dp))
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
            ) {
                Text(
                    text = "Oct 2024",
                    modifier = modifier.padding(8.dp, 4.dp)
                )
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            modifier = modifier
                .fillMaxWidth()
        ) {
            sampleData.forEach { data ->
                Box(
                    modifier = modifier
                        .height(8.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(data.color)
                        .weight(data.amount)
                )
            }
        }
    }
}

@Composable
fun CategoryCardList(
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = modifier.fillMaxWidth()
        ) {
            CategoryCard(
                modifier = modifier.weight(1f),
                icon = "tes_1",
                percentage = 35,
                category = "Entertainment",
                totalPrice = 10000.0,
                numberOfSub = 5
            )
            CategoryCard(
                modifier = modifier.weight(1f),
                icon = "tes_2",
                percentage = 27,
                category = "Productivit & Work",
                totalPrice = 20000.0,
                numberOfSub = 1
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = modifier.fillMaxWidth()
        ) {
            CategoryCard(
                modifier = modifier.weight(1f),
                icon = "tes_3",
                percentage = 35,
                category = "Entertainment",
                totalPrice = 10000.0,
                numberOfSub = 5
            )
            CategoryCard(
                modifier = modifier.weight(1f),
                icon = "tes_4",
                percentage = 27,
                category = "Productivit & Work",
                totalPrice = 20000.0,
                numberOfSub = 1
            )
        }
    }
}

@Composable
fun CategoryCard(
    modifier: Modifier = Modifier,
    icon: String,
    percentage: Int,
    category: String,
    totalPrice: Double,
    numberOfSub: Int
) {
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
                        .size(40.dp)
                        .background(
                            color = Color(0xFFF5F3FF), // EntertainmentBg
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Subscriptions,
                        contentDescription = "Entertainment",
                        modifier = Modifier.size(20.dp),
                        tint = Color(0xFF7C3AED) // EntertainmentFg
                    )
                }
                Text(
                    text = "$percentage%",
                    modifier = Modifier
                        .background(
                            color = Color.Red,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 8.dp),
                )
            }
            Text(
                text = category,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Rp.${doubleFormatNumber(totalPrice)}",
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "$numberOfSub Subs",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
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
            style = MaterialTheme.typography.headlineSmall
        )
    }
}

data class Renewal(
    val name: String,
    val price: Double,
    val category: String,
    val endTime: String
)

@Composable
fun UpcomingRenewalList(
    modifier: Modifier = Modifier
) {
    val sampleRenewalData = listOf(
        Renewal("Netflix", 75000.0, "Entertainment", "Oct 1"),
        Renewal("Gemini", 79000.0, "Productivity & Work", "Oct 15"),
        Renewal("Youtube Premium", 75000.0, "Entertainment", "Nov 3")
    )
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        sampleRenewalData.forEach { data ->
            ElevatedCard(
                modifier = modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                Row(
                    modifier = modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = modifier
                            .size(48.dp)
                            .background(color = Color.Cyan, shape = CircleShape)
                            .weight(1f)
                    )
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = modifier.weight(7f)
                    ) {
                        Text(
                            text = data.name,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "${data.category} - ${data.endTime}"
                        )
                    }
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.weight(2f)
                    ) {
                        Text(
                            text = "Rp.${doubleFormatNumber(data.price)}"
                        )
                        Text(
                            text = "/month",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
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