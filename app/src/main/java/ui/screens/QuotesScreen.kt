package com.kashta.kala.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

data class Quote(
    val id: Int,
    val customerName: String,
    val designName: String,
    val totalAmount: Float,
    val date: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuotesScreen(modifier: Modifier = Modifier) {
    val quotes = remember {
        mutableStateListOf(
            Quote(1, "Ramesh Kumar", "Wardrobe", 12500f, "10 May 2026"),
            Quote(2, "Sunita Devi", "Sofa Set", 8200f, "08 May 2026"),
            Quote(3, "Arjun Patel", "King Bed", 9800f, "05 May 2026"),
        )
    }
    var showDialog by remember { mutableStateOf(false) }
    var customerName by remember { mutableStateOf("") }
    var designName by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }

    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("📋 Saved Quotes", fontWeight = FontWeight.Bold) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF1B5E20), titleContentColor = Color.White
            )
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(quotes) { quote ->
                Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(3.dp)) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(quote.customerName, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(quote.designName, color = Color.Gray, fontSize = 13.sp)
                            Text(quote.date, color = Color.Gray, fontSize = 12.sp)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("₹%.0f".format(quote.totalAmount),
                                fontWeight = FontWeight.Bold, fontSize = 18.sp,
                                color = Color(0xFF1B5E20))
                            IconButton(onClick = { quotes.remove(quote) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                            }
                        }
                    }
                }
            }
        }
        Button(
            onClick = { showDialog = true },
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E20))
        ) { Text("+ New Quote", fontSize = 16.sp) }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("New Quote") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = customerName, onValueChange = { customerName = it },
                        label = { Text("Customer Name") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = designName, onValueChange = { designName = it },
                        label = { Text("Design / Item") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = amount, onValueChange = { amount = it },
                        label = { Text("Total Amount (₹)") }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (customerName.isNotBlank() && amount.isNotBlank()) {
                        val today = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
                        quotes.add(Quote(quotes.size + 1, customerName, designName, amount.toFloatOrNull() ?: 0f, today))
                        customerName = ""; designName = ""; amount = ""
                        showDialog = false
                    }
                }) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { showDialog = false }) { Text("Cancel") } }
        )
    }
}