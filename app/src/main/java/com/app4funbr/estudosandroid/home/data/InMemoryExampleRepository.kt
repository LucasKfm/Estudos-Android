package com.app4funbr.estudosandroid.home.data

import com.app4funbr.estudosandroid.home.domain.Example
import com.app4funbr.estudosandroid.home.domain.ExampleRepository

/**
 * Catálogo de exemplos mantido em memória (KISS: não há necessidade de banco ou rede).
 *
 * Para registrar um novo exemplo, adicione um item aqui e a rota correspondente no `AppNavHost`.
 */
class InMemoryExampleRepository : ExampleRepository {
    override fun getExamples(): List<Example> = listOf(
        Example(
            id = EXAMPLE_COMPUTED_STATE_OF,
            title = "computedStateOf vs derivedStateOf",
            description = "Quando pular o cache do derivedStateOf compensa em condições simples.",
            articleUrl = "https://proandroiddev.com/skip-the-cache-when-computedstateof-beats-derivedstateof-in-compose-699df7098af5",
        ),
    )

    companion object {
        const val EXAMPLE_COMPUTED_STATE_OF = "computed_state_of"
    }
}
