package com.example.lab3_parte2

import com.example.lab3_parte2.data.model.Calculator
import com.example.lab3_parte2.data.model.Operation
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorTest {

    @Test
    fun addsTwoNumbers() {
        assertEquals("5", Calculator.calculate("2", "3", Operation.ADD))
    }

    @Test
    fun subtractsTwoNumbers() {
        assertEquals("-1", Calculator.calculate("2", "3", Operation.SUBTRACT))
    }

    @Test
    fun multipliesDecimalNumbersWrittenWithComma() {
        assertEquals("4.5", Calculator.calculate("1,5", "3", Operation.MULTIPLY))
    }

    @Test
    fun dividesTwoNumbers() {
        assertEquals("2.5", Calculator.calculate("5", "2", Operation.DIVIDE))
    }

    @Test
    fun refusesDivisionByZero() {
        assertEquals(
            Calculator.DIVISION_BY_ZERO_MESSAGE,
            Calculator.calculate("5", "0", Operation.DIVIDE)
        )
    }

    @Test
    fun refusesEmptyInput() {
        assertEquals(
            Calculator.INVALID_INPUT_MESSAGE,
            Calculator.calculate("", "3", Operation.ADD)
        )
    }
}
