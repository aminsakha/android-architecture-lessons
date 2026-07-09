package com.example.myapplication

data class UiState(
    val numberA: String = "0",
    val numberB: String = "0",
    val selectedInput: SelectedInput = SelectedInput.A,
    val selectedOperation: CalculatorOperation = CalculatorOperation.ADD,
    val result: String = "0"
)

sealed interface UiAction {
    data class SelectInput(val input: SelectedInput) : UiAction
    data class SelectOperation(val operation: CalculatorOperation) : UiAction
    data class EnterDigit(val digit: String) : UiAction
    data object Clear : UiAction
    data object Backspace : UiAction
    data object Calculate : UiAction
}

sealed interface SideEffect {
    data class ShowToast(val message: String) : SideEffect
}
