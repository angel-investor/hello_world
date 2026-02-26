package com.example.hello_world

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import com.example.hello_world.ui.theme.*
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp

class CalculatorActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Hello_worldTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = SurfaceGray) {
                    CalculatorScreen()
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen() {
    var display by remember { mutableStateOf("0") }
    var currentInput by remember { mutableStateOf("") }
    var operand1 by remember { mutableStateOf(0.0) }
    var operand2 by remember { mutableStateOf(0.0) }
    var operator by remember { mutableStateOf<Char?>(null) }

    fun onButtonClick(value: String) {
        when (value) {
            "AC" -> {
                display = "0"
                currentInput = ""
                operand1 = 0.0
                operand2 = 0.0
                operator = null
            }
            "=" -> {
                if (operator != null) {
                    operand2 = currentInput.toDoubleOrNull() ?: 0.0
                    val result = when (operator) {
                        '+' -> operand1 + operand2
                        '-' -> operand1 - operand2
                        '×' -> operand1 * operand2
                        '÷' -> if (operand2 != 0.0) operand1 / operand2 else Double.NaN
                        else -> 0.0
                    }
                    display = result.toString()
                    currentInput = ""
                    operand1 = result
                    operator = null
                }
            }
            "+", "-", "×", "÷" -> {
                if (operator == null) {
                    operand1 = currentInput.toDoubleOrNull() ?: 0.0
                    operator = value[0]
                    currentInput = ""
                    display = "0"
                }
            }
            else -> {
                currentInput += value
                display = currentInput
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Surface wrapper
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFF5F5F5),
            shape = RoundedCornerShape(0.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Display Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {
                        Text(
                            text = display,
                            style = MaterialTheme.typography.displayLarge,
                            color = Color(0xFF333333),
                            modifier = Modifier.align(Alignment.BottomStart)
                        )
                        // Success green indicator
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .background(Color(0xFF8CC63F), CircleShape)
                                .align(Alignment.TopEnd)
                                .shadow(elevation = 4.dp, shape = CircleShape, ambientColor = Color(0xFF8CC63F).copy(alpha = 0.3f), spotColor = Color(0xFF8CC63F).copy(alpha = 0.3f))
                        ) {}
                    }
                }

                // Keyboard grid using LazyVerticalGrid
                val buttons = listOf(
                    "7", "8", "9", "÷",
                    "4", "5", "6", "×",
                    "1", "2", "3", "-",
                    "0", ".", "=", "+"
                )
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(buttons.size) { index ->
                        val btn = buttons[index]
                        val isOperator = btn in listOf("+", "-", "×", "÷")
                        val buttonColor = if (isOperator) Color(0xFF004B87) else Color.White
                        val textColor = if (isOperator) Color.White else Color(0xFF666666)
                        Button(
                            onClick = { onButtonClick(btn) },
                            shape = RoundedCornerShape(25.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                            modifier = Modifier
                                .aspectRatio(if (isOperator) 1.5f else 1f)
                                .fillMaxWidth()
                        ) {
                            Text(btn, color = textColor)
                        }
                    }
                }
            }
        }
    }
}
