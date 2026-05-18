package com.example.namma_vastra.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.namma_vastra.R

data class Trend(val id: Int, val title: String, val imageRes: Int, val description: String)

@Composable
fun TrendBoardScreen() {
    val mockTrends = listOf(
        Trend(1, "Pastel Elegance", R.drawable.trend_pastel, "Soft pastels are trending this season."),
        Trend(2, "Monochrome Silk", R.drawable.trend_pastel, "Deep greys and blacks for modern urban wear."),
        Trend(3, "Vibrant Geometrics", R.drawable.saree_blue, "Bold patterns on traditional Ilkal weaves."),
        Trend(4, "Minimalist Borders", R.drawable.saree_red, "Thin, elegant borders instead of heavy zari."),
        Trend(5, "Earthy Tones", R.drawable.trend_pastel, "Terracotta, olive green, and mustard."),
        Trend(6, "Contemporary Fusion", R.drawable.saree_blue, "Mixing traditional motifs with modern silhouettes.")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Trending This Month",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(mockTrends) { trend ->
                TrendCard(trend)
            }
        }
    }
}

@Composable
fun TrendCard(trend: Trend) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column {
            AsyncImage(
                model = trend.imageRes,
                contentDescription = trend.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = trend.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = trend.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
