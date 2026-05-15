package com.kashta.kala.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class FurnitureItem(
    val id: Int,
    val name: String,
    val category: String,
    val emoji: String,
    val color: Color
)

val furnitureList = listOf(
    FurnitureItem(1, "Modern Sofa", "Sofa", "🛋️", Color(0xFFE8F5E9)),
    FurnitureItem(2, "King Bed", "Bed", "🛏️", Color(0xFFFFF8E1)),
    FurnitureItem(3, "Wardrobe", "Wardrobe", "🚪", Color(0xFFE3F2FD)),
    FurnitureItem(4, "TV Cabinet", "Cabinet", "🗄️", Color(0xFFF3E5F5)),
    FurnitureItem(5, "Dining Table", "Table", "🪑", Color(0xFFE0F7FA)),
    FurnitureItem(6, "Bookshelf", "Shelf", "📚", Color(0xFFFCE4EC)),
    FurnitureItem(7, "L-Shape Sofa", "Sofa", "🛋️", Color(0xFFE8F5E9)),
    FurnitureItem(8, "Bunk Bed", "Bed", "🛏️", Color(0xFFFFF8E1)),
    FurnitureItem(9, "Shoe Rack", "Cabinet", "👟", Color(0xFFF3E5F5)),
    FurnitureItem(10, "Study Table", "Table", "📖", Color(0xFFE0F7FA)),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(modifier: Modifier = Modifier) {
    val favourites = remember { mutableStateListOf<Int>() }
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Sofa", "Bed", "Wardrobe", "Cabinet", "Table")

    val filtered = if (selectedCategory == "All") furnitureList
    else furnitureList.filter { it.category == selectedCategory }

    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("🪵 Kashta-Kala Catalog", fontWeight = FontWeight.Bold) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF1B5E20),
                titleContentColor = Color.White
            )
        )
        ScrollableTabRow(
            selectedTabIndex = categories.indexOf(selectedCategory),
            containerColor = Color(0xFF2E7D32),
            contentColor = Color.White
        ) {
            categories.forEachIndexed { index, cat ->
                Tab(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    text = { Text(cat) }
                )
            }
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filtered) { item ->
                FurnitureCard(
                    item = item,
                    isFavourite = favourites.contains(item.id),
                    onFavouriteClick = {
                        if (favourites.contains(item.id)) favourites.remove(item.id)
                        else favourites.add(item.id)
                    }
                )
            }
        }
    }
}

@Composable
fun FurnitureCard(item: FurnitureItem, isFavourite: Boolean, onFavouriteClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(item.color),
                contentAlignment = Alignment.Center
            ) {
                Text(item.emoji, fontSize = 52.sp)
                IconButton(
                    onClick = onFavouriteClick,
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    Icon(
                        if (isFavourite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favourite",
                        tint = if (isFavourite) Color.Red else Color.Gray
                    )
                }
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Text(item.name, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(item.category, color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}