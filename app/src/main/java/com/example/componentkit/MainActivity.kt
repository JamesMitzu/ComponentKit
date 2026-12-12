package com.example.componentkit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.components.KitButton
import com.example.componentkit.ui.components.KitButtonStyle
import com.example.componentkit.ui.components.KitCard
import com.example.componentkit.ui.components.KitTextField
import com.example.componentkit.ui.components.Status
import com.example.componentkit.ui.components.StatusChip
import com.example.componentkit.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var useDynamic by rememberSaveable { mutableStateOf(true) }
            var name by rememberSaveable { mutableStateOf("") }
            var status by remember { mutableStateOf(Status.Active) }
            var expanded by rememberSaveable { mutableStateOf(false) }

            AppTheme(dynamicColor = useDynamic) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier.padding(35.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        KitTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = "Name",
                            errorMessage = if (name.isBlank()) null else null
                        )
                        StatusChip(status = status)
                        KitButton(
                            text = "Save",
                            onClick = { status = Status.Done },
                            modifier = Modifier.fillMaxWidth()
                        )
                        KitButton(
                            text = "Tonal",
                            onClick = { status = Status.Pending },
                            style = KitButtonStyle.Tonal,
                            modifier = Modifier.fillMaxWidth()
                        )
                        KitCard(
                            title = if (name.isBlank()) "Juan" else name,
                            subtitle = "3IT-B",
                            expanded = expanded,
                            onExpandedChange = { expanded = it },
                            trailing = { StatusChip(status = status) }
                        ) {
                            Text("Details", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
