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
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pw3.R

@Composable
fun SubstationUiLevel2() {
    var mode by remember { mutableStateOf("Нормальний") }
    var powerMw by remember { mutableIntStateOf(30) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Підстанція — керування режимами",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { mode = "Нормальний"; powerMw = 30 },
                modifier = Modifier.weight(1f)
            ) { Text("Норма", maxLines = 1) }

            Button(
                onClick = { mode = "Резервний"; powerMw = 42 },
                modifier = Modifier.weight(1f)
            ) { Text("Резерв", maxLines = 1) }

            Button(
                onClick = { mode = "Аварійний"; powerMw = 12 },
                modifier = Modifier.weight(1f)
            ) { Text("Аварія", maxLines = 1) }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Image(
            painter = painterResource(id = R.drawable.substation_img),
            contentDescription = "Обладнання підстанції",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Режим: $mode", fontSize = 18.sp)
        Text(text = "Потужність: $powerMw МВт", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
    }
}