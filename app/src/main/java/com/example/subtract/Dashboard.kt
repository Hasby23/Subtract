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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Dashboard(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TotalSpending()
        SpendByCategory()
    }
}

@Composable
fun TotalSpending(
    modifier: Modifier = Modifier
){
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(
            containerColor = Color(0xff213145),
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
    ) {
        Column(
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 12.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "o 5 Active Subscription",
                fontSize = 11.sp,
                modifier = Modifier.background(
                    color = Color(0xffffffff).copy(alpha = 0.05f),
                    shape = RoundedCornerShape(12.dp)
                ).padding(horizontal = 8.dp)
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Total Monthly Spend",
                fontSize = 12.sp,
                color = Color(0xffC7C4D8)
            )
            Text(
                text = "Rp.200.000",
                fontSize = 32.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
        Text(
            text = buildAnnotatedString {
                withStyle(style = SpanStyle(color = Color(0xffC7C4D8))) {
                    append("Projected:")
                }
                append(" Rp.100/yr")
            },
            fontSize = 12.sp,
            modifier = Modifier.background(
                color = Color(0xffffffff).copy(alpha = 0.05f),
            ).padding(horizontal = 16.dp, vertical = 4.dp).fillMaxWidth()
        )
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
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Spend by Category",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Oct 2024",
                modifier = Modifier.background(
                    color = Color(0xffDCE9FF),
                    shape = RoundedCornerShape(12.dp)
                ).padding(horizontal = 8.dp),
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            modifier = Modifier.fillMaxWidth()
                .background(Color(0xffDCE9FF))
        ) {
            sampleData.forEach { data ->
                Box(
                    modifier = Modifier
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
fun CategoryCard(
    modifier: Modifier = Modifier
) {
    Card() {
        Column() {
            Row() {

            }
        }
    }
}