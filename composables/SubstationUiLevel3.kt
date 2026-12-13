package com.example.pw3.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pw3.R

@Composable
fun SubstationUiLevel3() {
    var mode by remember { mutableStateOf("Нормальний") }
    var powerMw by remember { mutableIntStateOf(30) }
    var note by remember { mutableStateOf("Усі секції шин під напругою") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Підстанція — детальний моніторинг",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OperationModeButton(
                title = "Норма",
                power = 30,
                modifier = Modifier.weight(1f)
            ) { name, value ->
                mode = name
                powerMw = value
                note = "Усі секції шин під напругою"
            }
            OperationModeButton(
                title = "Резерв",
                power = 44,
                modifier = Modifier.weight(1f)
            ) { name, value ->
                mode = name
                powerMw = value
                note = "Задіяно резервний трансформатор Т2"
            }
            OperationModeButton(
                title = "Аварія",
                power = 12,
                modifier = Modifier.weight(1f)
            ) { name, value ->
                mode = name
                powerMw = value
                note = "Спрацювало АВР, навантаження обмежено"
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Image(
            painter = painterResource(id = R.drawable.substation_img),
            contentDescription = "Підстанція з автоматизованим управлінням",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))

        SubstationStatusCard(mode = mode, powerMw = powerMw, note = note)
    }
}

@Composable
fun OperationModeButton(
    title: String,
    power: Int,
    modifier: Modifier = Modifier,
    onSelect: (String, Int) -> Unit
) {
    Button(
        onClick = { onSelect(title, power) },
        modifier = modifier
    ) {
        Text(text = title, maxLines = 1)
    }
}

@Composable
fun SubstationStatusCard(mode: String, powerMw: Int, note: String) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Режим роботи: $mode", fontSize = 18.sp)
            Text(
                text = "Активна потужність: $powerMw МВт",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(text = "Стан автоматики: $note", fontSize = 15.sp)
        }
    }
}