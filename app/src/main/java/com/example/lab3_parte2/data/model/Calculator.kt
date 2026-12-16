package com.example.lab3_parte2.data.model

/**
 * Lógica da calculadora, separada da interface para poder ser testada sozinha.
 * Recebe o texto escrito pelo utilizador e devolve o texto a mostrar como resultado.
 */
object Calculator {

    const val INVALID_INPUT_MESSAGE = "Introduza dois números válidos"
    const val DIVISION_BY_ZERO_MESSAGE = "Não é possível dividir por zero"

    fun calculate(firstInput: String, secondInput: String, operation: Operation): String {
        val firstNumber = parseNumber(firstInput)
        val secondNumber = parseNumber(secondInput)

        if (firstNumber == null || secondNumber == null) {
            return INVALID_INPUT_MESSAGE
        }
        if (operation == Operation.DIVIDE && secondNumber == 0.0) {
            return DIVISION_BY_ZERO_MESSAGE
        }

        val result = when (operation) {
            Operation.ADD -> firstNumber + secondNumber
            Operation.SUBTRACT -> firstNumber - secondNumber
            Operation.MULTIPLY -> firstNumber * secondNumber
            Operation.DIVIDE -> firstNumber / secondNumber
        }
        return formatNumber(result)
    }

    /** Aceita vírgula ou ponto como separador decimal. Devolve null se o texto não for um número. */
    private fun parseNumber(input: String): Double? =
        input.trim().replace(',', '.').toDoubleOrNull()

    /** Mostra "5" em vez de "5.0" quando o resultado é um número inteiro. */
    private fun formatNumber(number: Double): String =
        if (number % 1.0 == 0.0) number.toLong().toString() else number.toString()
}
