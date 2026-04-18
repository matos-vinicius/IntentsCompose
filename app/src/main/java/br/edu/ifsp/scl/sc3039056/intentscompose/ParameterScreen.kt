package br.edu.ifsp.scl.sc3039056.intentscompose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3039056.intentscompose.ui.theme.IntentsComposeTheme

@Composable
fun ParameterScreen(
    initialValue: String,
    onSave: (String) -> Unit
) {
    var text by remember { mutableStateOf(initialValue) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
    ) {

        TextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier.fillMaxWidth(),
            textStyle = TextStyle(fontSize = 24.sp)
        )

        Button(
            onClick = { onSave(text) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save and quit")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ParameterScreenPreview() {
    IntentsComposeTheme {
        ParameterScreen(
            initialValue = "Exemplo",
            onSave = {}
        )
    }
}