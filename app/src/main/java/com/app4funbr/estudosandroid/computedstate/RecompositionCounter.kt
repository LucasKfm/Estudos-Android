package com.app4funbr.estudosandroid.computedstate

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Conta quantas vezes o composable que a chama foi recomposto.
 *
 * É uma sonda de diagnóstico, como a `RecompositionProbe` sugerida no artigo: o contador é
 * incrementado durante a composição de propósito, para o número exibido ser exato.
 * Não use esse padrão em código de produção.
 */
@Composable
fun rememberRecompositionCount(): Int {
    val holder = remember { IntArray(1) }
    return ++holder[0]
}

/** Exibe a contagem de recomposições recebida em [count]. */
@Composable
fun RecompositionCounter(count: Int, modifier: Modifier = Modifier) {
    Text(
        text = "Recomposições do leitor: $count",
        style = MaterialTheme.typography.labelLarge,
        modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp),
    )
}
