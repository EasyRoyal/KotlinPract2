package ru.mirea.belenkov.module2

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

// Задание 8
@Preview(showBackground = true, widthDp = 360, heightDp = 560)
@Composable
fun WaterTracker() {
    var waterCount by rememberSaveable { mutableIntStateOf(100) }
    var consecutiveDays by rememberSaveable { mutableIntStateOf(0) }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)) {
        Text("Трекер воды", fontSize = 32.sp, fontWeight = FontWeight.Bold,
            color = Color(0xFF36588E))
        Text("$waterCount мл", Modifier.testTag("waterCount"),
            fontSize = 48.sp, fontWeight = FontWeight.Bold)
        Text("Дней подряд (1500 мл и больше): $consecutiveDays",
            Modifier.testTag("consecutiveDays"), textAlign = TextAlign.Center)
        Button(onClick = { waterCount = WaterState(waterCount, consecutiveDays).addGlass().waterCount }) {
            Text("+250 мл", fontSize = 18.sp)
        }
        OutlinedButton(onClick = {
            val next = WaterState(waterCount, consecutiveDays).finishDay()
            waterCount = next.waterCount
            consecutiveDays = next.consecutiveDays
        }) { Text("Завершить день") }
    }
}

// Задание 10
@Preview(showBackground = true, widthDp = 360)
@Composable
fun ShoppingCartScreen() {
    val context = LocalContext.current
    var cart by remember { mutableStateOf(Cart.initial()) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)) {
        cart.products.forEach { product ->
            Text("${product.name} - ${product.price} рублей")
        }
        Spacer(Modifier.height(10.dp))
        Text("Товаров на сумму: ${cart.total} рублей",
            Modifier.testTag("cartTotal"), style = MaterialTheme.typography.titleMedium)
        AddProductSection {
            cart = cart.add(Random.nextInt(0, 100))
            if (cart.freeDelivery) {
                Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
            }
        }
        RemoveProductSection(cart.products.isNotEmpty()) {
            cart = cart.removeLast()
        }
    }
}
@Composable
fun AddProductSection(onAdd: () -> Unit) {
    Button(onClick = onAdd) { Text("Добавить товар") }
}
@Composable
fun RemoveProductSection(hasProducts: Boolean, onRemove: () -> Unit) {
    if (hasProducts) {
        OutlinedButton(onClick = onRemove) { Text("Удалить товар") }
    }
}
