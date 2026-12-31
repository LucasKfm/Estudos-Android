package com.app4funbr.estudosandroid.computedstate

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.computedStateOf
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.app4funbr.estudosandroid.core.ui.theme.EstudosTheme

/**
 * Exemplo 4 do artigo: combinar os dois.
 *
 * `derivedStateOf` é dono da conta cara (filtrar e agrupar, calculada uma vez por mudança) e
 * `computedStateOf` cuida do booleano barato derivado dela (`sections.isEmpty()`).
 */
@Composable
fun CombinedDemo(modifier: Modifier = Modifier) {
    var query by rememberSaveable { mutableStateOf("") }

    val sections by remember { derivedStateOf { groupMatching(sampleProducts, query) } }
    val showEmptyState by remember { computedStateOf { sections.isEmpty() } }

    Column(modifier.fillMaxSize().padding(16.dp)) {
        SearchField(query) { query = it }
        if (showEmptyState) EmptyState() else SectionList(sections)
    }
}

@Composable
private fun EmptyState() {
    Text("Nenhum produto encontrado.", Modifier.padding(top = 16.dp))
}

@Preview(showBackground = true)
@Composable
private fun CombinedDemoPreview() {
    EstudosTheme { CombinedDemo() }
}
