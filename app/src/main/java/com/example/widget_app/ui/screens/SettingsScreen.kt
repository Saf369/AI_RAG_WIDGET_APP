package com.example.widget_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.widget_app.ui.theme.*

@Composable
fun SettingsScreen(onBackClick: () -> Unit) {
    var refreshInterval by remember { mutableStateOf(15f) }
    var opacity by remember { mutableStateOf(1f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrutalWhite)
            .verticalScroll(rememberScrollState())
    ) {
        // Custom Top Bar / Back Button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            BrutalistButton(
                text = "BACK",
                onClick = onBackClick,
                modifier = Modifier.width(100.dp)
            )
        }

        BrutalistHeader("GENERAL SETTINGS")

        Column(modifier = Modifier.padding(16.dp)) {
            SettingRow("DARK MODE", true)
            SettingRow("NOTIFICATIONS", false)
            SettingRow("AUTO-REFRESH", true)
        }

        BrutalistHeader("WIDGET CUSTOMIZATION")

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "GLOBAL SIZE",
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("S", "M", "L").forEach { size ->
                    BrutalistButton(
                        text = size,
                        onClick = { },
                        modifier = Modifier.weight(1f),
                        backgroundColor = if (size == "M") BrutalAccent else BrutalWhite
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "REFRESH INTERVAL: ${refreshInterval.toInt()} MIN",
                style = MaterialTheme.typography.labelLarge
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                BrutalistButton(
                    text = "-",
                    onClick = { if (refreshInterval > 1) refreshInterval-- },
                    modifier = Modifier.size(48.dp)
                )
                Text(
                    "${refreshInterval.toInt()}",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Black
                )
                BrutalistButton(
                    text = "+",
                    onClick = { refreshInterval++ },
                    modifier = Modifier.size(48.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("OPACITY", style = MaterialTheme.typography.labelLarge)
            BrutalistSlider(
                value = opacity,
                onValueChange = { opacity = it },
                modifier = Modifier.fillMaxWidth()
            )
        }

        BrutalistHeader("PERMISSIONS")
        Column(modifier = Modifier.padding(16.dp)) {
            SettingRow("LOCATION ACCESS", false, isError = true)
            SettingRow("STORAGE ACCESS", true)
        }

        Spacer(modifier = Modifier.weight(1f))

        Column(modifier = Modifier.padding(16.dp)) {
            BrutalistButton(
                text = "RESET ALL",
                onClick = { },
                backgroundColor = BrutalWhite,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            BrutalistButton(
                text = "SAVE CHANGES",
                onClick = { },
                backgroundColor = BrutalBlack,
                contentColor = BrutalAccent,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun SettingRow(label: String, initialValue: Boolean, isError: Boolean = false) {
    var checked by remember { mutableStateOf(initialValue) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = if (isError && !checked) Color.Red else BrutalBlack
        )
        BrutalistToggle(checked = checked, onCheckedChange = { checked = it })
    }
}
