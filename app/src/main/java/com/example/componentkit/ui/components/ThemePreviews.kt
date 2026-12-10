package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme

@Preview(showBackground = true, name = "Light Theme Preview")
@Composable
fun ThemePreviewLight() {
    AppTheme(darkTheme = false) {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "ComponentKit Theme Preview")
                Spacer(modifier = Modifier.height(8.dp))
                StatusChip(text = "Active", type = StatusType.SUCCESS)
                Spacer(modifier = Modifier.height(8.dp))
                KitCard(title = "Sample Card", subtitle = "This is a card description.")
                Spacer(modifier = Modifier.height(8.dp))
                KitButton(text = "Click Me", onClick = {})
            }
        }
    }
}

@Preview(showBackground = true, name = "Dark Theme Preview")
@Composable
fun ThemePreviewDark() {
    AppTheme(darkTheme = true) {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "ComponentKit Theme Preview")
                Spacer(modifier = Modifier.height(8.dp))
                StatusChip(text = "Error", type = StatusType.ERROR)
                Spacer(modifier = Modifier.height(8.dp))
                KitCard(title = "Sample Card", subtitle = "This is a card description.")
                Spacer(modifier = Modifier.height(8.dp))
                KitButton(text = "Click Me", onClick = {})
            }
        }
    }
}
