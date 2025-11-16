package com.example.game21android

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier


@Composable
fun GameScreen(
    padding: PaddingValues,
    gamerCount: Int,
    deck: Deck,
    results: MutableList<Int>,
    changeState: () -> Unit
) {

    var gamer by rememberSaveable { mutableIntStateOf(1) }

    fun changeGamer(sum: Int) {

        results.add(sum)

        val nextGamer = gamer + 1
        if (nextGamer > gamerCount) {
            changeState()
            return
        }
        gamer = nextGamer
    }


    Column(
        modifier = Modifier
            .padding(padding)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GamerScreen(
            padding = padding,
            gamer = gamer,
            deck = deck,
        ) { sum -> changeGamer(sum) }
    }
}
