package com.example.widget_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.widget_app.ui.theme.*

data class WidgetItem(val id: String, val name: String, val size: String, val isActive: Boolean)

@Composable
fun HomeScreen(onSettingsClick: () -> Unit) {
    val widgets = remember {
        mutableStateListOf(
            WidgetItem("1", "WEATHER TRACKER", "2x2", true),
            WidgetItem("2", "STOCK TICKER", "4x1", false),
            WidgetItem("3", "DAILY QUOTE", "2x1", true)
        )
    }

    Scaffold(
        topBar = {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp, bottom = 16.dp, start = 16.dp, end = 16.dp)
                ) {
                    Text(
                        text = "WIDGET DISPLAY",
                        style = MaterialTheme.typography.displayLarge,
                        color = BrutalBlack
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(BrutalBlack)
                )
            }
        },
        floatingActionButton = {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .border(3.dp, BrutalBlack, RectangleShape)
                    .background(BrutalWhite)
                    .clickable { onSettingsClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Settings, contentDescription = "Settings", tint = BrutalBlack)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BrutalWhite)
                .padding(16.dp)
        ) {
            if (widgets.isEmpty()) {
                EmptyState()
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    items(widgets) { widget ->
                        WidgetCard(widget)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            BrutalistButton(
                text = "+ ADD WIDGET",
                onClick = { /* Add Widget Action */ },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun WidgetCard(widget: WidgetItem) {
    var active by remember { mutableStateOf(widget.isActive) }

    BrutalistCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = widget.name,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "SIZE: ${widget.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.Gray
                )
            }
            BrutalistToggle(checked = active, onCheckedChange = { active = it })
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Live Preview Thumbnail Placeholder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .border(2.dp, BrutalBlack, RectangleShape)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            Text("LIVE PREVIEW", style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
fun EmptyState() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .border(3.dp, BrutalBlack, RectangleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "NO WIDGETS ACTIVE",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Black
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    BrutalistTheme {
        HomeScreen(onSettingsClick = {})
    }
}
