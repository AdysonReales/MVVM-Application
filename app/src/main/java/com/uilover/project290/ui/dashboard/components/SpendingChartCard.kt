package com.uilover.project290.ui.dashboard.components

import android.R
import android.icu.text.NumberFormat
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.uilover.project290.data.model.DailySpending
import com.uilover.project290.ui.dashboard.components.MaxBarHeightDp
import com.uilover.project290.ui.navigation.FinancialClarityApp
import com.uilover.project290.ui.theme.ChartBarInactive
import com.uilover.project290.ui.theme.FinancialClarityThemeDefaults
import com.uilover.project290.ui.theme.Outline
import com.uilover.project290.ui.theme.Primary
import java.util.Locale


private const val MaxBarHeightDp = 96

@Composable
fun SpendingChartCard(
    dailySpending: List<DailySpending>,
    averageDailySpend: Double,
    modifier: Modifier = Modifier
){
    val maxAmount =  dailySpending.maxOfOrNull { it.amount }?.coerceAtLeast(minimumValue = 1.0) ?: 1.0
    val avgFormatted = NumberFormat.getCurrencyInstance(Locale.US)
        .format(averageDailySpend)
        .replace(".00", "")
    Column(
        modifier.fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(width = 1.dp, color = Outline, RoundedCornerShape(24.dp))
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ){
        Row(
            modifier  =  Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                text = "Last 7 Days",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Avg $avgFormatted/day",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Row(
            modifier  =  Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ){
            dailySpending.forEach { day->
                ChartBar(
                    day = day,
                    barHeightFraction = (day.amount / maxAmount).toFloat(),
                    modifier = Modifier.weight((1f))
                )
            }
        }
    }
}

@Composable
fun ChartBar(
    day: DailySpending,
    barHeightFraction: Float,
    modifier: Modifier = Modifier
){
    val barColor = if(day.isHighlighted){
        Primary
    } else {
        FinancialClarityThemeDefaults.chartBarInactive
    }

    val labelColor = if (day.dayLabel == "Sun") {
        Primary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    val barHeight = (MaxBarHeightDp * barHeightFraction.coerceIn(0.2f, 1f)).dp

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ){
        Box(
            modifier = Modifier
                .width(28.dp)
                .height(MaxBarHeightDp.dp),
            contentAlignment = Alignment.BottomCenter
        )
        {
            Box(
                modifier = Modifier
                    .width(20.dp)
                    .height(barHeight)
                    .animateContentSize()
                    .clip(RoundedCornerShape(percent = 50))
                    .background(barColor)
            )
        }
        Text(
            text = day.dayLabel,
            style = MaterialTheme.typography.labelSmall,
            color = labelColor,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
