package com.example.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CalculatorViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private val _sideEffects = MutableSharedFlow<SideEffect>()
    val sideEffects: SharedFlow<SideEffect> = _sideEffects.asSharedFlow()

    fun onAction(action: UiAction) {
        when (action) {
            is UiAction.SelectInput -> selectInput(action.input)
            is UiAction.SelectOperation -> selectOperation(action.operation)
            is UiAction.EnterDigit -> enterDigit(action.digit)
            UiAction.Clear -> clear()
            UiAction.Backspace -> backspace()
            UiAction.Calculate -> calculate()
        }
    }

    private fun selectInput(input: SelectedInput) {
        _uiState.update { state ->
            state.copy(selectedInput = input)
        }
    }

    private fun selectOperation(operation: CalculatorOperation) {
        _uiState.update { state ->
            state.copy(selectedOperation = operation)
        }
    }

    private fun enterDigit(digit: String) {
        _uiState.update { state ->
            val currentNumber = currentNumber(state)
            val updatedNumber = if (currentNumber == "0") digit else currentNumber + digit
            updateCurrentNumber(state, updatedNumber)
        }
    }

    private fun clear() {
        _uiState.update { state ->
            updateCurrentNumber(state, "0").copy(result = "0")
        }
    }

    private fun backspace() {
        _uiState.update { state ->
            val currentNumber = currentNumber(state)
            val updatedNumber = currentNumber.dropLast(1).ifEmpty { "0" }
            updateCurrentNumber(state, updatedNumber)
        }
    }

    private fun calculate() {
        val state = _uiState.value
        val first = state.numberA.toDouble()
        val second = state.numberB.toDouble()

        if (state.selectedOperation == CalculatorOperation.DIVIDE && second == 0.0) {
            viewModelScope.launch {
                _sideEffects.emit(SideEffect.ShowToast("Cannot divide by zero"))
            }
            return
        }

        val answer = when (state.selectedOperation) {
            CalculatorOperation.ADD -> first + second
            CalculatorOperation.SUBTRACT -> first - second
            CalculatorOperation.MULTIPLY -> first * second
            CalculatorOperation.DIVIDE -> first / second
        }

        _uiState.update { currentState ->
            currentState.copy(result = formatAnswer(answer))
        }
    }

    private fun currentNumber(state: UiState): String {
        return if (state.selectedInput == SelectedInput.A) state.numberA else state.numberB
    }

    private fun updateCurrentNumber(state: UiState, value: String): UiState {
        return if (state.selectedInput == SelectedInput.A) {
            state.copy(numberA = value)
        } else {
            state.copy(numberB = value)
        }
    }

    private fun formatAnswer(answer: Double): String {
        val text = answer.toString()
        return if (text.endsWith(".0")) text.dropLast(2) else text
    }
}
