package com.example.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                CalculadoraIMC()
            }
        }
    }
}

@Composable
fun CalculadoraIMC() {

    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Calculadora de IMC",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (m)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                val pesoValor = peso.replace(",", ".").toFloatOrNull()
                val alturaValor = altura.replace(",", ".").toFloatOrNull()

                if (
                    pesoValor != null &&
                    alturaValor != null &&
                    pesoValor > 0 &&
                    alturaValor > 0
                ) {

                    val imc = pesoValor / (alturaValor * alturaValor)

                    val classificacao = when {
                        imc < 18.5 -> "Abaixo do peso"
                        imc < 25 -> "Peso normal"
                        imc < 30 -> "Sobrepeso"
                        else -> "Obesidade"
                    }

                    resultado = String.format(
                        Locale("pt", "BR"),
                        "Seu IMC: %.2f\nClassificação: %s",
                        imc,
                        classificacao
                    )

                } else {
                    resultado = "Informe um peso e uma altura válidos."
                }
            }
        ) {
            Text("Calcular IMC")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = resultado,
            fontSize = 18.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CalculadoraIMCPreview() {
    MaterialTheme {
        CalculadoraIMC()
    }
}
