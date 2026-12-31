package com.app4funbr.estudosandroid.computedstate

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.computedStateOf
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.compose.ui.tooling.preview.Preview
import com.app4funbr.estudosandroid.core.ui.theme.EstudosTheme

/** Como o botão "ir ao topo" decide se aparece. */
private enum class ReadMode(val label: String) {
    Direct("Direto"),
    Derived("derivedStateOf"),
    Computed("computedStateOf"),
}

private const val JUMP_THRESHOLD = 2

/**
 * Exemplo 1 do artigo: botão que aparece quando o usuário se afasta do topo da lista.
 *
 * A condição é uma única comparação inteira, então é o caso ideal para `computedStateOf`.
 * Troque o modo e role a lista para comparar quantas vezes o leitor recompõe.
 */
@Composable
fun ScrollDemo(modifier: Modifier = Modifier) {
    val listState = rememberLazyListState()
    var mode by remember { mutableStateOf(ReadMode.Computed) }

    val scope = rememberCoroutineScope()
    val showJumpButton = rememberShowJumpButton(listState, mode)
    val recompositions = rememberRecompositionCount()

    Column(modifier.fillMaxSize()) {
        ModeSelector(selected = mode, onSelect = { mode = it })
        RecompositionCounter(recompositions)
        Box(Modifier.fillMaxSize()) {
            ItemList(listState)
            JumpToTopButton(
                visible = showJumpButton,
                onClick = { scope.launch { listState.animateScrollToItem(0) } },
                modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
            )
        }
    }
}

/**
 * Devolve se o botão deve aparecer, lendo o estado de scroll de três formas diferentes.
 *
 * O `remember` usa [mode] como chave para recriar o estado ao trocar de modo.
 */
@Composable
private fun rememberShowJumpButton(listState: LazyListState, mode: ReadMode): Boolean {
    val state: State<Boolean> = when (mode) {
        // Sem proteção: o leitor recompõe a cada mudança de índice.
        ReadMode.Direct -> remember(listState) {
            object : State<Boolean> {
                override val value: Boolean get() = listState.firstVisibleItemIndex > JUMP_THRESHOLD
            }
        }
        ReadMode.Derived -> remember(listState) {
            derivedStateOf { listState.firstVisibleItemIndex > JUMP_THRESHOLD }
        }
        ReadMode.Computed -> remember(listState) {
            computedStateOf { listState.firstVisibleItemIndex > JUMP_THRESHOLD }
        }
    }
    return state.value
}

@Composable
private fun ModeSelector(
    selected: ReadMode,
    onSelect: (ReadMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    SingleChoiceSegmentedButtonRow(modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        ReadMode.entries.forEachIndexed { index, mode ->
            SegmentedButton(
                selected = selected == mode,
                onClick = { onSelect(mode) },
                shape = SegmentedButtonDefaults.itemShape(index, ReadMode.entries.size),
            ) { Text(mode.label, maxLines = 1) }
        }
    }
}

@Composable
private fun ItemList(listState: LazyListState, modifier: Modifier = Modifier) {
    LazyColumn(state = listState, modifier = modifier.fillMaxSize()) {
        items(200) { index ->
            Text("Mensagem $index", modifier = Modifier.fillMaxWidth().padding(16.dp))
        }
    }
}

@Composable
private fun JumpToTopButton(visible: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    AnimatedVisibility(visible = visible, modifier = modifier) {
        ExtendedFloatingActionButton(onClick = onClick) { Text("Voltar ao topo") }
    }
}

@Preview(showBackground = true)
@Composable
private fun ScrollDemoPreview() {
    EstudosTheme { ScrollDemo() }
}
