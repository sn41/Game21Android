package com.example.game21android

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun GetGamerCountScreen(padding: PaddingValues, changeState: (Int) -> Unit) {


    Column(
        modifier = Modifier
            .padding(padding)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
//        Text("GetGamerCountScreen")
        Text("Количество игроков")
        Button(onClick = {changeState(2)}) {
            Text("Два")
        }
        Button(onClick = {changeState(2)}) {
            Text("Три")
        }
        Button(onClick = {changeState(2)}) {
            Text("Четыре")
        }
    }
}