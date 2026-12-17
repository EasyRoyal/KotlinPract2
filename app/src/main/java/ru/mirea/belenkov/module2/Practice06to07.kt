package ru.mirea.belenkov.module2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Задание 6
@Composable
fun CircleInCorner() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Black)) {
        Image(painterResource(R.drawable.circle), "Круг",
            Modifier.align(Alignment.TopEnd))
    }
}
@Composable
fun CircleStretched() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Blue),
        contentAlignment = Alignment.Center) {
        Image(painterResource(R.drawable.circle), "Фиолетовый круг",
            Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF9C27B0)))
    }
}
@Preview(showBackground = true)
@Composable
fun CircleSamples() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CircleInCorner()
        CircleStretched()
    }
}

// Задание 7
private data class Contact(
    val name: String, val patronymic: String, val surname: String,
    val phone: String, val address: String
) {
    fun fields() = listOf("Имя: $name", "Отчество: $patronymic",
        "Фамилия: $surname", "Мобильный телефон: $phone", "Адрес: $address")
}
private val contacts = listOf(
    Contact("Евгений", "Андреевич", "Лукоянов", "+7 495 495 95 95",
        "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузнецов", "—",
        "Ивановская область, дер. Круглово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 785 78 78",
        "г. Москва, Большая Никитская, д. 43, кв. 290")
)
@Composable
private fun ContactColumn(contact: Contact, modifier: Modifier = Modifier,
    centered: Boolean = false) {
    Column(modifier, horizontalAlignment =
        if (centered) Alignment.CenterHorizontally else Alignment.Start) {
        contact.fields().forEach {
            Text(it, fontSize = 13.sp,
                textAlign = if (centered) TextAlign.Center else TextAlign.Start)
        }
    }
}
@Preview(showBackground = true, widthDp = 360)
@Composable
fun SingleContact() {
    ContactColumn(contacts.first(), Modifier.fillMaxWidth())
}
@Preview(showBackground = true, widthDp = 360)
@Composable
fun ContactList() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        contacts.forEach {
            ContactColumn(it, Modifier.fillMaxWidth().background(Color.LightGray)
                .padding(8.dp), centered = true)
        }
    }
}
@Preview(showBackground = true, widthDp = 360)
@Composable
fun ContactWithImage() {
    Row(Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        ContactColumn(contacts.first(), Modifier.weight(1f), centered = true)
        Image(painterResource(R.drawable.contact_star), "Звезда")
    }
}
@Composable
fun ContactSamples() {
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SingleContact()
        ContactList()
        ContactWithImage()
    }
}
