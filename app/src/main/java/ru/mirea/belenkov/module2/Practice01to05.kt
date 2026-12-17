package ru.mirea.belenkov.module2

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Задание 1
@Composable
fun Hello(name: String?) {
    Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
        Text(if (name == null) "Имя не задано" else "Привет, $name!")
    }
}

// Задание 2
@Preview(name = "portrait", showSystemUi = true,
    device = "spec:width=360dp,height=720dp,orientation=portrait")
@Preview(name = "landscape", showSystemUi = true,
    device = "spec:width=360dp,height=720dp,orientation=landscape")
@Preview(name = "round", showSystemUi = true, showBackground = true,
    backgroundColor = 0xFFFFFF00, device = "spec:width=200dp,height=200dp,isRound=true")
@Composable
fun HelloPreview() {
    MaterialTheme { Hello("Матвей") }
}

// Задание 3
@Preview(showBackground = true, widthDp = 360)
@Composable
fun TextSamples() {
    val description = stringResource(R.string.compose_description)
    Column(
        Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(description, Modifier.fillMaxWidth(), color = Color(0xFF168A24),
            fontSize = 16.sp, fontStyle = FontStyle.Italic, textAlign = TextAlign.Center)
        Text(description, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(description, Modifier.fillMaxWidth().background(Color.Green),
            style = TextStyle(color = Color.Black, fontSize = 24.sp,
                textDecoration = TextDecoration.Underline,
                textIndent = TextIndent(firstLine = 48.sp)))
    }
}

// Задание 4
@Preview(showBackground = true, widthDp = 360)
@Composable
fun PracticeButton() {
    Button(onClick = {}, modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray,
            contentColor = Color.Black)) {
        Text("Нажми на меня")
    }
}

// Задание 5
@Preview(showBackground = true, widthDp = 360)
@Composable
fun InitialsBadge() {
    Box(Modifier.fillMaxWidth().height(100.dp).background(Color.LightGray)
        .padding(vertical = 16.dp), contentAlignment = Alignment.Center) {
        Surface(
            Modifier.fillMaxHeight().aspectRatio(1f, matchHeightConstraintsFirst = true),
            shape = CircleShape, color = Color(0xFFFF5722), contentColor = Color.Black
        ) {
            Box(contentAlignment = Alignment.Center) { Text("МБ") }
        }
    }
}
