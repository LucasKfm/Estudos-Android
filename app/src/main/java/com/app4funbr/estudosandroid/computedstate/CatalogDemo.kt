package com.app4funbr.estudosandroid.computedstate

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
 * Exemplo 3 do artigo: catálogo filtrado e agrupado. **Fica com `derivedStateOf`.**
 *
 * O bloco filtra a lista e cria novos `Map` e `List`, e o resultado é lido por vários
 * composables. Sem cache, cada leitura repetiria o filtro e a alocação; o cache compensa.
 */
@Composable
fun CatalogDemo(modifier: Modifier = Modifier) {
    var query by rememberSaveable { mutableStateOf("") }
    val sections by remember { derivedStateOf { groupMatching(sampleProducts, query) } }

    Column(modifier.fillMaxSize().padding(16.dp)) {
        SearchField(query) { query = it }
        SectionHeaderRow(sections.keys)
        SectionList(sections)
        Summary(totalMatches = sections.values.sumOf { it.size })
    }
}

@Composable
internal fun SearchField(query: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onChange,
        label = { Text("Buscar produto (ex.: laranja)") },
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun SectionHeaderRow(categories: Set<Category>) {
    Text(
        text = "Categorias: " + categories.joinToString { it.label },
        style = MaterialTheme.typography.labelLarge,
        modifier = Modifier.padding(vertical = 8.dp),
    )
}

@Composable
internal fun SectionList(sections: Map<Category, List<Product>>) {
    Column {
        sections.forEach { (category, products) ->
            Text(category.label, style = MaterialTheme.typography.titleSmall)
            products.forEach { Text("• ${it.name}", Modifier.padding(start = 8.dp)) }
        }
    }
}

@Composable
private fun Summary(totalMatches: Int) {
    Text(
        text = "Total encontrado: $totalMatches",
        style = MaterialTheme.typography.labelLarge,
        modifier = Modifier.padding(top = 8.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun CatalogDemoPreview() {
    EstudosTheme { CatalogDemo() }
}
