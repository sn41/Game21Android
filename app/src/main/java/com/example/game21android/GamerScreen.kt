package com.example.game21android

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun GamerScreen(
    padding: PaddingValues,
    gamer: Int,
    deck: Deck,
    changeGamer: (Int) -> Unit
) {

    var sum by rememberSaveable(gamer) { mutableIntStateOf(0) }

    val cardIds = rememberSaveable(gamer) {
        val list = mutableStateListOf<Int>()
        // вытягиваем две карты
        val id1 = deck.getId()
        list.add(id1)
        sum += getPoint(id1)

        val id2 = deck.getId()
        list.add(id2)
        sum += getPoint(id2)

        list
    }

    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .padding(padding)
            .fillMaxWidth()
            .background(color = androidx.compose.ui.graphics.Color.Green),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Играет игрок № $gamer")

        Spacer(Modifier.height(16.dp))

        Text("Сумма очков = $sum")

        Spacer(Modifier.height(16.dp))

        repeat(times = cardIds.size) { i ->
            Card(cardIds[i], deck = deck)
        }
        Spacer(Modifier.height(16.dp))
        Text("Следующую карту?")
        Row {
            Button({
                val id = deck.getId()
                cardIds.add(id)
                sum += getPoint(id)
                if (sum >= 21) {
                    showDialog = true
                }
            }) { Text("ДА") }

            Button({ changeGamer(sum) }) { Text("НЕТ") }
        }

    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = {
                if (sum == 21) Text("Вы набрали 21 очко!")
                else Text("Перебор!")
            },
//            text = { Text("Это содержимое диалогового окна.") },
            confirmButton = {
                Button(
                    onClick = {
                        // Действие при нажатии "OK"
                        showDialog = false
                        changeGamer(sum)
                    }) {
                    Text("OK")
                }
            },
//            dismissButton = {
//                Button(
//                    onClick = { showDialog = false },
//                    content = { Text("Отмена") }
//                )
//            }
        )
    }
}

@Composable
fun Card(id: Int, deck: Deck) {
    val name = deck.getName(id)
    //        println("$name, сумма очков = $sum2")
    Text(name)
}