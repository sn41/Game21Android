package com.example.game21android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.game21android.ui.theme.Game21AndroidTheme

private const val GET_GAMER_COUNT_SCREEN = 0
private const val GAME_SCREEN = 1
private const val RESULT_SCREEN = 2

class MainActivity : ComponentActivity() {
    val deck:Deck = Deck()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            Game21AndroidTheme {
                val state = rememberSaveable() { mutableIntStateOf(GET_GAMER_COUNT_SCREEN) }
                var gamerCount by rememberSaveable() { mutableIntStateOf(2) }
                val results = rememberSaveable() { mutableListOf<Int>() }

                Scaffold() { padding ->
                    when (state.intValue) {

                        GET_GAMER_COUNT_SCREEN -> GetGamerCountScreen(padding) { count ->
                            gamerCount = count
                            state.intValue = GAME_SCREEN
                        }

                        GAME_SCREEN -> GameScreen(padding, gamerCount, deck, results) {
                            state.intValue = RESULT_SCREEN
                        }

                        else -> ResultScreen(padding, results)
                    }
                }
            }
        }
    }
}
