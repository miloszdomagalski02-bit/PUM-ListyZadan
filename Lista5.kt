import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RectangleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.sp

// Zad 1

@Composable
fun CounterExample() {

    var counter by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = counter.toString(),
            fontSize = 120.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row {
            Button(onClick = { counter-- }) {
                Text("-")
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button(onClick = { counter = 0 }) {
                Text("RESET")
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button(onClick = { counter++ }) {
                Text("+")
            }
        }
    }
}

// Zad 2

@Composable
fun CalculatorApp() {

    var num1 by rememberSaveable { mutableStateOf("") }
    var num2 by rememberSaveable { mutableStateOf("") }
    var result by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = num1,
            onValueChange = { num1 = it },
            label = { Text("Liczba 1") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        OutlinedTextField(
            value = num2,
            onValueChange = { num2 = it },
            label = { Text("Liczba 2") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row {

            Button(onClick = {
                val a = num1.toIntOrNull() ?: 0
                val b = num2.toIntOrNull() ?: 0
                result = (a + b).toString()
            }) {
                Text("+")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {
                val a = num1.toIntOrNull() ?: 0
                val b = num2.toIntOrNull() ?: 0
                result = (a - b).toString()
            }) {
                Text("-")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {
                val a = num1.toIntOrNull() ?: 0
                val b = num2.toIntOrNull() ?: 0
                result = (a * b).toString()
            }) {
                Text("*")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {
                val a = num1.toIntOrNull() ?: 0
                val b = num2.toIntOrNull() ?: 0

                result =
                    if (b == 0)
                        "Nie dziel przez 0"
                    else
                        (a / b).toString()
            }) {
                Text("/")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Wynik: $result",
            fontSize = 24.sp
        )
    }
}