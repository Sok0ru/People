package ci.nsu.moble.people

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ColorSearchAppTheme {
                ColorSearchApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColorSearchApp() {
    var searchText by remember { mutableStateOf("") }
    var currentColor by remember { mutableStateOf<Color?>(null) }

    // Список доступных цветов
    val availableColors = listOf(
        "red" to Color.Red,
        "красный" to Color.Red,
        "blue" to Color.Blue,
        "синий" to Color.Blue,
        "green" to Color.Green,
        "зеленый" to Color.Green,
        "yellow" to Color.Yellow,
        "желтый" to Color.Yellow,
        "black" to Color.Black,
        "черный" to Color.Black,
        "white" to Color.White,
        "белый" to Color.White,
        "magenta" to Color.Magenta,
        "пурпурный" to Color.Magenta,
        "cyan" to Color.Cyan,
        "голубой" to Color.Cyan,
        "gray" to Color.Gray,
        "серый" to Color.Gray
    )

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Введите желаемый цвет:",
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(top = 30.dp)
            )

            // Поле поиска цвета
            TextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Введите название цвета") }
            )

            // Кнопка с изменяемым цветом
            Button(
                onClick = {
                    val color = parseColor(searchText)
                    currentColor = color

                    // Логируем в Logcat
                    if (color != null) {
                        Log.d("COLOR_SEARCH", "Найден цвет: ${searchText.uppercase()}")
                        Log.i("COLOR_SEARCH", "Кнопка окрашена в цвет: ${searchText.uppercase()}")
                    } else {
                        Log.w("COLOR_SEARCH", "Цвет не распознан: ${searchText.uppercase()}")
                        Log.i("COLOR_SEARCH", "Кнопка осталась стандартного цвета")
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = currentColor ?: MaterialTheme.colorScheme.primary
                )
            ) {
                Text("Проверить цвет")
            }

            // Список доступных цветов
            Text(
                text = "Доступные цвета:",
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(top = 8.dp)
            )

            LazyColumn(

                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(availableColors.chunked(2)) { colorPair ->
                    Column(modifier = Modifier.padding(vertical = 4.dp)) {
                        Text(
                            text = colorPair.joinToString(" / ") { it.first },
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                if (availableColors.isEmpty()) {
                    item {
                        Text(
                            text = "Нет доступных цветов",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

// Функция для парсинга цвета из строки
fun parseColor(colorName: String): Color? {
    return when (colorName.trim().lowercase(Locale.ROOT)) {
        "red", "красный" -> Color.Red
        "blue", "синий" -> Color.Blue
        "green", "зеленый" -> Color.Green
        "yellow", "желтый" -> Color.Yellow
        "black", "черный" -> Color.Black
        "white", "белый" -> Color.White
        "magenta", "пурпурный" -> Color.Magenta
        "cyan", "голубой" -> Color.Cyan
        "gray", "серый" -> Color.Gray
        "" -> null
        else -> null
    }
}

@Composable
fun ColorSearchAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}

@Preview(showBackground = true)
@Composable
fun ColorSearchAppPreview() {
    ColorSearchAppTheme {
        ColorSearchApp()
    }
}