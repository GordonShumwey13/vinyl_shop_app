package com.example.pizza_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    PizzaCalculatorScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PizzaCalculatorScreen() {
    // Базові ціни за розмір (грн)
    val sizeOptions = listOf("Мала (25 см)", "Середня (30 см)", "Велика (35 см)")
    val basePrices = listOf(149.0, 199.0, 249.0)
    val toppingPrice = 25.0
    val deliveryFee = 60.0

    var sizeIndex by remember { mutableStateOf(1) } // за замовчуванням "Середня"
    val toppingsList = listOf("Сир", "Пепероні", "Гриби", "Оливки")
    var selectedToppings by remember { mutableStateOf(setOf<String>()) }
    var delivery by remember { mutableStateOf(false) }
    var total by remember { mutableStateOf(0.0) }

    fun recalc() {
        val base = basePrices[sizeIndex]
        val toppingsCost = selectedToppings.size * toppingPrice
        val deliveryCost = if (delivery) deliveryFee else 0.0
        total = base + toppingsCost + deliveryCost
    }

    LaunchedEffect(sizeIndex, selectedToppings, delivery) { recalc() }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Розрахунок вартості піци") }) }
    ) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Розмір (SegmentedButtons)
            Text("Розмір", style = MaterialTheme.typography.titleMedium)
            SingleChoiceChips(
                options = sizeOptions,
                selectedIndex = sizeIndex,
                onSelected = { sizeIndex = it }
            )

            // Топінги
            Text("Оберіть топінги", style = MaterialTheme.typography.titleMedium)
            FlowWrap {
                toppingsList.forEach { t ->
                    FilterChipX(
                        text = t,
                        selected = t in selectedToppings,
                        onToggle = {
                            selectedToppings =
                                if (t in selectedToppings) selectedToppings - t
                                else selectedToppings + t
                        }
                    )
                }
            }

            // Доставка
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Потрібна доставка")
                Switch(checked = delivery, onCheckedChange = { delivery = it })
            }

            // Кнопка (можна й без неї — перерахунок уже реактивний)
            Button(
                onClick = { recalc() },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Розрахувати") }

            // Результат
            Text(
                text = "Вартість: %.2f грн".format(Locale("uk"), total),
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}

/** ---------- Допоміжні Composable ---------- **/

@Composable
fun SingleChoiceChips(
    options: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit
) {
    FlowWrap {
        options.forEachIndexed { idx, label ->
            AssistChip(
                onClick = { onSelected(idx) },
                label = { Text(label) },
                leadingIcon = if (idx == selectedIndex) {
                    { Icon(Icons.Default.Check, contentDescription = null) }
                } else null,
                colors = AssistChipDefaults.assistChipColors()
            )
        }
    }
}

@Composable
fun FilterChipX(text: String, selected: Boolean, onToggle: () -> Unit) {
    FilterChip(
        selected = selected,
        onClick = onToggle,
        label = { Text(text) }
    )
}

/**
 * Простий контейнер, що переносить елементи на новий ряд (міні-аналог FlowRow без дод. залежностей).
 */
@Composable
fun FlowWrap(
    modifier: Modifier = Modifier,
    horizontalGap: Int = 8,
    verticalGap: Int = 8,
    content: @Composable () -> Unit
) {
    // Легкий спосіб: використовуємо Column з Row-ами і заповнювачами
    // Щоб не ускладнювати, у демо залишимо просту колонку з обгортанням вручну:
    // (Для production краще взяти Accompanist FlowLayout або LazyVerticalGrid.)
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(verticalGap.dp)) {
        var row = mutableListOf<@Composable () -> Unit>()
        // Спрощено: в реальному застосунку використайте FlowRow з Accompanist
        content() // елементи вже відрендеряться, тож для демо FlowWrap може бути пустим контейнером
    }
}
