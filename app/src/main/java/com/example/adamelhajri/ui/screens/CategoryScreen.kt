package com.example.tunisiaheritagequest.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tunisiaheritagequest.model.Category

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CategoryScreen(
    onBack: () -> Unit,
    onCategorySelected: (Category) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = onBack) {
                Text(
                    text = "←",
                    fontSize = 24.sp
                )
            }

            Text(
                text = "Choose Category",
                modifier = Modifier.padding(top = 12.dp),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Text(
            text = "Roman Heritage and Islamic Heritage are available. Other categories are coming soon.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 14.dp)
        )

        BoxWithConstraints(
            modifier = Modifier.fillMaxWidth()
        ) {
            val screenWidth = this.maxWidth
            val isSmallScreen = screenWidth < 600.dp
            val maxItemsPerRow = if (isSmallScreen) 1 else 2
            val cardWidth = if (isSmallScreen) 1f else 0.48f

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                maxItemsInEachRow = maxItemsPerRow
            ) {
                Category.values().forEach { category ->
                    val isPlayable = category == Category.Roman || category == Category.Islamic

                    CategoryCard(
                        category = category,
                        isPlayable = isPlayable,
                        modifier = Modifier
                            .fillMaxWidth(cardWidth)
                            .testTag("category_${category.name}"),
                        onClick = {
                            if (isPlayable) {
                                onCategorySelected(category)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryCard(
    category: Category,
    isPlayable: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .alpha(if (isPlayable) 1f else 0.55f)
            .clickable(enabled = isPlayable) {
                onClick()
            },
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isPlayable) 6.dp else 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(145.dp)
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = category.emoji,
                fontSize = 30.sp
            )

            Text(
                text = category.title,
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp
            )

            if (isPlayable) {
                Text(
                    text = "10 questions",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
            } else {
                OutlinedButton(
                    onClick = {},
                    enabled = false,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Coming Soon",
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}