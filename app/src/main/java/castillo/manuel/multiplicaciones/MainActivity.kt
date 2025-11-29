package castillo.manuel.multiplicaciones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MultiplicationApp()
        }
    }
}

@Composable
fun MultiplicationApp() {
    var num1 by remember { mutableStateOf(Random.nextInt(1, 10)) }
    var num2 by remember { mutableStateOf(Random.nextInt(1, 10)) }
    var userAnswer by remember { mutableStateOf(TextFieldValue("")) }
    var feedback by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "¿Cuánto es $num1 × $num2 ?", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = userAnswer,
            onValueChange = { userAnswer = it },
            label = { Text("Tu respuesta") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val answer = userAnswer.text.toIntOrNull()
            feedback = if (answer == num1 * num2) {
                "¡Correcto!"
            } else {
                "Incorrecto. Intenta de nuevo."
            }
        }) {
            Text("Verificar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = feedback, style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            num1 = Random.nextInt(1, 10)
            num2 = Random.nextInt(1, 10)
            userAnswer = TextFieldValue("")
            feedback = ""
        }) {
            Text("Siguiente")
        }
    }
}
