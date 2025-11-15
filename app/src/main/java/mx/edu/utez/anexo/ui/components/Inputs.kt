package mx.edu.utez.anexo.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*

@Composable
fun SimpleTextField(label: String, initial: String = "", onChange: (String)->Unit) {
    var value by remember { mutableStateOf(initial) }
    Column {
        OutlinedTextField(
            value = value,
            onValueChange = {
                value = it
                onChange(it)
            },
            label = { Text(label) },
            modifier = androidx.compose.ui.Modifier.fillMaxWidth()
        )
    }
}
