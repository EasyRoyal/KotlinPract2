package ru.mirea.belenkov.module2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val requested = intent.getIntExtra("task", 1)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    PracticeApp(requested)
                }
            }
        }
    }
}

private val titles = linkedMapOf(
    1 to "Приветствие", 2 to "Предпросмотр", 3 to "Текст",
    4 to "Кнопка", 5 to "Инициалы", 6 to "Векторное изображение",
    7 to "Контакты", 8 to "Трекер воды", 10 to "Корзина"
)

@Composable
fun PracticeApp(initialTask: Int) {
    var task by rememberSaveable { mutableIntStateOf(initialTask.takeIf { it in titles } ?: 0) }
    BackHandler(enabled = task != 0) { task = 0 }
    Column(Modifier.fillMaxSize()) {
        if (task == 0) {
            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Модуль 2", style = MaterialTheme.typography.headlineMedium)
                Text("Беленков М. А. — ИКБО-64-24")
                titles.forEach { (number, title) ->
                    Button(onClick = { task = number }, modifier = Modifier.fillMaxWidth()) {
                        Text("$number. $title")
                    }
                }
                Text("Задание 9: UI-тесты трекера запускаются отдельно.")
            }
        } else {
            TextButton(onClick = { task = 0 }) { Text("К заданиям") }
            Text("$task. ${titles.getValue(task)}",
                Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                style = MaterialTheme.typography.titleLarge)
            Box(Modifier.weight(1f).fillMaxWidth()) {
                when (task) {
                    1 -> Hello(BuildConfig.GREETING_NAME)
                    2 -> HelloPreview()
                    3 -> TextSamples()
                    4 -> PracticeButton()
                    5 -> InitialsBadge()
                    6 -> CircleSamples()
                    7 -> ContactSamples()
                    8 -> WaterTracker()
                    10 -> ShoppingCartScreen()
                }
            }
        }
    }
}
