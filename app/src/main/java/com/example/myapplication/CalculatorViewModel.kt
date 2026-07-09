package com.example.myapplication

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

enum class SelectedInput {
    A,
    B
}

class CalculatorViewModel : ViewModel() {

    var numberA by mutableStateOf("0")
        private set

    var numberB by mutableStateOf("0")
        private set

    var selectedInput by mutableStateOf(SelectedInput.A)
        private set

    var selectedOperation by mutableStateOf(CalculatorOperation.ADD)
        private set

    var result by mutableStateOf("0")
        private set

    private val _sideEffects = MutableSharedFlow<String>(extraBufferCapacity = 1)
    val sideEffects: SharedFlow<String> = _sideEffects.asSharedFlow()

    fun selectInput(input: SelectedInput) {
        selectedInput = input
    }

    fun selectOperation(operation: CalculatorOperation) {
        selectedOperation = operation
    }

    fun enterDigit(digit: String) {
        val currentNumber = currentNumber()
        val updatedNumber = if (currentNumber == "0") digit else currentNumber + digit
        updateCurrentNumber(updatedNumber)
    }

    fun clear() {
        updateCurrentNumber("0")
        result = "0"
    }

    fun backspace() {
        val currentNumber = currentNumber()
        val updatedNumber = currentNumber.dropLast(1).ifEmpty { "0" }
        updateCurrentNumber(updatedNumber)
    }

    fun calculate() {
        val first = numberA.toDouble()
        val second = numberB.toDouble()

        if (selectedOperation == CalculatorOperation.DIVIDE && second == 0.0) {
            _sideEffects.tryEmit("Cannot divide by zero")
            return
        }

        val answer = when (selectedOperation) {
            CalculatorOperation.ADD -> first + second
            CalculatorOperation.SUBTRACT -> first - second
            CalculatorOperation.MULTIPLY -> first * second
            CalculatorOperation.DIVIDE -> first / second
        }

        result = formatAnswer(answer)
    }

    private fun currentNumber(): String {
        return if (selectedInput == SelectedInput.A) numberA else numberB
    }

    private fun updateCurrentNumber(value: String) {
        if (selectedInput == SelectedInput.A) {
            numberA = value
        } else {
            numberB = value
        }
    }

    private fun formatAnswer(answer: Double): String {
        if (!answer.isFinite()) return answer.toString()

        val text = answer.toString()
        return if (text.endsWith(".0")) text.dropLast(2) else text
    }
}
