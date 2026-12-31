package com.app4funbr.estudosandroid.home.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app4funbr.estudosandroid.home.domain.Example
import org.koin.androidx.compose.koinViewModel
import androidx.compose.ui.tooling.preview.Preview
import com.app4funbr.estudosandroid.core.ui.theme.EstudosTheme

/** Tela inicial: lista de exemplos disponíveis. Ao tocar em um item, abre o exemplo. */
@Composable
fun HomeScreen(
    onExampleClick: (Example) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel(),
) {
    HomeContent(examples = viewModel.examples, onExampleClick = onExampleClick, modifier = modifier)
}

/** Conteúdo da Home sem dependência de ViewModel, o que permite o [Preview]. */
@Composable
private fun HomeContent(
    examples: List<Example>,
    onExampleClick: (Example) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier, topBar = { HomeTopBar() }) { padding ->
        ExampleList(
            examples = examples,
            onExampleClick = onExampleClick,
            contentPadding = padding,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeTopBar() {
    TopAppBar(title = { Text("Estudos Android") })
}

@Composable
private fun ExampleList(
    examples: List<Example>,
    onExampleClick: (Example) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            bottom = contentPadding.calculateBottomPadding() + 8.dp,
        ),
    ) {
        items(examples, key = { it.id }) { example ->
            ExampleCard(example = example, onClick = { onExampleClick(example) })
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ExampleCard(example: Example, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(Modifier.padding(16.dp)) {
            ExampleTitle(example.title)
            ExampleDescription(example.description)
        }
    }
}

@Composable
private fun ExampleTitle(text: String) {
    Text(text = text, style = MaterialTheme.typography.titleMedium)
}

@Composable
private fun ExampleDescription(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(top = 4.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    EstudosTheme {
        HomeContent(
            examples = listOf(
                Example(
                    id = "preview",
                    title = "Exemplo de título",
                    description = "Descrição curta do que o exemplo demonstra.",
                    articleUrl = "",
                ),
            ),
            onExampleClick = {},
        )
    }
}
