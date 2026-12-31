package com.app4funbr.estudosandroid.home.domain

/**
 * Um exemplo estudado, exibido na lista da tela inicial.
 *
 * @property id identificador único, também usado como rota de navegação.
 * @property title nome curto do tema.
 * @property description resumo do que o exemplo demonstra.
 * @property articleUrl link do artigo que originou o exemplo.
 */
data class Example(
    val id: String,
    val title: String,
    val description: String,
    val articleUrl: String,
)
