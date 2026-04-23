package com.example.citycare.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun ResolveReportScreen() {
    Scaffold{ padding ->
        Column (
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ){
            Text(
                text = "Resolve Report",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            Card (
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ){
                Column (
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ){
                    Text("DD/MM/YYYY-Status", style = MaterialTheme.typography.titleMedium,fontWeight = FontWeight.Bold)
                    Text("Name of the violator")
                    Text("Location")
                    Text("Name Of the public facility")
                    Text("Violation type")

                    Button(onClick = {},
                        content = { Text("Show Evidence")}
                    )
                }
            }
            Card(modifier = Modifier.fillMaxWidth().padding(16.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column (modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "Submit Clarification",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Row (
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ){
                        Column (
                            modifier = Modifier
                                .weight(1f)
                                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                                .clip(RoundedCornerShape(8.dp)),
                        ){
                            DocumentRow(label = "Clarification document 1", isHeader = true)
                            Divider(color = Color.LightGray, thickness = 1.dp)
                            DocumentRow(label = "Clarification document 2")
                            Divider(color = Color.LightGray, thickness = 1.dp)
                            DocumentRow(label = "Clarification document 3")

                        }
                        Column (
                            modifier = Modifier
                                .padding(start = 12.dp)
                                .fillMaxHeight(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceBetween
                        ){
                            Icon(
                                imageVector = Icons.Default.UploadFile,
                                contentDescription = "Upload",
                                modifier = Modifier.size(70.dp)
                            )
                            Button(onClick = {}) {
                                Text("Submit")
                            }
                        }
                    }
                }
            }

            Card (
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ){
                Column (
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ){
                    Text(
                        text = "Submit Payment Evidence",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Row (
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Column (
                            modifier = Modifier
                                .weight(1f)
                                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                                .clip(RoundedCornerShape(8.dp)),
                        ){
                            PaymentEvidenceRow(label = "Payment Evidence 1", isHeader = true)
                            Divider(color = Color.LightGray, thickness = 1.dp)
                            PaymentEvidenceRow(label = "Payment Evidence 2")
                        }
                        Column (
                            modifier = Modifier
                                .padding(start = 12.dp)
                                .fillMaxHeight(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceBetween
                        ){
                            Icon(
                                imageVector = Icons.Default.UploadFile,
                                contentDescription = "Upload",
                                modifier = Modifier.size(70.dp)
                            )
                            Button(onClick = {}) {
                                Text("Submit")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PaymentEvidenceRow(label: String, isHeader: Boolean = false) {
    Row (
        modifier = Modifier
            .fillMaxWidth()
            .background(if (isHeader) Color(0xFFB0BEC5) else Color.White)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            color = if (isHeader) Color.White else Color.Black,
            fontWeight = if (isHeader) FontWeight.Bold else FontWeight.Normal,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = "Show",
            color = Color.Blue,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(start = 8.dp)
                .clickable {  }
        )
    }
}

@Composable
fun DocumentRow(label: String, isHeader: Boolean =  false) {
    Row (
        modifier = Modifier
            .fillMaxWidth()
            .background(if (isHeader) Color(0xFFB0BEC5) else Color.White)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            color = if (isHeader) Color.White else Color.Black,
            fontWeight = if (isHeader) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = "Show",
            color = Color.Blue,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable {  }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ResolveReportPreview() {
    ResolveReportScreen()
}