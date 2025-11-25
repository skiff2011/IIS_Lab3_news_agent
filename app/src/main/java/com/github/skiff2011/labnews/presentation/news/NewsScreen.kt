package com.github.skiff2011.labnews.presentation.news

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.github.skiff2011.labnews.model.NewsPiece
import com.github.skiff2011.labnews.utils.DateTimeFormat
import org.koin.androidx.compose.koinViewModel

@Composable
fun NewsScreen() {
    val viewModel: NewsViewModel = koinViewModel()
    val news by viewModel.news.collectAsStateWithLifecycle()
    if (news.isNotEmpty()) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(
                news,
                key = { it.articleId }
            ) {
                NewsItem(
                    newsPiece = it,
                )
            }
        }
    } else {
        EmptyNews(
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
private fun EmptyNews(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
    ) {
        Text(
            text = "No News yet",
            style = MaterialTheme.typography.headlineSmall
        )
    }
}

@Composable
private fun NewsItem(
    newsPiece: NewsPiece,
    modifier: Modifier = Modifier
) {
    val activity = LocalActivity.current
    Card(
        modifier = modifier,
        onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(newsPiece.link))
            activity?.startActivity(intent)
        }
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
            ) {
                AsyncImage(
                    model = newsPiece.imageLink,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(color = Color.Black.copy(alpha = 0.4f))
                )

                Text(
                    text = newsPiece.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.inverseOnSurface,
                    maxLines = 3,
                    //autosize
                    autoSize = TextAutoSize.StepBased(maxFontSize = 24.sp),
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                )
                Text(
                    text = newsPiece.source ?: "",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.inverseOnSurface,
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.TopEnd)
                )

                Text(
                    text = newsPiece.pubDate.format(DateTimeFormat),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.inverseOnSurface,
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.TopStart)
                )
            }
            Column {
                Text(
                    text = newsPiece.description ?: "",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Justify,
                    modifier = Modifier
                        .padding(16.dp)
                )
            }
        }
    }
}