package com.example.tipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TipCalculatorScreen()
            }
        }
    }
}

@Composable
fun TipCalculatorScreen() {
    var bill by remember { mutableStateOf("") }
    var dishes by remember { mutableStateOf("") }
    var tip by remember { mutableFloatStateOf(0f) }

    val tipPercent = tip.roundToInt()

    val dishesCount = dishes.toIntOrNull() ?: 0
    val discount = when (dishesCount) {
        in 1..2 -> 3
        in 3..5 -> 5
        in 6..10 -> 7
        in 11..Int.MAX_VALUE -> 10
        else -> 0
    }

    val billValue = bill.toDoubleOrNull() ?: 0.0

    val discountAmount = billValue * discount / 100.0
    val discountedBill = billValue - discountAmount
    val tipAmount = discountedBill * tipPercent / 100.0
    val total = discountedBill + tipAmount

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        OutlinedTextField(
            value = bill,
            onValueChange = { bill = it },
            label = { Text("Сумма заказа") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = dishes,
            onValueChange = { dishes = it },
            label = { Text("Количество блюд") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text("Чаевые: $tipPercent%")
        Slider(
            value = tip,
            onValueChange = { tip = it },
            valueRange = 0f..25f,
            steps = 24
        )

        Spacer(Modifier.height(12.dp))

        Text("Скидка:")
        Row(modifier = Modifier.fillMaxWidth().padding(top = 10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            listOf(3, 5, 7, 10).forEach { percent ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = discount == percent,
                        onClick = {},
                        enabled = false
                    )
                    Text("$percent%")
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        Text(
            text = "Итог: %.2f ₽".format(total),
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(6.dp))
        Text("Чаевые: %.2f ₽".format(tipAmount))
        Text("Скидка: %.2f ₽".format(discountAmount))
    }
}

@Preview(showBackground = true)
@Composable
fun TipCalculatorPreview() {
    MaterialTheme {
        TipCalculatorScreen()
    }
}