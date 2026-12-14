package com.example.componentkit.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
annotation class ThemePreviews

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitTextField(value = "Juan", onValueChange = {}, label = "Name", modifier = Modifier.padding(16.dp))
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldErrorPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitTextField(
                value = "",
                onValueChange = {},
                label = "Name",
                errorMessage = "Name is required",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatusChip(status = Status.Pending)
                StatusChip(status = Status.Active)
                StatusChip(status = Status.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardCollapsedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "Juan",
                subtitle = "3IT-B",
                expanded = false,
                onExpandedChange = {},
                modifier = Modifier.padding(16.dp),
                trailing = { StatusChip(status = Status.Active) }
            ) {
                Text("Details", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardExpandedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "Juan",
                subtitle = "3IT-B",
                expanded = true,
                onExpandedChange = {},
                modifier = Modifier.padding(16.dp),
                trailing = { StatusChip(status = Status.Active) }
            ) {
                Text("Details", style = MaterialTheme.typography.bodySmall)
                Text("More info here", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

// Extension — KitSearchBar previews — IDAGDAG MO TO SA DULO NG PREVIEWS FILE MO

@ThemePreviews
@Composable
private fun KitSearchBarEmptyPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitSearchBar(value = "", onValueChange = {}, modifier = Modifier.padding(16.dp))
        }
    }
}

@ThemePreviews
@Composable
private fun KitSearchBarWithTextPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitSearchBar(value = "Juan", onValueChange = {}, modifier = Modifier.padding(16.dp))
        }
    }
}
