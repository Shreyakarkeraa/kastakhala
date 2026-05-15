package com.kashta.kala.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstimatorScreen(modifier: Modifier = Modifier) {
    var length by remember { mutableStateOf("") }
    var width by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var selectedWood by remember { mutableStateOf("Teak") }
    var labourCost by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val woodPrices = mapOf("Teak" to 150f, "Sal" to 80f, "Pine" to 60f, "Mango" to 50f, "Bamboo" to 30f)

    val l = length.toFloatOrNull() ?: 0f
    val w = width.toFloatOrNull() ?: 0f
    val h = height.toFloatOrNull() ?: 0f
    val sqFt = if (l > 0 && w > 0 && h > 0) (2*l*h + 2*w*h + l*w) / 144f else 0f
    val cuFt = if (l > 0 && w > 0 && h > 0) (l * w * h) / 1728f else 0f
    val pricePerSqFt = woodPrices[selectedWood] ?: 0f
    val materialCost = sqFt * pricePerSqFt
    val labour = labourCost.toFloatOrNull() ?: 0f
    val total = materialCost + labour

    Column(modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        TopAppBar(
            title = { Text("🪵 Material Estimator", fontWeight = FontWeight.Bold) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF1B5E20), titleContentColor = Color.White
            )
        )
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Enter Dimensions (inches)", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            OutlinedTextField(value = length, onValueChange = { length = it },
                label = { Text("Length") }, modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = width, onValueChange = { width = it },
                label = { Text("Width") }, modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = height, onValueChange = { height = it },
                label = { Text("Height") }, modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))

            Text("Select Wood Type", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                OutlinedTextField(value = "$selectedWood — ₹${woodPrices[selectedWood]}/sq.ft",
                    onValueChange = {}, readOnly = true, modifier = Modifier.fillMaxWidth().menuAnchor(),
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) })
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    woodPrices.keys.forEach { wood ->
                        DropdownMenuItem(text = { Text("$wood — ₹${woodPrices[wood]}/sq.ft") },
                            onClick = { selectedWood = wood; expanded = false })
                    }
                }
            }

            OutlinedTextField(value = labourCost, onValueChange = { labourCost = it },
                label = { Text("Labour Cost (₹)") }, modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))

            if (sqFt > 0) {
                Card(modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("📊 Estimate Summary", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Divider()
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Area required"); Text("%.2f sq.ft".format(sqFt))
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Volume"); Text("%.3f cu.ft".format(cuFt))
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Material cost"); Text("₹%.0f".format(materialCost))
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Labour cost"); Text("₹%.0f".format(labour))
                        }
                        Divider()
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("TOTAL", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1B5E20))
                            Text("₹%.0f".format(total), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1B5E20))
                        }
                    }
                }
            }
        }
    }
}