package com.example.citycare.ui.screen

import androidx.compose.foundation.background

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.ListAlt
import androidx.compose.material.icons.outlined.Person

import androidx.compose.material3.*

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import androidx.compose.ui.Alignment

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportViewScreen() {
    Scaffold (
        bottomBar = { BottomBar() }

    ){padding ->
        Column (
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ){
            OutlinedTextField(
                value = "",
                onValueChange = {},
                label = { Text("Search here...")},
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            //Filter
            Row (horizontalArrangement = Arrangement.spacedBy(8.dp)){
                FilterChip("Padding", true)
                FilterChip("Approved", false)
                FilterChip("Resolved", false)
                FilterChip("Rejected", false)
            }
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ){
                items(10){
                    ReportCard()
                }
            }
        }
    }
}

@Composable
fun BottomBar() {
    NavigationBar(){
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = {Icon(Icons.Default.Home, null)},
            label = { Text("Home")}
        )
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = {Icon(Icons.Outlined.ListAlt, null)},
            label = { Text("Reports")}
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = {Icon(Icons.Outlined.Person, null)},
            label = { Text("Profile")}
        )
    }
}

@Composable
fun FilterChip(text: String, selected: Boolean) {
    Button(
        onClick = {},
        colors = ButtonDefaults.buttonColors(
           containerColor =  if(selected) Color(0xFF7B61FF) else Color.LightGray
        )
    ){
        Text("text")
    }
}

@Composable
fun ReportCard() {
    Card (
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ){
        Column (modifier = Modifier.padding(16.dp)){
            Text("Illegal Dumping", fontWeight = FontWeight.Bold)
            Text("#RP-2026-001")

            Spacer(modifier = Modifier.height(8.dp))

            Text("Location: (East / B / 12 )")
            Text("Date: 11/04/2026")
            Text("Submitter: Ndandung")

            Spacer(modifier = Modifier.height(12.dp))

            Row (
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
                ){
                Button(onClick = {}
                    , modifier = Modifier.weight(1f)) {
                    Text("View")
                }
                Spacer(modifier = Modifier.width(12.dp))
                StatusBadge("Pending")
            }
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val color = when (status) {
        "Pending" -> Color(0xFFFF9800)
        "Approved" -> Color(0xFF4CAF50)
        "Resolved" -> Color(0xFF2196F3)
        "Rejected" -> Color(0xFFF44336)
        else -> Color.Gray
    }
    Text(
        text = "Pending",
        color = Color.White,
        modifier = Modifier
            .background(Color(0xFFFF9800), shape = RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}

@Preview
@Composable
private fun ReportViewPreview() {
    ReportViewScreen()
}