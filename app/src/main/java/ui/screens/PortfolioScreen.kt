package com.kashta.kala.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class PortfolioItem(val id: Int, val emoji: String, val caption: String, val date: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortfolioScreen(modifier: Modifier = Modifier) {
    val items = remember {
        mutableStateListOf(
            PortfolioItem(1, "🛋️", "Custom teak sofa — Mysore client", "Jan 2026"),
            PortfolioItem(2, "🚪", "3-door wardrobe with mirror finish", "Feb 2026"),
            PortfolioItem(3, "🛏️", "King size bed with storage", "Mar 2026"),
        )
    }
    var showDialog by remember { mutableStateOf(false) }
    var caption by remember { mutableStateOf("") }
    var emoji by remember { mutableStateOf("🪑") }

    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("📸 My Portfolio", fontWeight = FontWeight.Bold) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF1B5E20), titleContentColor = Color.White
            )
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items) { item ->
                Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(3.dp),
                    shape = RoundedCornerShape(12.dp)) {
                    Column {
                        Box(modifier = Modifier.fillMaxWidth().height(140.dp)
                            .background(Color(0xFFE8F5E9)),
                            contentAlignment = Alignment.Center) {
                            Text(item.emoji, fontSize = 64.sp)
                        }
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(item.caption, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                            Text(item.date, color = Color.Gray, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
        Button(
            onClick = { showDialog = true },
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E20))
        ) { Text("+ Add Work Photo", fontSize = 16.sp) }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Add Portfolio Item") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = emoji, onValueChange = { emoji = it },
                        label = { Text("Emoji icon") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = caption, onValueChange = { caption = it },
                        label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (caption.isNotBlank()) {
                        items.add(PortfolioItem(items.size + 1, emoji, caption, "May 2026"))
                        caption = ""; showDialog = false
                    }
                }) { Text("Add") }
            },
            dismissButton = { TextButton(onClick = { showDialog = false }) { Text("Cancel") } }
        )
    }
}