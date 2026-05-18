package com.example.namma_vastra.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.namma_vastra.R

data class SareeMock(val id: Int, val title: String, val weaverName: String, val price: String, val imageRes: Int, val phone: String)

@Composable
fun LoomGalleryScreen() {
    val context = LocalContext.current
    val mockSarees = listOf(
        SareeMock(1, "Midnight Blue Ilkal", "Ramesh Weaver", "₹4,500", R.drawable.saree_blue, "919876543210"),
        SareeMock(2, "Crimson Red Molakalmuru", "Saraswathi Handlooms", "₹8,200", R.drawable.saree_red, "919876543210"),
        SareeMock(3, "Golden Zari Special", "Naveen Silks", "₹12,000", R.drawable.saree_blue, "919876543210")
    )

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { /* TODO: Open Upload Dialog/Screen */ }) {
                Icon(Icons.Default.Add, contentDescription = "Upload Saree")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "Loom Gallery",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(mockSarees) { saree ->
                    SareeCard(saree, context)
                }
            }
        }
    }
}

@Composable
fun SareeCard(saree: SareeMock, context: Context) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column {
            AsyncImage(
                model = saree.imageRes,
                contentDescription = saree.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = saree.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "By ${saree.weaverName}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = saree.price,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                data = Uri.parse("https://wa.me/${saree.phone}?text=Hi, I am interested in the ${saree.title} saree.")
                            }
                            context.startActivity(intent)
                        }
                    ) {
                        Text("Inquire")
                    }
                }
            }
        }
    }
}
