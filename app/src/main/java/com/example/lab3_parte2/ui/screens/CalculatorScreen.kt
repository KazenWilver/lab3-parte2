package com.example.lab3_parte2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab3_parte2.data.model.Calculator
import com.example.lab3_parte2.data.model.Operation
import com.example.lab3_parte2.ui.components.BackTopAppBar
import com.example.lab3_parte2.ui.theme.Lab3Parte2Theme

/** Exercício 1: calculadora simples com estado guardado em remember + mutableStateOf. */
@Composable
fun CalculatorScreen(onBackClick: () -> Unit) {
    var valueA by remember { mutableStateOf("") }
    var valueB by remember { mutableStateOf("") }
    var selectedOperation by remember { mutableStateOf<Operation?>(null) }
    var result by remember { mutableStateOf("") }

    fun onOperationClick(operation: Operation) {
        selectedOperation = operation
        result = Calculator.calculate(valueA, valueB, operation)
    }

    Scaffold(
        topBar = { BackTopAppBar(title = "Calculadora", onBackClick = onBackClick) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            NumberField(label = "Valor A", value = valueA, onValueChange = { valueA = it })
            NumberField(label = "Valor B", value = valueB, onValueChange = { valueB = it })

            OperationButtons(
                selectedOperation = selectedOperation,
                onOperationClick = ::onOperationClick
            )

            Text(
                text = "Resultado: $result",
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}

@Composable
private fun NumberField(label: String, value: String, onValueChange: (String) -> Unit) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = Modifier.fillMaxWidth()
    )
}

/** Um botão por operação. O botão da última operação escolhida fica destacado. */
@Composable
private fun OperationButtons(
    selectedOperation: Operation?,
    onOperationClick: (Operation) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Operation.entries.forEach { operation ->
            val isSelected = operation == selectedOperation
            Button(
                onClick = { onOperationClick(operation) },
                modifier = Modifier.weight(1f),
                colors = if (isSelected) {
                    ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                } else {
                    ButtonDefaults.buttonColors()
                }
            ) {
                Text(text = operation.symbol, style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CalculatorScreenPreview() {
    Lab3Parte2Theme {
        CalculatorScreen(onBackClick = {})
    }
}
