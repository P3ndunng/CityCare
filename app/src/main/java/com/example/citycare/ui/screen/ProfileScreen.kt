package com.example.citycare.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ProfileScreen() {
    Scaffold (
        bottomBar = { BottomBar() }
    ){padding ->
        Column (
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxSize()
        ){
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = "Profile",
                modifier = Modifier.size(150.dp).align(Alignment.CenterHorizontally),
                tint = Color.Gray
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("Ndandung", style = MaterialTheme.typography.titleLarge,modifier = Modifier.align(Alignment.CenterHorizontally))
            Spacer(modifier = Modifier.height(8.dp))
            Text("ndandung@gmail.com", modifier = Modifier.align(Alignment.CenterHorizontally), Color.Gray)
            Text("081380503902", modifier = Modifier.align(Alignment.CenterHorizontally), Color.Gray)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Full Name", Modifier.padding(8.dp))
            Text("Phone Number", modifier = Modifier.padding(8.dp))
            Text("Address", modifier = Modifier.padding(8.dp))
        }
    }
}

@Preview
@Composable
private fun ProfilePreview() {
    ProfileScreen()
}