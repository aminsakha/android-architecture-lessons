package com.example.myapplication

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.component.KeypadButton
import com.example.myapplication.component.NumberBox
import com.example.myapplication.component.OperationButton
import com.example.myapplication.component.ResultCard
import com.example.myapplication.ui.theme.AccentBlue
import com.example.myapplication.ui.theme.ScreenBackground

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.sideEffects.collect { sideEffect ->
            when (sideEffect) {
                is SideEffect.ShowToast -> {
                    Toast.makeText(context, sideEffect.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(start = 24.dp, top = 32.dp, end = 24.dp, bottom = 128.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ResultCard(result = uiState.result)

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                NumberBox(
                    label = "Number  A",
                    value = uiState.numberA,
                    selected = uiState.selectedInput == SelectedInput.A,
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.onAction(UiAction.SelectInput(SelectedInput.A)) }
                )
                NumberBox(
                    label = "Number  B",
                    value = uiState.numberB,
                    selected = uiState.selectedInput == SelectedInput.B,
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.onAction(UiAction.SelectInput(SelectedInput.B)) }
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                maxItemsInEachRow = 4
            ) {
                OperationButton("+") { viewModel.onAction(UiAction.SelectOperation(CalculatorOperation.ADD)) }
                OperationButton("−") { viewModel.onAction(UiAction.SelectOperation(CalculatorOperation.SUBTRACT)) }
                OperationButton("×") { viewModel.onAction(UiAction.SelectOperation(CalculatorOperation.MULTIPLY)) }
                OperationButton("÷") { viewModel.onAction(UiAction.SelectOperation(CalculatorOperation.DIVIDE)) }
            }

            Spacer(modifier = Modifier.height(34.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                maxItemsInEachRow = 3
            ) {
                val keys = listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "C", "0", "⌫")
                keys.forEach { key ->
                    KeypadButton(
                        text = key,
                        modifier = Modifier.weight(1f),
                        isClear = key == "C",
                        onClick = {
                            when (key) {
                                "C" -> viewModel.onAction(UiAction.Clear)
                                "⌫" -> viewModel.onAction(UiAction.Backspace)
                                else -> viewModel.onAction(UiAction.EnterDigit(key))
                            }
                        }
                    )
                }
            }
        }

        Button(
            onClick = { viewModel.onAction(UiAction.Calculate) },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(start = 24.dp, end = 24.dp, bottom = 32.dp)
                .fillMaxWidth()
                .heightIn(min = 72.dp)
                .shadow(16.dp, RoundedCornerShape(36.dp), clip = false),
            shape = RoundedCornerShape(36.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AccentBlue)
        ) {
            Text(
                text = "Calculate",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
