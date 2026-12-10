package com.example.componentkit.ui.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.components.KitButton
import com.example.componentkit.ui.components.KitCard
import com.example.componentkit.ui.components.KitTextField
import com.example.componentkit.ui.components.StatusChip
import com.example.componentkit.ui.components.StatusType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentShowcaseScreen(
    modifier: Modifier = Modifier
) {
    var textValue by remember { mutableStateOf("") }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("ComponentKit Showcase") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Buttons",
                style = MaterialTheme.typography.titleMedium
            )
            KitButton(
                text = "Primary Button",
                onClick = {}
            )

            Text(
                text = "Text Fields",
                style = MaterialTheme.typography.titleMedium
            )
            KitTextField(
                value = textValue,
                onValueChange = { textValue = it },
                label = "Enter text",
                placeholder = "Type something..."
            )

            Text(
                text = "Cards",
                style = MaterialTheme.typography.titleMedium
            )
            KitCard(
                title = "Featured Card",
                subtitle = "This card showcases custom styling and layout structure."
            )

            Text(
                text = "Status Chips",
                style = MaterialTheme.typography.titleMedium
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(text = "Success", type = StatusType.SUCCESS)
                StatusChip(text = "Warning", type = StatusType.WARNING)
                StatusChip(text = "Error", type = StatusType.ERROR)
                StatusChip(text = "Info", type = StatusType.INFO)
            }
        }
    }
}
