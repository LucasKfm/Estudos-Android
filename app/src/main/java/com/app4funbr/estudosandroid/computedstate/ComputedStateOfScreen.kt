package com.app4funbr.estudosandroid.computedstate

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.app4funbr.estudosandroid.core.ui.theme.EstudosTheme

/** As quatro demonstrações do artigo, uma por aba. */
private enum class Demo(val label: String) {
    Scroll("Scroll"),
    Form("Formulário"),
    Catalog("Catálogo"),
    Combined("Combinado"),
}

/**
 * Exemplo do artigo *"Skip the Cache: When computedStateOf Beats derivedStateOf in Compose"*.
 *
 * Ideia central: `derivedStateOf` guarda o resultado em cache; `computedStateOf` (Compose Runtime
 * 1.13+) executa o bloco a cada leitura. Para condições simples o cache custa mais que refazer a
 * conta; para trabalho pesado ou que aloca objetos, o cache compensa.
 */
@Composable
fun ComputedStateOfScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    var selected by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        modifier = modifier,
        topBar = { ComputedStateOfTopBar(onBack) },
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            DemoTabBar(selected = selected, onSelect = { selected = it })
            DemoContent(Demo.entries[selected])
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ComputedStateOfTopBar(onBack: () -> Unit) {
    TopAppBar(
        title = { Text("computedStateOf") },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
            }
        },
    )
}

@Composable
private fun DemoTabBar(selected: Int, onSelect: (Int) -> Unit, modifier: Modifier = Modifier) {
    PrimaryTabRow(selectedTabIndex = selected, modifier = modifier) {
        Demo.entries.forEachIndexed { index, demo ->
            Tab(
                selected = selected == index,
                onClick = { onSelect(index) },
                text = { Text(demo.label) },
            )
        }
    }
}

@Composable
private fun DemoContent(demo: Demo) {
    when (demo) {
        Demo.Scroll -> ScrollDemo()
        Demo.Form -> FormDemo()
        Demo.Catalog -> CatalogDemo()
        Demo.Combined -> CombinedDemo()
    }
}

@Preview(showBackground = true)
@Composable
private fun ComputedStateOfScreenPreview() {
    EstudosTheme { ComputedStateOfScreen(onBack = {}) }
}
