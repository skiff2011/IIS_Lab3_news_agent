package com.github.skiff2011.labnews.presentation.subs

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.github.skiff2011.labnews.model.Subscription
import com.github.skiff2011.labnews.utils.DateTimeFormat
import com.github.skiff2011.labnews.utils.getText
import org.koin.androidx.compose.koinViewModel

@Composable
fun SubscriptionsScreen() {
    val viewModel: SubscriptionsViewModel = koinViewModel()
    val subscriptions by viewModel.subscriptionsFlow.collectAsStateWithLifecycle()
    if (subscriptions.isEmpty()) {
        EmptySubscriptions(
            modifier = Modifier
                .fillMaxSize()
        )
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(
                subscriptions,
                key = { it.query }
            ) {
                SubscriptionItem(
                    subscription = it,
                    delete = { sub -> viewModel.deleteSubscription(sub) },
                    modifier = Modifier.animateItem()
                )
            }
        }
    }
}

@Composable
private fun EmptySubscriptions(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
    ) {
        Text(
            text = "No Subscriptions",
            style = MaterialTheme.typography.headlineSmall
        )
    }
}

@Composable
private fun SubscriptionItem(
    subscription: Subscription,
    delete: (Subscription) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
    ) {
        Row {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
            ) {
                Text(
                    text = "Query:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = subscription.query,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 2.dp)
                )
                Text(
                    text = "Sync interval: ${subscription.interval.getText()}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
                Text(
                    text = "Last sync: ${subscription.syncTime.format(DateTimeFormat)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            IconButton(
                onClick = { delete(subscription) },
                modifier = Modifier.padding(8.dp)
            ) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Delete Subscription",
                    tint = MaterialTheme.colorScheme.error,
                )
            }
        }
    }
}
