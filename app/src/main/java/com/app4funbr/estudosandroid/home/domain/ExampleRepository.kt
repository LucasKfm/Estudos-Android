package com.app4funbr.estudosandroid.home.domain

/** Fonte da lista de exemplos disponíveis no app. */
interface ExampleRepository {
    fun getExamples(): List<Example>
}
